import api from './apiConfig';
import { CustomerRepresentative } from '../types';

/**
 * Service for customer representative-related API calls
 */
export const customerRepresentativeService = {
  /**
   * Get all active customer representatives
   */
  getAllActiveRepresentatives: async (): Promise<CustomerRepresentative[]> => {
    try {
      const response = await api.get('/customer-representatives/active');
      return response.data;
    } catch (error) {
      console.error('Error fetching active customer representatives:', error);
      return [];
    }
  },

  /**
   * Get customer representative by ID
   */
  getRepresentativeById: async (id: string): Promise<CustomerRepresentative> => {
    const response = await api.get(`/customer-representatives/${id}`);
    return response.data;
  },

  /**
   * Disable a customer representative
   */
  disableRepresentative: async (id: string): Promise<CustomerRepresentative> => {
    const response = await api.put(`/customer-representatives/${id}/disable`);
    return response.data;
  },

  /**
   * Edit a customer representative
   */
  updateRepresentative: async (
    id: string,
    representativeData: {
      name?: string;
      email?: string;
      phoneNumber?: string;
    }
  ): Promise<CustomerRepresentative> => {
    const response = await api.put(`/customer-representatives/${id}`, representativeData);
    return response.data;
  }
};
