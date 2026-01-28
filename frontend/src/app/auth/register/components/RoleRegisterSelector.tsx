import { Role } from "@/utils";

interface Props {
  role: Role;
  onChange: (role: Role) => void;
}

const RoleRegisterSelector = ({ role, onChange }: Props) => {
  return (
    <div className="flex gap-2 mb-4">
      {(["CUSTOMER", "EMPLOYEE"] as Role[]).map(
        (r) => (
          <button
            key={r}
            type="button"
            onClick={() => onChange(r)}
            className={`px-3 py-1 rounded text-sm border ${
              role === r
                ? "bg-blue-600 text-white"
                : "bg-white"
            }`}
          >
            {r}
          </button>
        )
      )}
    </div>
  );
};

export default RoleRegisterSelector;
