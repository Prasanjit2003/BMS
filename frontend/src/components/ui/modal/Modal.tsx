import { ModalProps } from "./modal.types";

const Modal = ({ isOpen, onClose, title, children }: ModalProps) => {
  if (!isOpen) return null;

  return (
    <div className="fixed inset-0 bg-black/40 flex items-center justify-center z-50">
      <div className="bg-white rounded p-6 w-full max-w-md">
        {title && <h3 className="text-lg font-semibold mb-2">{title}</h3>}
        {children}
        <button
          onClick={onClose}
          className="mt-4 text-sm text-blue-600"
        >
          Close
        </button>
      </div>
    </div>
  );
};

export default Modal;
