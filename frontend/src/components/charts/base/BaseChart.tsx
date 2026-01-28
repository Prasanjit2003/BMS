import { BaseChartProps } from "../chart.types";

interface Props extends BaseChartProps {
  children: React.ReactNode;
}

const BaseChart = ({ title, height = 300, children }: Props) => {
  return (
    <div className="bg-white border rounded-lg p-4">
      {title && (
        <h3 className="text-sm font-semibold mb-3">
          {title}
        </h3>
      )}
      <div style={{ height }}>{children}</div>
    </div>
  );
};

export default BaseChart;
