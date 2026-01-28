import { FeedbackProps } from "./feedback.types";

const WarningBanner = ({ title, message, onClose }: FeedbackProps) => {
  return (
    <div className="flex items-start justify-between gap-3 bg-yellow-50 border border-yellow-200 text-yellow-800 px-4 py-3 rounded-md">
      <div>
        {title && (
          <p className="font-semibold text-sm">{title}</p>
        )}
        <p className="text-sm">{message}</p>
      </div>

      {onClose && (
        <button
          onClick={onClose}
          className="text-sm font-bold hover:text-yellow-600"
        >
          ✕
        </button>
      )}
    </div>
  );
};

export default WarningBanner;
