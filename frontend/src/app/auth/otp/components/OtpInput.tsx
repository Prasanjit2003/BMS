interface Props {
  value: string;
  onChange: (value: string) => void;
  error?: string;
}

const OtpInput = ({ value, onChange, error }: Props) => {
  return (
    <div>
      <input
        type="text"
        maxLength={6}
        value={value}
        onChange={(e) => onChange(e.target.value)}
        className="w-full border px-3 py-2 rounded text-center tracking-widest"
        placeholder="Enter 6-digit OTP"
      />
      {error && (
        <p className="text-xs text-red-600 mt-1">
          {error}
        </p>
      )}
    </div>
  );
};

export default OtpInput;
