export interface ChartDataPoint {
  name: string;
  value: number;
}

export interface TimeSeriesPoint {
  date: string;
  value: number;
}

export interface BaseChartProps {
  title?: string;
  height?: number;
}
