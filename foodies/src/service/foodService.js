import axios from "axios";

const API_URL = 'http://localhost:8080/api/foods'; // ✅ Use HTTP not HTTPS unless you're using SSL

export const fetchFoodList = async () => {
  try {
    const response = await axios.get(API_URL);
    return response.data;
  } catch (error) {
    console.error("Error fetching food list:", error);
    throw error;
  }
};


export const fetchFoodDetails = async (id) => {
  try {
    const response = await axios.get(`${API_URL}/${id}`);
    if (response.status === 200) {
      return response.data;
    } else {
      throw new Error("Failed to fetch food details");
    }
  } catch (error) {
    console.error("Error fetching food details:", error);
    throw error; // Let the caller (component) handle the error
  }
};