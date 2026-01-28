import { ReactNode } from "react";
import { useSelector } from "react-redux";
import { Navigate } from "react-router-dom";
import { RootState } from "@/store/store.types";
import { ROUTES } from "@/utils";

interface AuthRouteGuardProps {
  children: ReactNode;
}

/**
 * Guards routes that require authentication
 */
const AuthRouteGuard = ({ children }: AuthRouteGuardProps) => {
  const isAuthenticated = useSelector(
    (state: RootState) => state.auth.isAuthenticated
  );

  if (!isAuthenticated) {
    return <Navigate to={ROUTES.PUBLIC.LOGIN} replace />;
  }

  return <>{children}</>;
};

export default AuthRouteGuard;
