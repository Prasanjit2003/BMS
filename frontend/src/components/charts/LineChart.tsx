import {
  LineChart as RLineChart,
  Line,
  XAxis,
  YAxis,
  Tooltip,
  ResponsiveContainer,
} from "recharts";
import BaseChart from "./base/BaseChart";
import { TimeSeriesPoint } from "./chart.types";

interface Props {
  title?: string;
  data: TimeSeriesPoint[];
}

const LineChart = ({ title, data }: Props) => {
  return (
    <BaseChart title={title}>
      <ResponsiveContainer width="100%" height="100%">
        <RLineChart data={data}>
          <XAxis dataKey="date" />
          <YAxis />
          <Tooltip />
          <Line
            type="monotone"
            dataKey="value"
            stroke="#2563eb"
            strokeWidth={2}
          />
        </RLineChart>
      </ResponsiveContainer>
    </BaseChart>
  );
};

export default LineChart;
