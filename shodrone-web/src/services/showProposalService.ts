import api from './apiConfig';
import { ShowProposal } from '../types';

/**
 * Service for show proposal-related API calls
 */
export const showProposalService = {
  /**
   * Get all show proposals in DRAFT status
   */
  getAllDraftProposals: async (): Promise<ShowProposal[]> => {
    const response = await api.get('/show-proposals/draft');
    return response.data;
  },

  /**
   * Generate and validate document for a show proposal
   */
  generateAndValidateDocument: async (proposalId: string): Promise<ShowProposal> => {
    const response = await api.post(`/show-proposals/${proposalId}/generate-document`);
    return response.data;
  },

  /**
   * Get show proposal by ID
   */
  getShowProposalById: async (id: string): Promise<ShowProposal> => {
    const response = await api.get(`/show-proposals/${id}`);
    return response.data;
  },

  /**
   * Get all show proposals (for sending to customers)
   */
  getAllShowProposals: async (): Promise<ShowProposal[]> => {
    const response = await api.get('/proposals');
    return response.data;
  },

  /**
   * Check if a proposal has been tested successfully
   */
  checkIfTested: async (proposalId: string): Promise<boolean> => {
    const response = await api.get(`/proposals/${proposalId}/test-status`);
    return response.data.tested;
  },

  /**
   * Send proposal document to customer representatives
   */
  sendProposalToCustomer: async (proposalId: string): Promise<void> => {
    await api.post(`/proposals/${proposalId}/send`);
  }
};
