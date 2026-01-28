import { ApiErrorResponse } from "@/services/http/http.types";
import { AppError } from "./error.types";
import {
  DEFAULT_ERROR,
  NETWORK_ERROR,
} from "./error.constants";

export const mapError = (error: unknown): AppError => {
  if (!error) return DEFAULT_ERROR;

  // Axios / API error
  if (
    typeof error === "object" &&
    "status" in error &&
    "message" in error
  ) {
    const apiError = error as ApiErrorResponse;

    return {
      code: apiError.error || "API_ERROR",
      message: apiError.message,
      severity: apiError.status >= 500 ? "FATAL" : "ERROR",
      httpStatus: apiError.status,
    };
  }

  // Network / unknown
  return NETWORK_ERROR;
};
