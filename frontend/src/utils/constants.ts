export const STORAGE_KEYS = {
  ACCESS_TOKEN: "hb_access_token",
  REFRESH_TOKEN: "hb_refresh_token",
  USER_ROLE: "hb_user_role",
  USER_ID: "hb_user_id",
} as const;

export const PAGINATION = {
  DEFAULT_PAGE: 0,
  DEFAULT_SIZE: 10,
  MAX_SIZE: 100,
} as const;

export const DATE_FORMATS = {
  DISPLAY_DATE: "DD MMM YYYY",
  DISPLAY_DATE_TIME: "DD MMM YYYY, HH:mm",
  ISO_DATE: "YYYY-MM-DD",
} as const;

export const OTP_CONFIG = {
  LENGTH: 6,
  RESEND_TIMEOUT_SECONDS: 60,
} as const;
