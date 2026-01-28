import axios from "axios";
import { ENV } from "@/config";

const axiosInstance = axios.create({
  baseURL: ENV.BASE_API_URL,
  timeout: 15000,
  headers: {
    "Content-Type": "application/json",
  },
});

export default axiosInstance;

export { axiosInstance };
