import { LayoutProps } from "./layout.types";

const PageContainer = ({ children }: LayoutProps) => {
  return (
    <div className="px-4 py-6 max-w-7xl mx-auto w-full">
      {children}
    </div>
  );
};

export default PageContainer;
