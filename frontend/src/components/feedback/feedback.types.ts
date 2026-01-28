export type FeedbackVariant = "info" | "success" | "warning";

export interface FeedbackProps {
  title?: string;
  message: string;
  onClose?: () => void;
}
