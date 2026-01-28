import Modal from "./Modal";

interface Props {
  isOpen: boolean;
  onConfirm: () => void;
  onClose: () => void;
  message: string;
}

const ConfirmationModal = ({
  isOpen,
  onConfirm,
  onClose,
  message,
}: Props) => {
  return (
    <Modal isOpen={isOpen} onClose={onClose} title="Confirm">
      <p>{message}</p>
      <div className="flex gap-2 mt-4">
        <button onClick={onConfirm} className="text-red-600">
          Confirm
        </button>
        <button onClick={onClose}>Cancel</button>
      </div>
    </Modal>
  );
};

export default ConfirmationModal;
