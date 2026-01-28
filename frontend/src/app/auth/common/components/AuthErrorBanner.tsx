import { AuthErrorProps } from "../types/auth.common.types";
import { authErrorClasses } from "../styles/auth.common.styles";

const AuthErrorBanner = ({ message }: AuthErrorProps) => {
  return (
    <div className={authErrorClasses}>
      {message}
    </div>
  );
};

export default AuthErrorBanner;
