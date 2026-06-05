import axios from "axios";

const TOKEN = "YOUR_ACCESS_TOKEN";

export async function Log(stack, level, packageName, message) {
    try {
        await axios.post(
            "http://4.224.186.213/evaluation-service/logs",
            {
                stack,
                level,
                package: packageName,
                message
            },
            {
                headers: {
                    Authorization: `Bearer ${TOKEN}`
                }
            }
        );
    } catch (error) {
        console.log(error.message);
    }
}