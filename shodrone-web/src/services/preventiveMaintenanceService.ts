import api from './apiConfig';

export interface PreventiveMaintenanceDTO {
  serialNumber: string;
  modelName: string;
  usageTime: string;
  thresholdHours: number;
}

/**
 * Service for preventive maintenance-related API calls
 */
export const preventiveMaintenanceService = {
  /**
   * List drones requiring preventive maintenance by reference date
   */
  listPreventiveMaintenance: async (referenceDate: string): Promise<PreventiveMaintenanceDTO[]> => {
    try {
      // Try the primary endpoint first
      try {
        const response = await api.get(`/drones/preventive-maintenance?date=${referenceDate}`);
        return response.data;
      } catch (firstError) {
        console.warn('First preventive maintenance endpoint failed, trying alternative endpoint:', firstError);
        // Try alternative endpoint if the first one fails
        const alternativeResponse = await api.get(`/drone/preventive-maintenance?date=${referenceDate}`);
        return alternativeResponse.data;
      }
    } catch (error) {
      console.error('Error fetching preventive maintenance list:', error);
      throw error;
    }
  }
};
