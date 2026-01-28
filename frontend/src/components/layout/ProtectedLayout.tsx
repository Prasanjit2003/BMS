import { LayoutProps } from "./layout.types";
import { useSelector } from "react-redux";
import { RootState } from "@/store/store.types";
import { Navigate } from "react-router-dom";
import { ROUTES } from "@/utils";
import Navbar from "./navbar/Navbar";
import Sidebar from "./sidebar/Sidebar";

const ProtectedLayout = ({ children }: LayoutProps) => {
  const isAuthenticated = useSelector(
    (state: RootState) => state.auth.isAuthenticated
  );

  if (!isAuthenticated) {
    return <Navigate to={ROUTES.PUBLIC.LOGIN} replace />;
  }

  return (
    <div className="flex min-h-screen bg-gray-50">
      <Sidebar />
      <div className="flex-1 flex flex-col">
        <Navbar />
        <main className="flex-1">{children}</main>
      </div>
    </div>
  );
};

export default ProtectedLayout;
