export interface TrustItem {
  id: string;
  label: string;
  value: string;
  description?: string;
}

export const TRUST_ITEMS: TrustItem[] = [
  {
    id: "trust-customers",
    label: "Customers",
    value: "1M+",
    description: "Active retail & corporate customers",
  },
  {
    id: "trust-transactions",
    label: "Transactions",
    value: "50M+",
    description: "Processed securely every year",
  },
  {
    id: "trust-uptime",
    label: "Platform Uptime",
    value: "99.99%",
    description: "Highly available banking services",
  },
  {
    id: "trust-compliance",
    label: "Compliance",
    value: "100%",
    description: "Audit & regulatory aligned",
  },
];
