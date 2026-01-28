import SidebarMenu from "./SidebarMenu";

const Sidebar = () => {
  return (
    <aside className="w-64 bg-white border-r hidden md:block">
      <SidebarMenu />
    </aside>
  );
};

export default Sidebar;
