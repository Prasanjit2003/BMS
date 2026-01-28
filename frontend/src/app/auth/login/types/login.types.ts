import { Role } from "@/utils";

export interface LoginRequest {
  email: string;
  password: string;
  role: Role;
}

export interface LoginResponse {
  otpRequired: boolean;
  authUserId: string;
}
