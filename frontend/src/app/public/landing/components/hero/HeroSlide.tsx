import { HeroSlideData } from "./hero.types";

interface Props {
  slide: HeroSlideData;
  active: boolean;
}

const HeroSlide = ({ slide, active }: Props) => {
  return (
    <div
      className={`absolute inset-0 transition-opacity duration-700 ${
        active ? "opacity-100" : "opacity-0"
      }`}
    >
      <img
        src={slide.image}
        alt={slide.title}
        className="w-full h-full object-cover"
      />

      {/* Overlay */}
      <div className="absolute inset-0 bg-black/40 flex items-center">
        <div className="max-w-4xl px-6">
          <h1 className="text-3xl md:text-5xl font-bold text-white">
            {slide.title}
          </h1>
          <p className="mt-4 text-lg text-gray-200 max-w-2xl">
            {slide.description}
          </p>
        </div>
      </div>
    </div>
  );
};

export default HeroSlide;
