import { FeedbackProps } from "./feedback.types";

const SuccessBanner = ({ title, message, onClose }: FeedbackProps) => {
  return (
    <div className="flex items-start justify-between gap-3 bg-green-50 border border-green-200 text-green-800 px-4 py-3 rounded-md">
      <div>
        {title && (
          <p className="font-semibold text-sm">{title}</p>
        )}
        <p className="text-sm">{message}</p>
      </div>

      {onClose && (
        <button
          onClick={onClose}
          className="text-sm font-bold hover:text-green-600"
        >
          ✕
        </button>
      )}
    </div>
  );
};

export default SuccessBanner;
