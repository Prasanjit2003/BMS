import { Navigate } from "react-router-dom";
import { ROUTES, ROLES, Role } from "@/utils";
import { RootState } from "@/store/store.types";

/**
 * RBAC Guard
 * Decides whether user can access a route
 */
export const rbacGuard = (
  state: RootState,
  allowedRoles: Role[]
) => {
  const { isAuthenticated, role } = state.auth;

  // Not logged in → redirect to login
  if (!isAuthenticated) {
    return <Navigate to={ROUTES.PUBLIC.LOGIN} replace />;
  }

  // Logged in but role not allowed
  if (!role || !allowedRoles.includes(role)) {
    return <Navigate to={ROUTES.PUBLIC.LANDING} replace />;
  }

  // Access allowed
  return null;
};
