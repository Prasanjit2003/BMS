import LoginPage from "./login/pages/LoginPage";
import OtpVerificationPage from "./otp/pages/OtpVerificationPage";
import RegisterPage from "./register/pages/RegisterPage";

export const authRoutes = [
  {
    path: "/auth/login",
    element: <LoginPage />,
  },
  
  {
    path: "/auth/otp",
    element: <OtpVerificationPage />,
  },

{
  path: "/auth/register",
  element: <RegisterPage />,
}
];
