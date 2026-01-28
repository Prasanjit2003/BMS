import { ReactNode } from "react";
import { useSelector } from "react-redux";
import { Navigate } from "react-router-dom";
import { RootState } from "@/store/store.types";
import { ROUTES } from "@/utils";

interface OtpRequiredGuardProps {
  children: ReactNode;
}

/**
 * Guards routes that require OTP verification
 */
const OtpRequiredGuard = ({
  children,
}: OtpRequiredGuardProps) => {
  const { isAuthenticated } = useSelector(
    (state: RootState) => state.auth
  );

  // If OTP not verified yet, force OTP page
  if (!isAuthenticated) {
    return <Navigate to={ROUTES.PUBLIC.OTP} replace />;
  }

  return <>{children}</>;
};

export default OtpRequiredGuard;
