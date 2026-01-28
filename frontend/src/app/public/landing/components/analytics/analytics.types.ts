export interface LandingAnalyticsMetric {
  id: string;
  label: string;
  value: number | string;
}

export interface LandingAnalyticsResponse {
  customers: number;
  transactions: number;
  revenue: number;
}
