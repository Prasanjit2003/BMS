import { LandingAnalyticsMetric } from "./analytics.types";

interface Props {
  metrics: LandingAnalyticsMetric[];
}

const AnalyticsCards = ({ metrics }: Props) => {
  return (
    <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
      {metrics.map((metric) => (
        <div
          key={metric.id}
          className="bg-white border rounded-lg p-4 text-center"
        >
          <div className="text-2xl font-bold text-blue-600">
            {metric.value}
          </div>
          <div className="text-sm text-gray-500 mt-1">
            {metric.label}
          </div>
        </div>
      ))}
    </div>
  );
};

export default AnalyticsCards;
