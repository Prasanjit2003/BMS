import axios, { AxiosError, AxiosRequestConfig } from "axios";
import { axiosInstance } from "./axios.config";
import { TokenService } from "./token.service";
import { AuthService } from "@/services/auth/auth.service";
import { ApiErrorResponse } from "./http.types";

/**
 * Token refresh control
 */
let isRefreshing = false;
let failedQueue: {
  resolve: (token: string) => void;
  reject: (error: ApiErrorResponse) => void;
}[] = [];

const processQueue = (
  error: ApiErrorResponse | null,
  token: string | null = null
) => {
  failedQueue.forEach((promise) => {
    if (error) {
      promise.reject(error);
    } else if (token) {
      promise.resolve(token);
    }
  });

  failedQueue = [];
};

/**
 * Response interceptor for handling 401 errors
 */
axiosInstance.interceptors.response.use(
  (response) => response,
  async (error: AxiosError<ApiErrorResponse>) => {
    const originalRequest = error.config as AxiosRequestConfig & {
      _retry?: boolean;
    };

    if (
      error.response?.status === 401 &&
      !originalRequest._retry
    ) {
      originalRequest._retry = true;

      if (isRefreshing) {
        return new Promise((resolve, reject) => {
          failedQueue.push({
            resolve: (token: string) => {
              originalRequest.headers = {
                ...originalRequest.headers,
                Authorization: `Bearer ${token}`,
              };
              resolve(axiosInstance(originalRequest));
            },
            reject,
          });
        });
      }

      isRefreshing = true;

      try {
        const refreshToken = TokenService.getRefreshToken();

        if (!refreshToken) {
          throw error;
        }

        const response = await AuthService.refreshToken({
          refreshToken,
        });

        TokenService.setTokens(response.data);

        axiosInstance.defaults.headers.common[
          "Authorization"
        ] = `Bearer ${response.data.accessToken}`;

        processQueue(null, response.data.accessToken);

        return axiosInstance(originalRequest);
      } catch (refreshError) {
        processQueue(
          refreshError as ApiErrorResponse,
          null
        );
        TokenService.clearTokens();
        return Promise.reject(refreshError);
      } finally {
        isRefreshing = false;
      }
    }

    return Promise.reject(error);
  }
);
