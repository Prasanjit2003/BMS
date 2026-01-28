import { SelectOption } from "./select.types";

interface SelectProps {
  options: SelectOption[];
  value?: string;
  onChange: (value: string) => void;
}

const Select = ({ options, value, onChange }: SelectProps) => {
  return (
    <select
      value={value}
      onChange={(e) => onChange(e.target.value)}
      className="border rounded px-3 py-2"
    >
      {options.map((opt) => (
        <option key={opt.value} value={opt.value}>
          {opt.label}
        </option>
      ))}
    </select>
  );
};

export default Select;
