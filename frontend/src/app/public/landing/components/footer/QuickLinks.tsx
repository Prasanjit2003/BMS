import { Link } from "react-router-dom";
import { FooterLink } from "./footer.types";
import { LANDING_ROUTES } from "../../constants/landingRoutes";

const LINKS: FooterLink[] = [
  { label: "About Us", path: LANDING_ROUTES.ABOUT },
  { label: "Mission & Vision", path: LANDING_ROUTES.MISSION },
  { label: "Contact", path: LANDING_ROUTES.CONTACT },
];

const QuickLinks = () => {
  return (
    <div>
      <h4 className="text-sm font-semibold text-gray-800 mb-2">
        Quick Links
      </h4>
      <ul className="space-y-1">
        {LINKS.map((link) => (
          <li key={link.path}>
            <Link
              to={link.path}
              className="text-sm text-gray-600 hover:text-blue-600"
            >
              {link.label}
            </Link>
          </li>
        ))}
      </ul>
    </div>
  );
};

export default QuickLinks;
