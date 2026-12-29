import api from './apiConfig';

interface RegisterUsageRequest {
  droneSerialNumber: string;
  usageTime: string; // Format: HH:mm
}

/**
 * Service for drone usage-related API calls
 */
export const droneUsageService = {
  /**
   * Register usage time for a drone
   */
  registerUsageTime: async (data: RegisterUsageRequest): Promise<void> => {
    try {
      // Try the primary endpoint first
      try {
        await api.post('/drones/usage', data);
      } catch (firstError) {
        console.warn('First usage endpoint failed, trying alternative endpoint:', firstError);
        // Try alternative endpoint if the first one fails
        await api.post('/drone/usage', data);
      }
    } catch (error) {
      console.error('Error registering drone usage time:', error);
      throw error;
    }
  }
};
