import LandingNavbar from "../components/navbar/LandingNavbar";
import HeroCarousel from "../components/hero/HeroCarousel";
import AnalyticsPreview from "../components/analytics/AnalyticsPreview";
import FeaturesSection from "../components/features/FeaturesSection";
import TrustIndicators from "../components/trust/TrustIndicators";
import LandingFooter from "../components/footer/LandingFooter";

const LandingPage = () => {
  return (
    <div className="min-h-screen bg-white">
      {/* Navbar */}
      <LandingNavbar />

      {/* Offset for fixed navbar */}
      <div className="pt-16">
        {/* Hero */}
        <HeroCarousel />

        {/* Analytics Preview (public, safe) */}
        <AnalyticsPreview />

        {/* Features */}
        <FeaturesSection />

        {/* Trust / Credibility */}
        <TrustIndicators />

        {/* Footer */}
        <LandingFooter />
      </div>
    </div>
  );
};

export default LandingPage;
