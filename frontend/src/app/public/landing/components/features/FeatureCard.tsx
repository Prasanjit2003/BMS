import { FeatureItem } from "./features.constants";

interface Props {
  feature: FeatureItem;
}

const FeatureCard = ({ feature }: Props) => {
  return (
    <div className="bg-white border rounded-xl p-6 text-center hover:shadow-lg transition">
      <div className="flex justify-center mb-4">
        <img
          src={feature.icon}
          alt={feature.title}
          className="h-12 w-12"
        />
      </div>

      <h3 className="text-lg font-semibold text-gray-800">
        {feature.title}
      </h3>

      <p className="text-sm text-gray-600 mt-2">
        {feature.description}
      </p>
    </div>
  );
};

export default FeatureCard;
