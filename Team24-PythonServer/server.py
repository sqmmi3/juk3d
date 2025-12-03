from flask import Flask, request, redirect, url_for, render_template_string, send_from_directory
from werkzeug.utils import secure_filename
from mutagen.mp3 import MP3
from mutagen.easyid3 import EasyID3
import os
import requests

app = Flask(__name__)

# Save MP3s to root directory
UPLOAD_FOLDER = os.getcwd()
app.config['UPLOAD_FOLDER'] = UPLOAD_FOLDER

# Allowed file extensions
ALLOWED_EXTENSIONS = {'mp3'}

# Public URL base for backend
PUBLIC_URL_BASE = "https://team24-pythonserver-itip-project24.apps.okd.ucll.cloud"

def allowed_file(filename):
    return '.' in filename and filename.rsplit('.', 1)[1].lower() in ALLOWED_EXTENSIONS

def extract_metadata(filepath):
    try:
        audio = MP3(filepath, ID3=EasyID3)
        title = audio.get('title', ['Unknown Title'])[0]
        artist = audio.get('artist', ['Unknown Artist'])[0]
        duration_seconds = int(audio.info.length)
        return title, artist, duration_seconds
    except Exception as e:
        print(f"Metadata extraction error: {e}")
        return "Unknown Title", "Unknown Artist", 0

def register_song_to_backend(title, artist, duration_seconds, url):
    try:
        payload = {
            "title": title,
            "artist": artist,
            "duration": duration_seconds,  # send as plain seconds (e.g., 169)
            "url": url
        }
        response = requests.post("https://team24-backend-dev-itip-project24.apps.okd.ucll.cloud/songs", json=payload)
        print(f"[Backend] Response: {response.status_code} {response.text}")
        return response.ok
    except Exception as e:
        print(f"[Backend] Error sending to backend: {e}")
        return False

@app.route('/', methods=['GET', 'POST'])
def upload_file():
    if request.method == 'POST':
        if 'file' not in request.files:
            return 'No file part', 400
        file = request.files['file']
        if file.filename == '':
            return 'No selected file', 400
        if file and allowed_file(file.filename):
            filename = secure_filename(file.filename)
            filepath = os.path.join(app.config['UPLOAD_FOLDER'], filename)
            file.save(filepath)

            # Extract metadata
            title, artist, duration = extract_metadata(filepath)

            # Generate public URL
            url = f"{PUBLIC_URL_BASE}/{filename}"

            # Send metadata to backend
            register_song_to_backend(title, artist, duration, url)

            return redirect(url_for('upload_file'))
        return 'Invalid file type', 400

    files = [f for f in os.listdir(app.config['UPLOAD_FOLDER']) if f.endswith('.mp3')]
    
    def format_duration(seconds):
        minutes = seconds // 60
        seconds = seconds % 60
        return f"{minutes}:{str(seconds).zfill(2)}"

    file_items = []
    for f in files:
        filepath = os.path.join(app.config['UPLOAD_FOLDER'], f)
        title, artist, duration = extract_metadata(filepath)
        formatted_duration = format_duration(duration)
        file_items.append(f'<li><a href="/{f}" target="_blank">{f}</a> — {title} by {artist} ({formatted_duration})</li>')

    file_list_html = ''.join(file_items)

    return render_template_string(f'''
        <!doctype html>
        <title>Upload MP3</title>
        <h1>Upload a new MP3 file</h1>
        <form method="post" enctype="multipart/form-data">
          <input type="file" name="file" accept=".mp3">
          <input type="submit" value="Upload">
        </form>
        <h2>Uploaded MP3 Files</h2>
        <ul>{file_list_html}</ul>
    ''')

@app.route('/<path:filename>')
def uploaded_file(filename):
    return send_from_directory(app.config['UPLOAD_FOLDER'], filename)

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=8080)
