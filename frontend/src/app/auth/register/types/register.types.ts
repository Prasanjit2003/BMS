import { Role } from "@/utils";

export interface RegisterRequest {
  name: string;
  email: string;
  password: string;
  role: Role;
}

export interface RegisterResponse {
  authUserId: string;
  status: "ACTIVE" | "PENDING_APPROVAL";
}
