import { Middleware } from "@reduxjs/toolkit";
import { loginSuccess, logout } from "../slices/auth.slice";
import { TokenService } from "@/services/http/token.service";

export const authMiddleware: Middleware =
  () => (next) => (action) => {
    if (loginSuccess.match(action)) {
      TokenService.setTokens({
        accessToken: action.payload.accessToken,
        refreshToken: action.payload.refreshToken,
        expiresIn: 0,
        tokenType: "Bearer",
      });
    }

    if (logout.match(action)) {
      TokenService.clearTokens();
    }

    return next(action);
  };
