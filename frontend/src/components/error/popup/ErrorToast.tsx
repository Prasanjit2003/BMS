import { AppError } from "../error.types";

interface Props {
  error: AppError;
}

const ErrorToast = ({ error }: Props) => {
  return (
    <div className="fixed bottom-4 right-4 bg-red-600 text-white px-4 py-2 rounded shadow">
      {error.message}
    </div>
  );
};

export default ErrorToast;
