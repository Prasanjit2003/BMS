import Modal from "@/components/ui/modal/Modal";
import { AppError } from "../error.types";

interface Props {
  error: AppError | null;
  onClose: () => void;
}

const ErrorPopup = ({ error, onClose }: Props) => {
  if (!error) return null;

  return (
    <Modal isOpen={true} onClose={onClose} title="Error">
      <p className="text-sm text-gray-700">{error.message}</p>
    </Modal>
  );
};

export default ErrorPopup;
