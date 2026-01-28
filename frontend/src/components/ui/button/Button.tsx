import { ButtonProps } from "./button.types";

const variantClasses: Record<string, string> = {
  primary: "bg-blue-600 text-white hover:bg-blue-700",
  secondary: "bg-gray-600 text-white hover:bg-gray-700",
  danger: "bg-red-600 text-white hover:bg-red-700",
  outline: "border border-gray-300 text-gray-700 hover:bg-gray-100",
};

const Button = ({
  variant = "primary",
  isLoading = false,
  disabled,
  children,
  ...rest
}: ButtonProps) => {
  return (
    <button
      disabled={disabled || isLoading}
      className={`px-4 py-2 rounded-md text-sm font-medium transition
        ${variantClasses[variant]}
        ${disabled ? "opacity-50 cursor-not-allowed" : ""}`}
      {...rest}
    >
      {isLoading ? "Loading..." : children}
    </button>
  );
};

export default Button;
