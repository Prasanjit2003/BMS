import { AuthLayout, AuthCard } from "../../common";
import RegisterForm from "../components/RegisterForm";

const RegisterPage = () => {
  return (
    <AuthLayout
      title="Create Account"
      subtitle="Join Happy Bank securely"
    >
      <AuthCard>
        <RegisterForm />
      </AuthCard>
    </AuthLayout>
  );
};

export default RegisterPage;
