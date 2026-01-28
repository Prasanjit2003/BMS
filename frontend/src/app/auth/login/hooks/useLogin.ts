import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch } from "react-redux";

import { loginApi } from "../services/authLogin.service";
import { LoginRequest } from "../types/login.types";
import { ROUTES } from "@/utils";
import { setOtpContext } from "@/store/slices/auth.slice";

export const useLogin = () => {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const navigate = useNavigate();
  const dispatch = useDispatch();

  const login = async (payload: LoginRequest) => {
    try {
      setLoading(true);
      setError(null);

      const result = await loginApi(payload);

      if (result.otpRequired && result.authUserId) {
        dispatch(
          setOtpContext({
            authUserId: result.authUserId,
          })
        );

        navigate(ROUTES.PUBLIC.OTP);
        return;
      }

      throw new Error("Invalid login response");
    } catch (err: any) {
      setError(
        err?.response?.data?.message ||
          "Login failed. Please try again."
      );
    } finally {
      setLoading(false);
    }
  };

  return { login, loading, error };
};
