# Use a lightweight Python image
FROM python:3.11-slim


# Set working directory
WORKDIR /app

# Copy all app files including upload folder
COPY . .

# Install Flask
RUN pip install flask mutagen requests


# Expose the app port
EXPOSE 8080

# Run the server
CMD ["python", "server.py"]