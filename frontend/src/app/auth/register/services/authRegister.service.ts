import http from "@/services/http/axios.config";
import {
  RegisterRequest,
  RegisterResponse,
} from "../types/register.types";

export const registerApi = async (
  payload: RegisterRequest
): Promise<RegisterResponse> => {
  const response = await http.post<RegisterResponse>(
    "/auth/register",
    payload
  );
  return response.data;
};
