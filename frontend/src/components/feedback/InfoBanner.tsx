import { FeedbackProps } from "./feedback.types";

const InfoBanner = ({ title, message, onClose }: FeedbackProps) => {
  return (
    <div className="flex items-start justify-between gap-3 bg-blue-50 border border-blue-200 text-blue-800 px-4 py-3 rounded-md">
      <div>
        {title && (
          <p className="font-semibold text-sm">{title}</p>
        )}
        <p className="text-sm">{message}</p>
      </div>

      {onClose && (
        <button
          onClick={onClose}
          className="text-sm font-bold hover:text-blue-600"
        >
          ✕
        </button>
      )}
    </div>
  );
};

export default InfoBanner;
