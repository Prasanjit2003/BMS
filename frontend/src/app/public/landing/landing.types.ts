/**
 * Hero carousel slide
 */
export interface HeroSlide {
  id: string;
  title: string;
  description: string;
  image: string;
}

/**
 * Feature card (bank features)
 */
export interface LandingFeature {
  id: string;
  title: string;
  description: string;
  icon: string;
}

/**
 * Trust / credibility indicators
 */
export interface TrustIndicator {
  id: string;
  label: string;
  value: string;
}

/**
 * Analytics preview cards
 */
export interface AnalyticsMetric {
  id: string;
  label: string;
  value: string | number;
}
