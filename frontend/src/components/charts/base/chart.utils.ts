export const defaultColors = [
  "#2563eb", // blue
  "#16a34a", // green
  "#dc2626", // red
  "#f59e0b", // amber
  "#7c3aed", // violet
];

export const formatNumber = (value: number) =>
  new Intl.NumberFormat("en-IN").format(value);
