interface Props {
  disabled: boolean;
  onClick: () => void;
}

const ResendOtpButton = ({ disabled, onClick }: Props) => {
  return (
    <button
      onClick={onClick}
      disabled={disabled}
      className="text-sm text-blue-600 hover:underline disabled:text-gray-400"
    >
      Resend OTP
    </button>
  );
};

export default ResendOtpButton;
