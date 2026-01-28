export interface OtpFormValues {
  otp: string;
}

export const validateOtp = (values: OtpFormValues) => {
  const errors: Partial<OtpFormValues> = {};

  if (!values.otp) {
    errors.otp = "OTP is required";
  } else if (!/^\d{6}$/.test(values.otp)) {
    errors.otp = "OTP must be 6 digits";
  }

  return errors;
};
