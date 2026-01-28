import { useEffect, useRef, useState } from "react";
import { useNavigate } from "react-router-dom";
import { ROUTES, Role } from "@/utils";

const AuthDropdown = () => {
  const [open, setOpen] = useState(false);
  const ref = useRef<HTMLDivElement | null>(null);
  const navigate = useNavigate();

  useEffect(() => {
    const handleClickOutside = (e: MouseEvent) => {
      if (ref.current && !ref.current.contains(e.target as Node)) {
        setOpen(false);
      }
    };
    document.addEventListener("mousedown", handleClickOutside);
    return () =>
      document.removeEventListener("mousedown", handleClickOutside);
  }, []);

  const goToLogin = (role: Role) => {
    navigate(ROUTES.PUBLIC.LOGIN, { state: { role } });
    setOpen(false);
  };

  const goToRegister = (role: Role) => {
    navigate(ROUTES.PUBLIC.REGISTER, { state: { role } });
    setOpen(false);
  };

  return (
    <div className="relative" ref={ref}>
      <button
        onClick={() => setOpen((p) => !p)}
        className="flex items-center gap-1 text-sm font-medium hover:text-blue-600"
      >
        Login
        <i className="bi bi-chevron-down text-xs" />
      </button>

      {open && (
        <div className="absolute right-0 mt-2 w-56 bg-white border rounded-md shadow z-50">
          <div className="px-3 py-2 text-xs font-semibold text-gray-500">
            Login as
          </div>

          {(["ADMIN", "EMPLOYEE", "CUSTOMER"] as Role[]).map(
            (role) => (
              <button
                key={role}
                onClick={() => goToLogin(role)}
                className="w-full text-left px-4 py-2 text-sm hover:bg-gray-100"
              >
                {role}
              </button>
            )
          )}

          <div className="border-t my-1" />

          <div className="px-3 py-2 text-xs font-semibold text-gray-500">
            Register as
          </div>

          {(["CUSTOMER", "EMPLOYEE"] as Role[]).map(
            (role) => (
              <button
                key={role}
                onClick={() => goToRegister(role)}
                className="w-full text-left px-4 py-2 text-sm hover:bg-gray-100"
              >
                {role}
              </button>
            )
          )}
        </div>
      )}
    </div>
  );
};

export default AuthDropdown;
