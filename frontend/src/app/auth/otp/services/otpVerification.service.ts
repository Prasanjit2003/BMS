import http from "@/services/http/axios.config";
import {
  OtpVerifyRequest,
  OtpVerifyResponse,
} from "../types/otp.types";

export const verifyOtpApi = async (
  payload: OtpVerifyRequest
): Promise<OtpVerifyResponse> => {
  const response = await http.post<OtpVerifyResponse>(
    "/auth/verify-otp",
    payload
  );
  return response.data;
};

export const resendOtpApi = async (authUserId: string) => {
  await http.post("/auth/resend-otp", { authUserId });
};
