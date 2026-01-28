export type ErrorSeverity = "INFO" | "WARNING" | "ERROR" | "FATAL";

export interface AppError {
  code: string;
  message: string;
  severity: ErrorSeverity;
  httpStatus?: number;
}
