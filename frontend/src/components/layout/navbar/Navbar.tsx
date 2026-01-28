import Logo from "./Logo";
import AuthDropdown from "./AuthDropdown";
import UserMenu from "./UserMenu";

const Navbar = () => {
  return (
    <header className="h-14 bg-white border-b flex items-center justify-between px-4">
      <Logo />
      <div className="flex items-center gap-4">
        <AuthDropdown />
        <UserMenu />
      </div>
    </header>
  );
};

export default Navbar;
