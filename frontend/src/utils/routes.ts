/**
 * Route path constants
 */

export const ROUTES = {
  PUBLIC: {
    LANDING: "/",
    LOGIN: "/auth/login",
    REGISTER: "/auth/register",
    OTP: "/auth/otp",
  },

  ADMIN: {
    ROOT: "/admin",
    DASHBOARD: "/admin/dashboard",
    USERS: "/admin/users",
    ACCOUNTS: "/admin/accounts",
    TRANSACTIONS: "/admin/transactions",
    LOANS: "/admin/loans",
    ANALYTICS: "/admin/analytics",
    COMPLIANCE: "/admin/compliance",
    FRAUD: "/admin/fraud",
  },

  EMPLOYEE: {
    ROOT: "/employee",
    DASHBOARD: "/employee/dashboard",
    ACCOUNTS: "/employee/accounts",
    TRANSACTIONS: "/employee/transactions",
    LOANS: "/employee/loans",
    KYC: "/employee/kyc",
    ANALYTICS: "/employee/analytics",
  },

  CUSTOMER: {
    ROOT: "/customer",
    DASHBOARD: "/customer/dashboard",
    ACCOUNTS: "/customer/accounts",
    TRANSACTIONS: "/customer/transactions",
    LOANS: "/customer/loans",
    KYC: "/customer/kyc",
    PROFILE: "/customer/profile",
  },
} as const;
