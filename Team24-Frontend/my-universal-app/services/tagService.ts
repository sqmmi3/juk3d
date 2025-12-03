const apiUrl = process.env.EXPO_PUBLIC_API_URL;

const checkRFID = async (rfid: string) => {
    return await fetch(apiUrl + `/tags/${rfid}`, {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json',
        }
    })
}

const tagService = {
    checkRFID
}

export default tagService;