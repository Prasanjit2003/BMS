import { TooltipProps } from "./tooltip.types";

const Tooltip = ({ text, children }: TooltipProps) => {
  return (
    <div className="group relative inline-block">
      {children}
      <span className="absolute hidden group-hover:block bg-black text-white text-xs rounded px-2 py-1 -top-6 left-1/2 -translate-x-1/2">
        {text}
      </span>
    </div>
  );
};

export default Tooltip;
