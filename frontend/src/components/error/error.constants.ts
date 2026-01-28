import { AppError } from "./error.types";

export const DEFAULT_ERROR: AppError = {
  code: "UNKNOWN_ERROR",
  message: "Something went wrong. Please try again.",
  severity: "ERROR",
};

export const NETWORK_ERROR: AppError = {
  code: "NETWORK_ERROR",
  message: "Unable to connect to server.",
  severity: "ERROR",
};

export const UNAUTHORIZED_ERROR: AppError = {
  code: "UNAUTHORIZED",
  message: "You are not authorized to perform this action.",
  severity: "WARNING",
  httpStatus: 403,
};
