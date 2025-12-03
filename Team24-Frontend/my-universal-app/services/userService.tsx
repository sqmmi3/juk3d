import { LoginUser } from "@/types";

const apiUrl = process.env.EXPO_PUBLIC_API_URL;

const login = async (user: LoginUser) => {
    return await fetch(apiUrl + '/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(user)
    });
}

const register = async (user: { username: string; password: string, rfid: string }) => {
  console.log(user)
  return await fetch(apiUrl + "/register", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(user)
  });
};

const getUsersByName = async (user: string, name?: string): Promise<any> => {
    try {
        const response = await fetch(apiUrl + "/users", {
            method: 'GET',
            headers: {
                'Content-Type': 'application/json',
            },
        });

        if (!response.ok) {
            console.error('Error response:', response);
            throw new Error(`Network response was not ok: ${response.status} ${response.statusText}`);
            }
        return await response.json();
    } catch (error) {
        console.error('Error fetching users:', error);
        throw error;
    }
};


const userService = {
    login,register, getUsersByName
}

export default userService;
