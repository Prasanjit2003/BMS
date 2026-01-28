import AddressBlock from "./AddressBlock";
import QuickLinks from "./QuickLinks";
import SocialLinks from "./SocialLinks";

const LandingFooter = () => {
  return (
    <footer className="bg-gray-100 border-t mt-16">
      <div className="max-w-7xl mx-auto px-6 py-10 grid grid-cols-1 md:grid-cols-3 gap-8">
        <AddressBlock />
        <QuickLinks />
        <SocialLinks />
      </div>

      <div className="border-t py-4 text-center text-xs text-gray-500">
        © {new Date().getFullYear()} Happy Bank. All rights reserved.
      </div>
    </footer>
  );
};

export default LandingFooter;
