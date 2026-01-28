import { ReactNode } from "react";
import { authCardClasses } from "../styles/auth.common.styles";

interface Props {
  children: ReactNode;
}

const AuthCard = ({ children }: Props) => {
  return <div className={authCardClasses}>{children}</div>;
};

export default AuthCard;
