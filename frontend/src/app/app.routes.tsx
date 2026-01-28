import { Routes, Route, Navigate } from "react-router-dom";
import { ROUTES } from "@/utils";

/* Public pages */
import LandingPage from "./public/landing/pages/LandingPage";

/* Auth pages */
import LoginPage from "./auth/login/pages/LoginPage";
import RegisterPage from "./auth/register/pages/RegisterPage";
import OtpVerificationPage from "./auth/otp/pages/OtpVerificationPage";
import AdminDashboardPage from "./admin/dashboard/pages/AdminDashboardPage";
import EmployeeDashboardPage from "./employee/dashboard/pages/EmployeeDashboardPage";
import CustomerDashboardPage from "./customer/dashboard/pages/CustomerDashboardPage";

/**
 * Central application routes
 * BrowserRouter is mounted in main.tsx
 */
const AppRoutes = () => {
  return (
    <Routes>
      {/* ================= PUBLIC ROUTES ================= */}
      <Route
        path={ROUTES.PUBLIC.LANDING}
        element={<LandingPage />}
      />

      {/* ================= AUTH ROUTES ================= */}
      <Route
        path={ROUTES.PUBLIC.LOGIN}
        element={<LoginPage />}
      />

      <Route
        path={ROUTES.PUBLIC.REGISTER}
        element={<RegisterPage />}
      />

      <Route
        path={ROUTES.PUBLIC.OTP}
        element={<OtpVerificationPage />}
      />

      {/* ================= FALLBACK ================= */}
      <Route
        path="*"
        element={
          <Navigate
            to={ROUTES.PUBLIC.LANDING}
            replace
          />
        }
      />

      <Route path={ROUTES.ADMIN.DASHBOARD} element={<AdminDashboardPage />} />
      <Route path={ROUTES.EMPLOYEE.DASHBOARD} element={<EmployeeDashboardPage />} />
      <Route path={ROUTES.CUSTOMER.DASHBOARD} element={<CustomerDashboardPage />} />

    </Routes>
  );
};

export default AppRoutes;
