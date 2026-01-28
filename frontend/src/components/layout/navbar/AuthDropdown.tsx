import { useState, useRef, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { ROUTES } from "@/utils";

const AuthDropdown = () => {
  const [open, setOpen] = useState(false);
  const dropdownRef = useRef<HTMLDivElement | null>(null);
  const navigate = useNavigate();

  // Close dropdown on outside click
  useEffect(() => {
    const handleClickOutside = (event: MouseEvent) => {
      if (
        dropdownRef.current &&
        !dropdownRef.current.contains(event.target as Node)
      ) {
        setOpen(false);
      }
    };

    document.addEventListener("mousedown", handleClickOutside);
    return () =>
      document.removeEventListener("mousedown", handleClickOutside);
  }, []);

  const goToLogin = (role: "ADMIN" | "EMPLOYEE" | "CUSTOMER") => {
    navigate(ROUTES.PUBLIC.LOGIN, {
      state: { role },
    });
    setOpen(false);
  };

  const goToRegister = (role: "ADMIN" | "EMPLOYEE" | "CUSTOMER") => {
    navigate(ROUTES.PUBLIC.REGISTER, {
      state: { role },
    });
    setOpen(false);
  };

  return (
    <div className="relative" ref={dropdownRef}>
      <button
        onClick={() => setOpen((prev) => !prev)}
        className="text-sm font-medium flex items-center gap-1 hover:text-blue-600"
      >
        Login
        <i className="bi bi-chevron-down text-xs"></i>
      </button>

      {open && (
        <div className="absolute right-0 mt-2 w-56 bg-white border rounded shadow-md z-50">
          {/* LOGIN SECTION */}
          <div className="px-3 py-2 text-xs font-semibold text-gray-500">
            Login as
          </div>

          <button
            onClick={() => goToLogin("ADMIN")}
            className="w-full text-left px-4 py-2 text-sm hover:bg-gray-100"
          >
            Admin
          </button>

          <button
            onClick={() => goToLogin("EMPLOYEE")}
            className="w-full text-left px-4 py-2 text-sm hover:bg-gray-100"
          >
            Employee
          </button>

          <button
            onClick={() => goToLogin("CUSTOMER")}
            className="w-full text-left px-4 py-2 text-sm hover:bg-gray-100"
          >
            Customer
          </button>

          <div className="border-t my-1" />

          {/* REGISTER SECTION */}
          <div className="px-3 py-2 text-xs font-semibold text-gray-500">
            Register as
          </div>

          <button
            onClick={() => goToRegister("CUSTOMER")}
            className="w-full text-left px-4 py-2 text-sm hover:bg-gray-100"
          >
            Customer
          </button>

          <button
            onClick={() => goToRegister("EMPLOYEE")}
            className="w-full text-left px-4 py-2 text-sm hover:bg-gray-100"
          >
            Employee
          </button>
        </div>
      )}
    </div>
  );
};

export default AuthDropdown;
