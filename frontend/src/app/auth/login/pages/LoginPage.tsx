import { useState } from "react";
import { useLocation } from "react-router-dom";
import { Role } from "@/utils";
import { AuthLayout, AuthCard } from "../../common";
import LoginHeader from "../components/LoginHeader";
import LoginFooter from "../components/LoginFooter";
import LoginForm from "../components/LoginForm";
import RoleLoginSelector from "../components/RoleLoginSelector";

const LoginPage = () => {
  const location = useLocation();
  const initialRole =
    location.state?.role || "CUSTOMER";

  const [role, setRole] = useState<Role>(initialRole);

  return (
    <AuthLayout title="Welcome Back">
      <AuthCard>
        <LoginHeader />
        <RoleLoginSelector
          role={role}
          onChange={setRole}
        />
        <LoginForm role={role} />
        <LoginFooter />
      </AuthCard>
    </AuthLayout>
  );
};

export default LoginPage;
