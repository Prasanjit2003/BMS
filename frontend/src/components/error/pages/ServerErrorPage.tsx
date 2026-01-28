const ServerErrorPage = () => {
  return (
    <div className="h-screen flex flex-col items-center justify-center">
      <h1 className="text-3xl font-bold text-red-700">500</h1>
      <p className="text-gray-600 mt-2">
        Internal server error. Please try again later.
      </p>
    </div>
  );
};

export default ServerErrorPage;
