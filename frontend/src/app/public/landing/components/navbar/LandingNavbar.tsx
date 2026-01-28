import { Link } from "react-router-dom";
import AuthDropdown from "./AuthDropdown";
import { LANDING_ROUTES } from "../../constants/landingRoutes";
import { LandingNavLink } from "./navbar.types";

const NAV_LINKS: LandingNavLink[] = [
  { label: "Home", path: LANDING_ROUTES.HOME },
  { label: "About", path: LANDING_ROUTES.ABOUT },
  { label: "Mission & Vision", path: LANDING_ROUTES.MISSION },
  { label: "Contact", path: LANDING_ROUTES.CONTACT },
];

const LandingNavbar = () => {
  return (
    <header className="fixed top-0 w-full bg-white border-b z-50">
      <div className="max-w-7xl mx-auto px-6 h-16 flex items-center justify-between">
        {/* Logo */}
        <Link
          to={LANDING_ROUTES.HOME}
          className="flex items-center gap-2"
        >
          <img
            src="/logos/happy-bank-logo.svg"
            alt="Happy Bank"
            className="h-8"
          />
          <span className="font-bold text-lg text-blue-700">
            HAPPY BANK
          </span>
        </Link>

        {/* Nav Links */}
        <nav className="hidden md:flex gap-6 text-sm text-gray-700">
          {NAV_LINKS.map((link) => (
            <Link
              key={link.path}
              to={link.path}
              className="hover:text-blue-600"
            >
              {link.label}
            </Link>
          ))}
        </nav>

        {/* Auth */}
        <div className="flex items-center gap-4">
          <AuthDropdown />
        </div>
      </div>
    </header>
  );
};

export default LandingNavbar;
