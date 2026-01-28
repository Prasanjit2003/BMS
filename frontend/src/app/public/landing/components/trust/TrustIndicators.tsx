import { TRUST_ITEMS } from "./trust.constants";

const TrustIndicators = () => {
  return (
    <section className="py-14 bg-white border-t">
      <div className="max-w-7xl mx-auto px-6">
        <div className="grid grid-cols-2 md:grid-cols-4 gap-8 text-center">
          {TRUST_ITEMS.map((item) => (
            <div key={item.id}>
              <div className="text-3xl font-bold text-blue-700">
                {item.value}
              </div>
              <div className="mt-1 text-sm font-medium text-gray-800">
                {item.label}
              </div>
              {item.description && (
                <div className="mt-1 text-xs text-gray-500">
                  {item.description}
                </div>
              )}
            </div>
          ))}
        </div>
      </div>
    </section>
  );
};

export default TrustIndicators;
