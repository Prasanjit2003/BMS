import { HeroSlideData } from "./hero.types";

/**
 * Hero carousel slides
 * Images must exist in /public/images
 */
export const HERO_SLIDES: HeroSlideData[] = [
  {
    id: "hero-1",
    title: "Welcome to Happy Bank",
    description:
      "A modern digital banking experience built on trust and security.",
    image: "/images/hero-1.jpg",
  },
  {
    id: "hero-2",
    title: "Secure. Reliable. Scalable.",
    description:
      "Bank-grade authentication, compliance, and analytics.",
    image: "/images/hero-2.jpg",
  },
  {
    id: "hero-3",
    title: "Insights That Matter",
    description:
      "Real-time analytics powering smarter financial decisions.",
    image: "/images/hero-3.jpg",
  },
];
