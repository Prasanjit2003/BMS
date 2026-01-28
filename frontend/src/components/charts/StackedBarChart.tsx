import {
  BarChart,
  Bar,
  XAxis,
  YAxis,
  Tooltip,
  ResponsiveContainer,
} from "recharts";
import BaseChart from "./base/BaseChart";

interface Props {
  title?: string;
  data: any[];
  keys: string[];
}

const StackedBarChart = ({ title, data, keys }: Props) => {
  return (
    <BaseChart title={title}>
      <ResponsiveContainer width="100%" height="100%">
        <BarChart data={data}>
          <XAxis dataKey="name" />
          <YAxis />
          <Tooltip />
          {keys.map((key, i) => (
            <Bar
              key={key}
              dataKey={key}
              stackId="a"
              fill={`hsl(${i * 60}, 70%, 50%)`}
            />
          ))}
        </BarChart>
      </ResponsiveContainer>
    </BaseChart>
  );
};

export default StackedBarChart;
