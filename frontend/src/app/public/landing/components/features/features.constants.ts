export interface FeatureItem {
  id: string;
  title: string;
  description: string;
  icon: string;
}

export const FEATURES: FeatureItem[] = [
  {
    id: "feature-secure",
    title: "Bank-Grade Security",
    description:
      "Multi-factor authentication, JWT security, OTP verification, and strict role-based access control.",
    icon: "/icons/secure.svg",
  },
  {
    id: "feature-analytics",
    title: "Advanced Analytics",
    description:
      "Real-time dashboards, KPIs, charts, fraud signals, and compliance insights.",
    icon: "/icons/analytics.svg",
  },
  {
    id: "feature-digital",
    title: "Fully Digital Banking",
    description:
      "Seamless account management, transactions, loans, KYC, and notifications.",
    icon: "/icons/bank.svg",
  },
];
