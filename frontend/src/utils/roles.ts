export const ROLES = {
  ADMIN: "ADMIN",
  EMPLOYEE: "EMPLOYEE",
  CUSTOMER: "CUSTOMER",
} as const;

export type Role = typeof ROLES[keyof typeof ROLES];

export const ROLE_PRIORITY: Record<Role, number> = {
  ADMIN: 3,
  EMPLOYEE: 2,
  CUSTOMER: 1,
};
