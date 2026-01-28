const Logo = () => {
  return (
    <div className="flex items-center gap-2">
      <img
        src="/logos/logo.svg"
        alt="Happy Bank"
        className="h-8"
      />
      <span className="font-bold text-lg text-blue-700">
        HAPPY BANK
      </span>
    </div>
  );
};

export default Logo;
