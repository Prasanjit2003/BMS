import { useEffect, useState } from "react";
import AnalyticsCards from "./AnalyticsCards";
import AnalyticsCharts from "./AnalyticsCharts";
import { fetchLandingAnalytics } from "../../services/landingAnalytics.service";
import {
  LandingAnalyticsMetric,
} from "./analytics.types";
import { ChartDataPoint } from "@/components/charts";

const AnalyticsPreview = () => {
  const [metrics, setMetrics] = useState<LandingAnalyticsMetric[]>([]);
  const [chartData, setChartData] = useState<ChartDataPoint[]>([]);
  const [error, setError] = useState(false);

  useEffect(() => {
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

        setChartData([
          { name: "Customers", value: data.customers },
          { name: "Transactions", value: data.transactions },
          { name: "Revenue", value: data.revenue },
        ]);
      })
      .catch(() => {
        // Landing page must never break
        setError(true);
      });
  }, []);

  if (error) {
    return null; // Silent fail (bank-grade landing behavior)
  }

  return (
    <section className="mt-12">
      <h2 className="text-xl font-semibold mb-4 text-center">
        Banking at a Glance
      </h2>

      <AnalyticsCards metrics={metrics} />
      <AnalyticsCharts data={chartData} />
    </section>
  );
};

export default AnalyticsPreview;
