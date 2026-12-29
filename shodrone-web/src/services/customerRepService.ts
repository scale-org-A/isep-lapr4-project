import api from './apiConfig';
import { CustomerRepresentative } from '../types';

/**
 * Service for customer representative-related API calls
 */
export const customerRepService = {
  /**
   * Get all representatives
   */
  getAllRepresentatives: async (): Promise<CustomerRepresentative[]> => {
    const response = await api.get('/customer-representatives');
    return response.data;
  },

  /**
   * Get representatives by customer ID
   */
  getRepresentativesByCustomerId: async (customerId: string): Promise<CustomerRepresentative[]> => {
    const response = await api.get(`/customer-representatives/customer/${customerId}`);
    return response.data;
  },

  /**
   * Get representative by ID
   */
  getRepresentativeById: async (id: string): Promise<CustomerRepresentative> => {
    const response = await api.get(`/customer-representatives/${id}`);
    return response.data;
  },

  /**
   * Add a new customer representative
   */
  addRepresentative: async (representativeData: {
    customerId: string;
    name: string;
    email: string;
    phoneNumber: string;
    position: string;
  }): Promise<CustomerRepresentative> => {
    const response = await api.post('/customer-representatives', representativeData);
    return response.data;
  },

  /**
   * Update a customer representative
   */
  updateRepresentative: async (
    id: string,
    representativeData: {
      name?: string;
      email?: string;
      phoneNumber?: string;
      position?: string;
    }
  ): Promise<void> => {
    await api.put(`/customer-representatives/${id}`, representativeData);
  },

  /**
   * Disable a customer representative
   */
  disableRepresentative: async (id: string): Promise<void> => {
    await api.put(`/customer-representatives/${id}/disable`);
  },

  /**
   * Enable a customer representative
   */
  enableRepresentative: async (id: string): Promise<void> => {
    await api.put(`/customer-representatives/${id}/enable`);
  }
};
