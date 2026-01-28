import BarChart from "@/components/charts/BarChart";
import { ChartDataPoint } from "@/components/charts";

interface Props {
  data: ChartDataPoint[];
}

const AnalyticsCharts = ({ data }: Props) => {
  return (
    <div className="mt-6">
      <BarChart
        title="Platform Activity Overview"
        data={data}
      />
    </div>
  );
};

export default AnalyticsCharts;
