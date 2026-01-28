export const formatCurrency = (amount: number): string => {
  return new Intl.NumberFormat("en-IN", {
    style: "currency",
    currency: "INR",
  }).format(amount);
};

export const maskAccountNumber = (accountNumber: string): string => {
  if (accountNumber.length < 4) return "****";
  return `**** **** ${accountNumber.slice(-4)}`;
};

export const maskEmail = (email: string): string => {
  const [user, domain] = email.split("@");
  return `${user.slice(0, 2)}****@${domain}`;
};
