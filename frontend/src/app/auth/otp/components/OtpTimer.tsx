import { useEffect, useState } from "react";

interface Props {
  duration?: number;
  onExpire: () => void;
}

const OtpTimer = ({ duration = 60, onExpire }: Props) => {
  const [time, setTime] = useState(duration);

  useEffect(() => {
    if (time === 0) {
      onExpire();
      return;
    }
    const t = setTimeout(() => setTime(time - 1), 1000);
    return () => clearTimeout(t);
  }, [time]);

  return (
    <p className="text-sm text-gray-500 mt-2">
      OTP expires in {time}s
    </p>
  );
};

export default OtpTimer;
