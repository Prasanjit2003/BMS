import { useLocation } from "react-router-dom";
import { useState } from "react";
import { AuthLayout, AuthCard } from "../../common";
import AuthErrorBanner from "../../common/components/AuthErrorBanner";
import OtpInput from "../components/OtpInput";
import OtpTimer from "../components/OtpTimer";
import ResendOtpButton from "../components/ResendOtpButton";
import { validateOtp } from "../validation/otp.schema";
import { useOtpVerification } from "../hooks/useOtpVerification";
import Button from "@/components/ui/button/Button";

const OtpVerificationPage = () => {
  const location = useLocation();
  const { authUserId, role } = location.state || {};

  const [otp, setOtp] = useState("");
  const [expired, setExpired] = useState(false);
  const [errors, setErrors] = useState<any>({});

  const { verifyOtp, resendOtp, loading, error } =
    useOtpVerification();

  const handleVerify = async () => {
    const errs = validateOtp({ otp });
    if (Object.keys(errs).length) {
      setErrors(errs);
      return;
    }
    await verifyOtp(authUserId, otp, role);
  };

  return (
    <AuthLayout title="OTP Verification">
      <AuthCard>
        {error && <AuthErrorBanner message={error} />}

        <OtpInput
          value={otp}
          onChange={setOtp}
          error={errors.otp}
        />

        {!expired && (
          <OtpTimer onExpire={() => setExpired(true)} />
        )}

        <div className="mt-4 flex justify-between items-center">
          <ResendOtpButton
            disabled={!expired}
            onClick={() => resendOtp(authUserId)}
          />
          <Button
            onClick={handleVerify}
            isLoading={loading}
          >
            Verify OTP
          </Button>
        </div>
      </AuthCard>
    </AuthLayout>
  );
};

export default OtpVerificationPage;
