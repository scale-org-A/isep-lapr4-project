import api from './apiConfig';
import { Drone, DroneModel, DroneMaintenanceRecord } from '../types';

interface AddDroneRequest {
  serialNumber: string;
  acquisitionDate: string;
  model: string;
}

/**
 * Service for drone-related API calls
 */
export const droneService = {
  /**
   * Get all drones
   */
  getAllDrones: async (): Promise<Drone[]> => {
    try {
      // Try the primary endpoint first
      try {
        const response = await api.get('/drones');
        return response.data;
      } catch (firstError) {
        console.warn('First drones endpoint failed, trying alternative endpoint:', firstError);
        // Try alternative endpoint if the first one fails
        const alternativeResponse = await api.get('/drone');
        return alternativeResponse.data;
      }
    } catch (error) {
      console.error('Error fetching drones:', error);
      throw error;
    }
  },

  /**
   * Get all drone models
   */
  getAllDroneModels: async (): Promise<DroneModel[]> => {
    try {
      // Try the primary endpoint first
      try {
        const response = await api.get('/drone-models');
        return response.data;
      } catch (firstError) {
        console.warn('First drone models endpoint failed, trying alternative endpoint:', firstError);
        // Try alternative endpoint if the first one fails
        const alternativeResponse = await api.get('/dronemodels');
        return alternativeResponse.data;
      }
    } catch (error) {
      console.error('Error fetching drone models:', error);
      throw error;
    }
  },

  /**
   * Get drones by model name
   */
  getDronesByModel: async (modelName: string): Promise<Drone[]> => {
    const response = await api.get(`/drones/model/${modelName}`);
    return response.data;
  },

  /**
   * Get active drones (not retired)
   */
  getActiveDrones: async (): Promise<Drone[]> => {
    const response = await api.get('/drones/active');
    return response.data;
  },

  /**
   * Add a drone to inventory with maintenance record
   */
  addDrone: async (droneData: { acquisitionDate: string; serialNumber: string; model: string }): Promise<Drone> => {
    // Convert to the format expected by the API
    const apiRequest = {
      serialNumber: droneData.serialNumber,
      acquisitionDate: droneData.acquisitionDate,
      droneModelName: droneData.model,
    };
    
    try {
      // Try the primary endpoint first
      try {
        const response = await api.post('/drones', apiRequest);
        return response.data;
      } catch (firstError) {
        console.warn('First drone endpoint failed, trying alternative endpoint:', firstError);
        // Try alternative endpoint if the first one fails
        const alternativeResponse = await api.post('/drone', apiRequest);
        return alternativeResponse.data;
      }
    } catch (error) {
      console.error('Error adding drone:', error);
      throw error;
    }
  },

  /**
   * Remove a drone from inventory
   */
  removeDrone: async (serialNumber: string): Promise<void> => {
    await api.delete(`/drones/${serialNumber}`);
  }
};

// Drone model service is now in a separate file: droneModelService.ts
