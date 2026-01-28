import { useEffect, useState } from "react";
import { fetchLandingAnalytics } from "../services/landingAnalytics.service";
import { LandingAnalyticsMetric } from "../components/analytics/analytics.types";

export const useLandingAnalytics = () => {
  const [metrics, setMetrics] = useState<LandingAnalyticsMetric[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(false);

  useEffect(() => {
    setLoading(true);

    fetchLandingAnalytics()
      .then((data) => {
        setMetrics([
          {
            id: "customers",
            label: "Customers",
            value: data.customers,
          },
          {
            id: "transactions",
            label: "Transactions",
            value: data.transactions,
          },
          {
            id: "revenue",
            label: "Revenue",
            value: `₹${data.revenue}`,
          },
        ]);
      })
      .catch(() => {
        // Silent failure – landing page should not break
        setError(true);
      })
      .finally(() => {
        setLoading(false);
      });
  }, []);

  return {
    metrics,
    loading,
    error,
  };
};
