import api from './apiConfig';
import { Template } from '../types';

/**
 * Service for show proposal template-related API calls
 */
export const templateService = {
  /**
   * Get all templates
   */
  getAllTemplates: async (): Promise<Template[]> => {
    const response = await api.get('/templates');
    return response.data;
  },

  /**
   * Create a new template
   */
  createTemplate: async (template: Omit<Template, 'id'>): Promise<Template> => {
    const response = await api.post('/templates', template);
    return response.data;
  },

  /**
   * Update an existing template
   */
  updateTemplate: async (template: Template): Promise<Template> => {
    const response = await api.put(`/templates/${template.id}`, template);
    return response.data;
  },

  /**
   * Delete a template
   */
  deleteTemplate: async (id: string): Promise<void> => {
    await api.delete(`/templates/${id}`);
  }
};
