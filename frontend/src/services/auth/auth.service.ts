import { axiosInstance } from "@/services/http/axios.config";
import { ApiSuccessResponse } from "@/services/http/http.types";

/**
 * ============================
 * AUTH REQUEST TYPES
 * ============================
 */

export interface LoginRequest {
  email: string;
  password: string;
  role: "ADMIN" | "EMPLOYEE" | "CUSTOMER";
}

export interface RegisterRequest {
  email: string;
  password: string;
  role: "ADMIN" | "EMPLOYEE" | "CUSTOMER";
}

export interface OtpVerifyRequest {
  email: string;
  otp: string;
}

export interface RefreshTokenRequest {
  refreshToken: string;
}

/**
 * ============================
 * AUTH RESPONSE TYPES
 * ============================
 */

export interface AuthTokenResponse {
  accessToken: string;
  refreshToken: string;
  expiresIn: number;
  tokenType: string;
}

/**
 * ============================
 * AUTH API SERVICE
 * ============================
 */

export const AuthService = {
  /**
   * Login with email + password
   * Backend triggers OTP generation
   */
  login: async (
    payload: LoginRequest
  ): Promise<ApiSuccessResponse<null>> => {
    const response = await axiosInstance.post<ApiSuccessResponse<null>>(
      "/auth/login",
      payload
    );
    return response.data;
  },

  /**
   * Register new user (Customer / Employee / Admin)
   */
  register: async (
    payload: RegisterRequest
  ): Promise<ApiSuccessResponse<null>> => {
    const response = await axiosInstance.post<ApiSuccessResponse<null>>(
      "/auth/register",
      payload
    );
    return response.data;
  },

  /**
   * Verify OTP and receive JWT tokens
   */
  verifyOtp: async (
    payload: OtpVerifyRequest
  ): Promise<ApiSuccessResponse<AuthTokenResponse>> => {
    const response = await axiosInstance.post<
      ApiSuccessResponse<AuthTokenResponse>
    >("/auth/otp/verify", payload);
    return response.data;
  },

  refreshToken: async (
    payload: RefreshTokenRequest
  ): Promise<ApiSuccessResponse<AuthTokenResponse>> => {
    const response = await axiosInstance.post<
      ApiSuccessResponse<AuthTokenResponse>
    >("/auth/refresh", payload);
    return response.data;
  },

  /**
   * Logout user (refresh token revocation)
   */
  logout: async (): Promise<ApiSuccessResponse<null>> => {
    const response = await axiosInstance.post<ApiSuccessResponse<null>>(
      "/auth/logout"
    );
    return response.data;
  },
};
