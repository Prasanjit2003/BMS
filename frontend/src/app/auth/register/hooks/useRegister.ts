import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { registerApi } from "../services/authRegister.service";
import { ROUTES } from "@/utils";

export const useRegister = () => {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const navigate = useNavigate();

  const register = async (payload: any) => {
    try {
      setLoading(true);
      setError(null);

      const result = await registerApi(payload);

      if (result.status === "ACTIVE") {
        setSuccess("Registration successful. Please login.");
        setTimeout(
          () => navigate(ROUTES.PUBLIC.LOGIN),
          1500
        );
      } else {
        setSuccess(
          "Registration submitted. Await admin approval."
        );
      }
    } catch (err: any) {
      setError(
        err?.response?.data?.message ||
          "Registration failed"
      );
    } finally {
      setLoading(false);
    }
  };

  return { register, loading, error, success };
};
