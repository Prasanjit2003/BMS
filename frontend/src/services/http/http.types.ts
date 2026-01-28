export interface ApiErrorResponse {
  timestamp?: string;
  status: number;
  error: string;
  message: string;
  path?: string;
}

export interface ApiSuccessResponse<T> {
  data: T;
  message?: string;
  timestamp?: string;
}

export interface RetryConfig {
  retry: boolean;
  retryCount: number;
}
