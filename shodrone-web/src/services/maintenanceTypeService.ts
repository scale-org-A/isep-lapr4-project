import api from './apiConfig';
import { MaintenanceType } from '../types';

/**
 * Service for maintenance type related API calls
 */
export const maintenanceTypeService = {
  /**
   * Get all maintenance types
   */
  getAllMaintenanceTypes: async (): Promise<MaintenanceType[]> => {
    const response = await api.get('/maintenance-types');
    return response.data;
  },

  /**
   * Get maintenance type by ID
   */
  getMaintenanceTypeById: async (id: string): Promise<MaintenanceType> => {
    const response = await api.get(`/maintenance-types/${id}`);
    return response.data;
  },

  /**
   * Create a new maintenance type
   */
  createMaintenanceType: async (maintenanceTypeData: {
      resetUsage: boolean;
      name: string;
      description: string
  }): Promise<MaintenanceType> => {
    const response = await api.post('/maintenance-types', maintenanceTypeData);
    return response.data;
  },

  /**
   * Update maintenance type information
   */
  updateMaintenanceType: async (
    id: string,
    maintenanceTypeData: Partial<Omit<MaintenanceType, 'id' | 'createdAt'>>
  ): Promise<MaintenanceType> => {
    const response = await api.put(`/maintenance-types/${id}`, maintenanceTypeData);
    return response.data;
  },

  /**
   * Toggle maintenance type active status
   */
  toggleMaintenanceTypeStatus: async (id: string, isActive: boolean): Promise<void> => {
    await api.patch(`/maintenance-types/${id}/status`, { isActive: !isActive });
  },

  /**
   * Delete maintenance type
   */
  deleteMaintenanceType: async (id: string): Promise<void> => {
    await api.delete(`/maintenance-types/${id}`);
  }
};

export default maintenanceTypeService;
