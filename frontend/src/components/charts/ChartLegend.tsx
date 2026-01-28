interface Props {
  items: { label: string; color: string }[];
}

const ChartLegend = ({ items }: Props) => {
  return (
    <div className="flex gap-4 text-xs mt-2">
      {items.map((item) => (
        <div key={item.label} className="flex items-center gap-1">
          <span
            className="w-3 h-3 rounded"
            style={{ backgroundColor: item.color }}
          />
          {item.label}
        </div>
      ))}
    </div>
  );
};

export default ChartLegend;
