import LineChart from "./LineChart";
import { TimeSeriesPoint } from "./chart.types";

interface Props {
  title?: string;
  data: TimeSeriesPoint[];
}

const TimeSeriesChart = ({ title, data }: Props) => {
  return <LineChart title={title} data={data} />;
};

export default TimeSeriesChart;
