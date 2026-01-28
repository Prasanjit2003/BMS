import { useState } from "react";
import Input from "@/components/ui/input/Input";
import Button from "@/components/ui/button/Button";
import AuthErrorBanner from "../../common/components/AuthErrorBanner";
import { validateLogin } from "../validation/login.schema";
import { Role } from "@/utils";
import { useLogin } from "../hooks/useLogin";

interface Props {
  role: Role;
}

const LoginForm = ({ role }: Props) => {
  const { login, loading, error } = useLogin();

  const [values, setValues] = useState({
    email: "",
    password: "",
  });

  const [formErrors, setFormErrors] = useState<any>({});

  const handleSubmit = async () => {
    const errors = validateLogin(values);
    if (Object.keys(errors).length) {
      setFormErrors(errors);
      return;
    }

    await login({ ...values, role });
  };

  return (
    <>
      {error && <AuthErrorBanner message={error} />}

      <div className="space-y-4">
        <Input
          label="Email"
          value={values.email}
          error={formErrors.email}
          onChange={(e) =>
            setValues({ ...values, email: e.target.value })
          }
        />

        <Input
          label="Password"
          type="password"
          value={values.password}
          error={formErrors.password}
          onChange={(e) =>
            setValues({
              ...values,
              password: e.target.value,
            })
          }
        />

        <Button
          onClick={handleSubmit}
          isLoading={loading}
          className="w-full"
        >
          Login
        </Button>
      </div>
    </>
  );
};

export default LoginForm;
