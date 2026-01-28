import { AxiosError, InternalAxiosRequestConfig } from "axios";
import { axiosInstance } from "./axios.config";
import { STORAGE_KEYS } from "@/utils";

axiosInstance.interceptors.request.use(
  (config: InternalAxiosRequestConfig) => {
    const token = localStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN);

    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }

    return config;
  },
  (error: AxiosError) => {
    return Promise.reject(error);
  }
);
