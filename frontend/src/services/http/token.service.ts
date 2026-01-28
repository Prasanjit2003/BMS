import { STORAGE_KEYS } from "@/utils";
import { AuthTokenResponse } from "@/services/auth/auth.service";

/**
 * Token storage utility
 */

export const TokenService = {
  getAccessToken(): string | null {
    return localStorage.getItem(STORAGE_KEYS.ACCESS_TOKEN);
  },

  getRefreshToken(): string | null {
    return localStorage.getItem(STORAGE_KEYS.REFRESH_TOKEN);
  },

  setTokens(tokens: AuthTokenResponse): void {
    localStorage.setItem(
      STORAGE_KEYS.ACCESS_TOKEN,
      tokens.accessToken
    );
    localStorage.setItem(
      STORAGE_KEYS.REFRESH_TOKEN,
      tokens.refreshToken
    );
  },

  clearTokens(): void {
    localStorage.removeItem(STORAGE_KEYS.ACCESS_TOKEN);
    localStorage.removeItem(STORAGE_KEYS.REFRESH_TOKEN);
  },
};
