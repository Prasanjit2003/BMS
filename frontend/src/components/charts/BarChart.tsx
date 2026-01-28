import {
  BarChart as RBarChart,
  Bar,
  XAxis,
  YAxis,
  Tooltip,
  ResponsiveContainer,
} from "recharts";
import BaseChart from "./base/BaseChart";
import { ChartDataPoint } from "./chart.types";

interface Props {
  title?: string;
  data: ChartDataPoint[];
}

const BarChart = ({ title, data }: Props) => {
  return (
    <BaseChart title={title}>
      <ResponsiveContainer width="100%" height="100%">
        <RBarChart data={data}>
          <XAxis dataKey="name" />
          <YAxis />
          <Tooltip />
          <Bar dataKey="value" fill="#16a34a" />
        </RBarChart>
      </ResponsiveContainer>
    </BaseChart>
  );
};

export default BarChart;
