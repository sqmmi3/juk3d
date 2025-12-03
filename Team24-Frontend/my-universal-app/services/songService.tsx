   const apiUrl = process.env.EXPO_PUBLIC_API_URL;
   const saveSong = async (song: any): Promise<any> => {
        try {

            const plainSong = {
                title: song.title ?? '',
                url: song.url ?? ''
            };

            const response = await fetch(apiUrl + `/songs`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(plainSong),
            });

            if (!response.ok) {
                console.log(song)
                console.log(response);
                throw new Error(`Network response was not ok: ${response.status} ${response.statusText}`);
            }

            return await response.json();
        } catch (error) {
            console.log(song)
            console.error('Error saving song:', error);
            throw error;
        }
    }

const getSongs = async (user: string): Promise<any> => {
    try {
        const response = await fetch(apiUrl + `/songs/${user}`, {
            method: 'GET',
            headers: {'content-type': 'application/json'},
        });

        if (!response.ok) {
            console.error('Error response:', response);
            throw new Error(`Network response was not ok: ${response.status} ${response.statusText}`);
        }

        return await response.json();
    } catch (error) {
        console.error('Error fetching songs:', error);
        throw error;
    }
}

const pause = async(): Promise<void> => {
    try{
        const response = await fetch(apiUrl + `/songs/toggle`, {
            method: 'POST',
            headers: {'content-type': 'application/json'},
        });

        if (!response.ok) {
            console.log(response);
            throw new Error('Network response was not ok');
        }
        const text = await response.text(); 
        console.log(text); 
    } catch (error) {
        console.error('Error pausing song:', error);
        throw error;
    }
}

const skip = async(): Promise<void> => {
    try{
        const response = await fetch(apiUrl + `/songs/skip`, {
            method: 'POST',
            headers: {'content-type': 'application/json'},
        });

        if (!response.ok) {
            console.log(response);
            throw new Error('Network response was not ok');
        }
        const text = await response.text(); 
        console.log(text); 
    } catch (error) {
        console.error('Error skipping song:', error);
        throw error;
    }
}

export default {saveSong, pause, skip, getSongs}
