import { ButtonHTMLAttributes } from "react";

interface IconButtonProps
  extends ButtonHTMLAttributes<HTMLButtonElement> {
  icon: React.ReactNode;
}

const IconButton = ({ icon, ...rest }: IconButtonProps) => {
  return (
    <button
      className="p-2 rounded hover:bg-gray-200 transition"
      {...rest}
    >
      {icon}
    </button>
  );
};

export default IconButton;
