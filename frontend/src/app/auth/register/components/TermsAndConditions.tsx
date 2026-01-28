interface Props {
  checked: boolean;
  onChange: (checked: boolean) => void;
  error?: string;
}

const TermsAndConditions = ({
  checked,
  onChange,
  error,
}: Props) => {
  return (
    <div>
      <label className="flex items-center gap-2 text-sm">
        <input
          type="checkbox"
          checked={checked}
          onChange={(e) => onChange(e.target.checked)}
        />
        I accept the Terms & Conditions
      </label>
      {error && (
        <p className="text-xs text-red-600 mt-1">
          {error}
        </p>
      )}
    </div>
  );
};

export default TermsAndConditions;
