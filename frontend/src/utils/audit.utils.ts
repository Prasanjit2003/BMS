export const generateCorrelationId = (): string => {
  return `HB-${Date.now()}-${Math.floor(Math.random() * 100000)}`;
};

export const getClientMetadata = () => {
  return {
    userAgent: navigator.userAgent,
    language: navigator.language,
    platform: navigator.platform,
    timestamp: new Date().toISOString(),
  };
};
