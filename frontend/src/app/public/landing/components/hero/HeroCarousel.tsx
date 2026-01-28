import { useEffect, useState } from "react";
import { HERO_SLIDES } from "./hero.constants";
import HeroSlide from "./HeroSlide";

const SLIDE_INTERVAL = 5000; // 5 seconds

const HeroCarousel = () => {
  const [activeIndex, setActiveIndex] = useState(0);

  useEffect(() => {
    const timer = setInterval(() => {
      setActiveIndex(
        (prev) => (prev + 1) % HERO_SLIDES.length
      );
    }, SLIDE_INTERVAL);

    return () => clearInterval(timer);
  }, []);

  return (
    <section className="relative h-[70vh] w-full overflow-hidden">
      {HERO_SLIDES.map((slide, index) => (
        <HeroSlide
          key={slide.id}
          slide={slide}
          active={index === activeIndex}
        />
      ))}

      {/* Indicators */}
      <div className="absolute bottom-6 left-1/2 -translate-x-1/2 flex gap-2">
        {HERO_SLIDES.map((_, index) => (
          <button
            key={index}
            onClick={() => setActiveIndex(index)}
            className={`w-3 h-3 rounded-full ${
              index === activeIndex
                ? "bg-white"
                : "bg-white/50"
            }`}
          />
        ))}
      </div>
    </section>
  );
};

export default HeroCarousel;
