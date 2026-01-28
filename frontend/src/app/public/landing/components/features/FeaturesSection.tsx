import FeatureCard from "./FeatureCard";
import { FEATURES } from "./features.constants";

const FeaturesSection = () => {
  return (
    <section className="py-16 bg-gray-50">
      <div className="max-w-7xl mx-auto px-6">
        <h2 className="text-2xl md:text-3xl font-bold text-center text-gray-800">
          Why Choose Happy Bank?
        </h2>

        <p className="text-center text-gray-600 mt-3 max-w-2xl mx-auto">
          A modern banking platform built with security, compliance,
          and performance at its core.
        </p>

        <div className="mt-10 grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 gap-6">
          {FEATURES.map((feature) => (
            <FeatureCard
              key={feature.id}
              feature={feature}
            />
          ))}
        </div>
      </div>
    </section>
  );
};

export default FeaturesSection;
