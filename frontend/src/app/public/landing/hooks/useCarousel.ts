import { useEffect, useState } from "react";

interface UseCarouselOptions {
  length: number;
  interval?: number;
}

export const useCarousel = ({
  length,
  interval = 5000,
}: UseCarouselOptions) => {
  const [activeIndex, setActiveIndex] = useState(0);

  useEffect(() => {
    if (length <= 1) return;

    const timer = setInterval(() => {
      setActiveIndex((prev) => (prev + 1) % length);
    }, interval);

    return () => clearInterval(timer);
  }, [length, interval]);

  const goTo = (index: number) => {
    if (index >= 0 && index < length) {
      setActiveIndex(index);
    }
  };

  return {
    activeIndex,
    goTo,
  };
};
