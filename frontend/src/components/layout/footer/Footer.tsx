import AddressBlock from "./AddressBlock";
import QuickLinks from "./QuickLinks";
import SocialIcons from "./SocialIcons";

const Footer = () => {
  return (
    <footer className="bg-gray-100 px-6 py-8 grid grid-cols-1 md:grid-cols-3 gap-4">
      <AddressBlock />
      <QuickLinks />
      <SocialIcons />
    </footer>
  );
};

export default Footer;
