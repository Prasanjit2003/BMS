import { AuthLayoutProps } from "../types/auth.common.types";
import {
  authTitleClasses,
  authSubtitleClasses,
} from "../styles/auth.common.styles";

const AuthLayout = ({
  title,
  subtitle,
  children,
}: AuthLayoutProps) => {
  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-50 px-4">
      <div className="w-full max-w-md">
        <h1 className={authTitleClasses}>{title}</h1>
        {subtitle && (
          <p className={authSubtitleClasses}>{subtitle}</p>
        )}
        {children}
      </div>
    </div>
  );
};

export default AuthLayout;
