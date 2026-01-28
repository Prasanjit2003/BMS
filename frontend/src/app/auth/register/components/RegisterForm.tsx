import { useState } from "react";
import Input from "@/components/ui/input/Input";
import Button from "@/components/ui/button/Button";
import AuthErrorBanner from "../../common/components/AuthErrorBanner";
import SuccessBanner from "@/components/feedback/SuccessBanner";
import { validateRegister } from "../validation/register.schema";
import { useRegister } from "../hooks/useRegister";
import RoleRegisterSelector from "./RoleRegisterSelector";
import TermsAndConditions from "./TermsAndConditions";
import { Role } from "@/utils";

const RegisterForm = () => {
  const { register, loading, error, success } =
    useRegister();

  const [values, setValues] = useState({
    name: "",
    email: "",
    password: "",
    confirmPassword: "",
    role: "CUSTOMER" as Role,
    acceptedTerms: false,
  });

  const [errors, setErrors] = useState<any>({});

  const handleSubmit = async () => {
    const errs = validateRegister(values);
    if (Object.keys(errs).length) {
      setErrors(errs);
      return;
    }

    await register({
      name: values.name,
      email: values.email,
      password: values.password,
      role: values.role,
    });
  };

  return (
    <>
      {error && <AuthErrorBanner message={error} />}
      {success && (
        <SuccessBanner message={success} />
      )}

      <RoleRegisterSelector
        role={values.role}
        onChange={(role) =>
          setValues({ ...values, role })
        }
      />

      <div className="space-y-4">
        <Input
          label="Full Name"
          value={values.name}
          error={errors.name}
          onChange={(e) =>
            setValues({ ...values, name: e.target.value })
          }
        />

        <Input
          label="Email"
          value={values.email}
          error={errors.email}
          onChange={(e) =>
            setValues({
              ...values,
              email: e.target.value,
            })
          }
        />

        <Input
          label="Password"
          type="password"
          value={values.password}
          error={errors.password}
          onChange={(e) =>
            setValues({
              ...values,
              password: e.target.value,
            })
          }
        />

        <Input
          label="Confirm Password"
          type="password"
          value={values.confirmPassword}
          error={errors.confirmPassword}
          onChange={(e) =>
            setValues({
              ...values,
              confirmPassword: e.target.value,
            })
          }
        />

        <TermsAndConditions
          checked={values.acceptedTerms}
          error={errors.acceptedTerms}
          onChange={(checked) =>
            setValues({
              ...values,
              acceptedTerms: checked,
            })
          }
        />

        <Button
          onClick={handleSubmit}
          isLoading={loading}
          className="w-full"
        >
          Register
        </Button>
      </div>
    </>
  );
};

export default RegisterForm;
