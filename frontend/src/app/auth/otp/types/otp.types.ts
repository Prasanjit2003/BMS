import { Role } from "@/utils";

export interface OtpVerifyRequest {
  authUserId: string;
  otp: string;
}

export interface OtpVerifyResponse {
  accessToken: string;
  refreshToken: string;
  role: Role;
}
