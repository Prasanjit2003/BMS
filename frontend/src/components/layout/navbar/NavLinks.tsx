import { NavLink } from "./navbar.types";

interface Props {
  links: NavLink[];
}

const NavLinks = ({ links }: Props) => {
  return (
    <div className="flex gap-4">
      {links.map((link) => (
        <span
          key={link.path}
          className="text-sm text-gray-700 cursor-pointer hover:text-blue-600"
        >
          {link.label}
        </span>
      ))}
    </div>
  );
};

export default NavLinks;
