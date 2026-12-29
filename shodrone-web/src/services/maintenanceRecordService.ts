import api from './apiConfig';
import { DroneMaintenanceRecord } from '../types';

interface AddMaintenanceRecordRequest {
  droneSerialNumber: string;
  maintenanceTypeName: string;
  date: string;
  description: string;
}

/**
 * Service for drone maintenance record related API calls
 */
export const maintenanceRecordService = {
  /**
   * Get all maintenance records
   */
  getAllMaintenanceRecords: async (): Promise<DroneMaintenanceRecord[]> => {
    const response = await api.get('/maintenance-records');
    return response.data;
  },

  /**
   * Get maintenance records for a specific drone
   */
  getDroneMaintenanceRecords: async (droneSerialNumber: string): Promise<DroneMaintenanceRecord[]> => {
    const response = await api.get(`/drones/${droneSerialNumber}/maintenance-records`);
    return response.data;
  },

  /**
   * Add a maintenance record
   */
  addMaintenanceRecord: async (recordData: AddMaintenanceRecordRequest): Promise<DroneMaintenanceRecord> => {
    const response = await api.post('/maintenance-records', recordData);
    return response.data;
  },

  /**
   * Get maintenance record by ID
   */
  getMaintenanceRecordById: async (id: string): Promise<DroneMaintenanceRecord> => {
    const response = await api.get(`/maintenance-records/${id}`);
    return response.data;
  },

  /**
   * Delete maintenance record
   */
  deleteMaintenanceRecord: async (id: string): Promise<void> => {
    await api.delete(`/maintenance-records/${id}`);
  }
};

export default maintenanceRecordService;
