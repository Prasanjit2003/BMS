import { SidebarItemConfig } from "./sidebar.types";

interface Props {
  item: SidebarItemConfig;
}

const SidebarItem = ({ item }: Props) => {
  return (
    <div className="flex items-center gap-2 px-4 py-2 hover:bg-gray-100 cursor-pointer">
      <i className={`bi ${item.icon}`} />
      <span className="text-sm">{item.label}</span>
    </div>
  );
};

export default SidebarItem;
