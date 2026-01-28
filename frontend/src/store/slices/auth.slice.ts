import { createSlice, PayloadAction } from "@reduxjs/toolkit";
import { Role } from "@/utils";

interface AuthState {
  isAuthenticated: boolean;
  role: Role | null;
  accessToken: string | null;
  refreshToken: string | null;
  otpAuthUserId?: string;
}

const initialState: AuthState = {
  isAuthenticated: false,
  role: null,
  accessToken: null,
  refreshToken: null,
  otpAuthUserId: undefined,
};

const authSlice = createSlice({
  name: "auth",
  initialState,
  reducers: {
    setOtpContext: (
      state,
      action: PayloadAction<{ authUserId: string }>
    ) => {
      state.otpAuthUserId = action.payload.authUserId;
    },

    clearOtpContext: (state) => {
      state.otpAuthUserId = undefined;
    },

    loginSuccess: (
      state,
      action: PayloadAction<{
        accessToken: string;
        refreshToken: string;
        role: Role;
      }>
    ) => {
      state.isAuthenticated = true;
      state.accessToken = action.payload.accessToken;
      state.refreshToken = action.payload.refreshToken;
      state.role = action.payload.role;
    },

    logout: (state) => {
      state.isAuthenticated = false;
      state.accessToken = null;
      state.refreshToken = null;
      state.role = null;
      state.otpAuthUserId = undefined;
    },
  },
});

export const {
  setOtpContext,
  clearOtpContext,
  loginSuccess,
  logout,
} = authSlice.actions;

export default authSlice.reducer;
