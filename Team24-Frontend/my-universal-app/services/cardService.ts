const apiUrl = process.env.EXPO_PUBLIC_API_URL;

const checkRFID = async (rfid: string) => {
    return await fetch(apiUrl + `/cards/${rfid}`, {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json',
        }
    })
}

const cardService = {
    checkRFID
}

export default cardService;