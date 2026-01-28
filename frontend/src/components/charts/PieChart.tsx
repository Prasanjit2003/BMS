import {
  PieChart as RPieChart,
  Pie,
  Cell,
  Tooltip,
  ResponsiveContainer,
} from "recharts";
import BaseChart from "./base/BaseChart";
import { ChartDataPoint } from "./chart.types";
import { defaultColors } from "./base/chart.utils";

interface Props {
  title?: string;
  data: ChartDataPoint[];
}

const PieChart = ({ title, data }: Props) => {
  return (
    <BaseChart title={title}>
      <ResponsiveContainer width="100%" height="100%">
        <RPieChart>
          <Pie data={data} dataKey="value" nameKey="name">
            {data.map((_, i) => (
              <Cell
                key={i}
                fill={defaultColors[i % defaultColors.length]}
              />
            ))}
          </Pie>
          <Tooltip />
        </RPieChart>
      </ResponsiveContainer>
    </BaseChart>
  );
};

export default PieChart;
