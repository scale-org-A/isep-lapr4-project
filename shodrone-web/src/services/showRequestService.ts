import api from './apiConfig';
import { ShowRequest, Address } from '../types';

/**
 * Service for show request-related API calls
 */
export const showRequestService = {
  /**
   * Get all show requests
   */
  getAllShowRequests: async (): Promise<ShowRequest[]> => {
    const response = await api.get('/show-requests');
    return response.data;
  },

  /**
   * Get show requests by customer VAT
   */
  getShowRequestsByCustomer: async (customerVAT: string): Promise<ShowRequest[]> => {
    const response = await api.get(`/show-requests/customer/${customerVAT}`);
    return response.data;
  },

  /**
   * Get show request by ID
   */
  getShowRequestById: async (id: string): Promise<ShowRequest> => {
    const response = await api.get(`/show-requests/${id}`);
    return response.data;
  },

  /**
   * Create a new show request
   */
  createShowRequest: async (requestData: {
    customerVAT: string;
    date: string;
    location: Address;
    hasStage: boolean;
    duration: string;
    extraInfo?: string;
    description: string;
    numberOfDrones: number;
  }): Promise<ShowRequest> => {
    const response = await api.post('/show-requests', requestData);
    return response.data;
  },

  /**
   * Update show request status
   */
  updateShowRequestStatus: async (id: string, status: 'PENDING' | 'APPROVED' | 'REJECTED' | 'COMPLETED'): Promise<void> => {
    await api.patch(`/show-requests/${id}/status`, { status });
  }
};
