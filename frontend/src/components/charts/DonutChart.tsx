import { PieChart, Pie, Cell } from "recharts";
import BaseChart from "./base/BaseChart";
import { ChartDataPoint } from "./chart.types";
import { defaultColors } from "./base/chart.utils";

interface Props {
  title?: string;
  data: ChartDataPoint[];
}

const DonutChart = ({ title, data }: Props) => {
  return (
    <BaseChart title={title}>
      <PieChart width={250} height={250}>
        <Pie
          data={data}
          dataKey="value"
          innerRadius={60}
          outerRadius={100}
        >
          {data.map((_, i) => (
            <Cell
              key={i}
              fill={defaultColors[i % defaultColors.length]}
            />
          ))}
        </Pie>
      </PieChart>
    </BaseChart>
  );
};

export default DonutChart;
