import axios from "axios";

const BASE_URL = "http://localhost:8080/colleges";

const getAuthConfig = () => ({
    headers: {
        Authorization: `Bearer ${localStorage.getItem("token")}`
    }
});

export const getStates = async () => {
    const response = await axios.get(
        `${BASE_URL}/states`,
        getAuthConfig()
    );
    return response.data;
};

export const getCollegesByState = async (state) => {
    const response = await axios.get(
        `${BASE_URL}/state/${encodeURIComponent(state)}`,
        getAuthConfig()
    );
    return response.data;
};

export const getCollegeDetails = async (id) => {
    const response = await axios.get(
        `${BASE_URL}/${id}/details`,
        getAuthConfig()
    );
    return response.data;
};

export const searchColleges = async (keyword) => {
    const response = await axios.get(
        `${BASE_URL}/search`,
        {
            params: {
                keyword
            },
            headers: {
                Authorization: `Bearer ${localStorage.getItem("token")}`
            }
        }
    );

    return response.data;
};