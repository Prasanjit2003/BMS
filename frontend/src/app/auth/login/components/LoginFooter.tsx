import { Link } from "react-router-dom";
import { AUTH_ROUTES } from "@/app/auth/common";

const LoginFooter = () => {
  return (
    <div className="mt-6 flex flex-col gap-2 text-sm text-center text-gray-600">
      {/* Register link */}
      <div>
        Don’t have an account?{" "}
        <Link
          to={AUTH_ROUTES.REGISTER}
          className="text-blue-600 font-medium hover:underline"
        >
          Register here
        </Link>
      </div>

      {/* Help / Support text */}
      <div className="text-xs text-gray-400">
        For assistance, please contact Happy Bank support.
      </div>
    </div>
  );
};

export default LoginFooter;
