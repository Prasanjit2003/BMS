import {
  HeroSlide,
  LandingFeature,
  TrustIndicator,
} from "../landing.types";

/**
 * Hero carousel slides
 */
export const HERO_SLIDES: HeroSlide[] = [
  {
    id: "slide-1",
    title: "Modern Digital Banking",
    description:
      "Experience secure, fast, and reliable banking with Happy Bank.",
    image: "/images/hero-1.jpg",
  },
  {
    id: "slide-2",
    title: "Bank-Grade Security",
    description:
      "OTP, role-based access, and compliance-first architecture.",
    image: "/images/hero-2.jpg",
  },
  {
    id: "slide-3",
    title: "Analytics-Driven Insights",
    description:
      "Real-time analytics for smarter financial decisions.",
    image: "/images/hero-3.jpg",
  },
];

/**
 * Feature section
 */
export const LANDING_FEATURES: LandingFeature[] = [
  {
    id: "feature-1",
    title: "Secure Authentication",
    description:
      "Multi-factor authentication with OTP and JWT.",
    icon: "/icons/secure.svg",
  },
  {
    id: "feature-2",
    title: "Role-Based Dashboards",
    description:
      "Dedicated dashboards for Admin, Employee, and Customer.",
    icon: "/icons/bank.svg",
  },
  {
    id: "feature-3",
    title: "Advanced Analytics",
    description:
      "Charts, KPIs, and trends powered by backend analytics.",
    icon: "/icons/analytics.svg",
  },
];

/**
 * Trust indicators
 */
export const TRUST_INDICATORS: TrustIndicator[] = [
  {
    id: "trust-1",
    label: "Active Customers",
    value: "1M+",
  },
  {
    id: "trust-2",
    label: "Transactions Processed",
    value: "50M+",
  },
  {
    id: "trust-3",
    label: "Compliance Score",
    value: "99.9%",
  },
];
