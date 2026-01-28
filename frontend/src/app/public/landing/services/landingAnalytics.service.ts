import http from "@/services/http/axios.config";
import { LandingAnalyticsResponse } from "../components/analytics/analytics.types";

export const fetchLandingAnalytics =
  async (): Promise<LandingAnalyticsResponse> => {
    const response = await http.get<LandingAnalyticsResponse>(
      "/analytics/public/summary"
    );
    return response.data;
  };
