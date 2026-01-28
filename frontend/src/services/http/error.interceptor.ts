import { AxiosError, AxiosResponse } from "axios";
import { axiosInstance } from "./axios.config";
import { ApiErrorResponse } from "./http.types";

axiosInstance.interceptors.response.use(
  (response: AxiosResponse) => response,
  (error: AxiosError<ApiErrorResponse>) => {
    const apiError: ApiErrorResponse = {
      status: error.response?.status || 500,
      error: error.response?.data?.error || "UNKNOWN_ERROR",
      message:
        error.response?.data?.message ||
        "Something went wrong. Please try again.",
      path: error.config?.url,
      timestamp: new Date().toISOString(),
    };

    return Promise.reject(apiError);
  }
);
