import http from "@/services/http/axios.config";
import { LoginRequest, LoginResponse } from "../types/login.types";

export const loginApi = async (
  payload: LoginRequest
): Promise<LoginResponse> => {
  const response = await http.post<LoginResponse>(
    "/auth/login",
    payload
  );
  return response.data;
};
