import { BadgeVariant } from "./badge.types";

interface Props {
  label: string;
  variant: BadgeVariant;
}

const colors: Record<BadgeVariant, string> = {
  success: "bg-green-100 text-green-700",
  warning: "bg-yellow-100 text-yellow-700",
  error: "bg-red-100 text-red-700",
};

const Badge = ({ label, variant }: Props) => {
  return (
    <span className={`px-2 py-1 rounded text-xs ${colors[variant]}`}>
      {label}
    </span>
  );
};

export default Badge;
