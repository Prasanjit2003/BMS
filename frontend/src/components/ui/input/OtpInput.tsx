interface OtpInputProps {
  value: string;
  onChange: (value: string) => void;
}

const OtpInput = ({ value, onChange }: OtpInputProps) => {
  return (
    <input
      value={value}
      maxLength={6}
      onChange={(e) => onChange(e.target.value)}
      className="tracking-widest text-center text-lg border rounded px-4 py-2"
    />
  );
};

export default OtpInput;
