import {
  AreaChart as RAreaChart,
  Area,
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

const AreaChart = ({ title, data }: Props) => {
  return (
    <BaseChart title={title}>
      <ResponsiveContainer width="100%" height="100%">
        <RAreaChart data={data}>
          <XAxis dataKey="date" />
          <YAxis />
          <Tooltip />
          <Area
            dataKey="value"
            stroke="#7c3aed"
            fill="#ddd6fe"
          />
        </RAreaChart>
      </ResponsiveContainer>
    </BaseChart>
  );
};

export default AreaChart;
