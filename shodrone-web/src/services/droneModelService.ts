import api from './apiConfig';
import { DroneModel, DroneWindBehavior, ProgrammingLanguage } from '../types';

interface CreateDroneModelRequest {
  name: string;
  windBehaviors: DroneWindBehavior[];
  // Match the Java backend expectation
  programmingLanguageId?: string | number;
  // Keep the old format for backward compatibility
  programmingLanguage?: ProgrammingLanguage;
  // Quantity of drones to create
  quantity: number;
}

export const droneModelService = {
  // Get all drone models
  getDroneModels: async (): Promise<DroneModel[]> => {
    try {
      // Try the correct endpoint first
      try {
        const response = await api.get('/drone-models');
        return response.data;
      } catch (firstError) {
        console.warn('First endpoint failed, trying alternative endpoint:', firstError);
        // Try alternative endpoint if the first one fails
        const alternativeResponse = await api.get('/dronemodels');
        return alternativeResponse.data;
      }
    } catch (error) {
      console.error('Error fetching drone models:', error);
      throw error;
    }
  },

  // Get a specific drone model by ID
  getDroneModel: async (id: string): Promise<DroneModel> => {
    try {
      const response = await api.get(`/drone-models/${id}`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching drone model ${id}:`, error);
      throw error;
    }
  },

  // Create a new drone model
  createDroneModel: async (droneModelData: CreateDroneModelRequest): Promise<DroneModel> => {
    try {
      return (await api.post('/drone-models', droneModelData)).data;
    } catch (firstError: any) {
      // If the primary endpoint is missing (404) fall back; otherwise surface the real error
      if (firstError.response?.status === 404) {
        try {
          return (await api.post('/dronemodels', droneModelData)).data;
        } catch (altErr) {
          console.error('Alternative endpoint also failed:', altErr);
          throw altErr;
        }
      }
      // Re-throw validation (400) or server (500) errors so UI can display backend message
      throw firstError;
    }
  },

  // Get all programming languages
  getProgrammingLanguages: async (): Promise<ProgrammingLanguage[]> => {
    try {
      // Try all possible endpoints that might be used in the Java controller
      try {
        const response = await api.get('/programming-languages');
        return response.data;
      } catch (firstError) {
        console.warn('First programming languages endpoint failed, trying alternative:', firstError);
        try {
          const secondResponse = await api.get('/drone-models/programming-languages');
          return secondResponse.data;
        } catch (secondError) {
          console.warn('Second programming languages endpoint failed, trying another alternative:', secondError);
          try {
            const thirdResponse = await api.get('/dronemodels/programming-languages');
            return thirdResponse.data;
          } catch (thirdError) {
            console.warn('Third programming languages endpoint failed, trying final alternative:', thirdError);
            // Try without the /api prefix as a last resort
            const finalResponse = await fetch('http://localhost:3002/programming-languages');
            if (!finalResponse.ok) {
              throw new Error(`HTTP error! status: ${finalResponse.status}`);
            }
            return await finalResponse.json();
          }
        }
      }
    } catch (error) {
      console.error('Error fetching programming languages:', error);
      throw error;
    }
  }
};
