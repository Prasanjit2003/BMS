import { SIDEBAR_ITEMS } from "./sidebar.config";
import SidebarItem from "./SidebarItem";

const SidebarMenu = () => {
  return (
    <>
      {SIDEBAR_ITEMS.map((item) => (
        <SidebarItem key={item.path} item={item} />
      ))}
    </>
  );
};

export default SidebarMenu;
