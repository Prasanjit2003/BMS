import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";

import {
  verifyOtpApi,
  resendOtpApi,
} from "../services/otpVerification.service";

import { ROUTES, ROLES } from "@/utils";
import { RootState } from "@/store/store.types";
import {
  loginSuccess,
  clearOtpContext,
} from "@/store/slices/auth.slice";

export const useOtpVerification = () => {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const navigate = useNavigate();
  const dispatch = useDispatch();

  const authUserId = useSelector(
    (state: RootState) => state.auth.otpAuthUserId
  );

  const verifyOtp = async (otp: string) => {
    if (!authUserId) {
      setError("OTP session expired. Please login again.");
      return;
    }

    try {
      setLoading(true);
      setError(null);

      const result = await verifyOtpApi({
        authUserId,
        otp,
      });

      dispatch(
        loginSuccess({
          accessToken: result.accessToken,
          refreshToken: result.refreshToken,
          role: result.role,
        })
      );

      dispatch(clearOtpContext());

      if (result.role === ROLES.ADMIN) {
        navigate(ROUTES.ADMIN.DASHBOARD);
      } else if (result.role === ROLES.EMPLOYEE) {
        navigate(ROUTES.EMPLOYEE.DASHBOARD);
      } else {
        navigate(ROUTES.CUSTOMER.DASHBOARD);
      }
    } catch (err: any) {
      setError(
        err?.response?.data?.message ||
          "OTP verification failed"
      );
    } finally {
      setLoading(false);
    }
  };

  const resendOtp = async () => {
    if (!authUserId) return;
    await resendOtpApi(authUserId);
  };

  return { verifyOtp, resendOtp, loading, error };
};
