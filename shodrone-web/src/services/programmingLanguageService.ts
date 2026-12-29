import api from './apiConfig';
import { ProgrammingLanguage } from '../types';

interface RegisterProgrammingLanguageRequest {
  name: string;
  version: string;
  fqcn: string; // Fully Qualified Class Name
}

export const programmingLanguageService = {
  // Get all programming languages
  getProgrammingLanguages: async (): Promise<ProgrammingLanguage[]> => {
    try {
      // Try all possible endpoints that might be used in the Java controller
      try {
        const response = await api.get('/programming-languages');
        return response.data;
      } catch (firstError) {
        console.warn('Programming languages endpoint failed, trying alternative:', firstError);
        try {
          const secondResponse = await api.get('/drone-models/programming-languages');
          return secondResponse.data;
        } catch (secondError) {
          console.warn('Second programming languages endpoint failed:', secondError);
          throw secondError;
        }
      }
    } catch (error) {
      console.error('Error fetching programming languages:', error);
      throw error;
    }
  },

  // Register a new programming language
  registerProgrammingLanguage: async (data: RegisterProgrammingLanguageRequest): Promise<ProgrammingLanguage> => {
    try {
      // Try the main endpoint first
      try {
        const response = await api.post('/programming-languages', data);
        return response.data;
      } catch (firstError) {
        console.warn('First register endpoint failed, trying alternative endpoint:', firstError);
        // Try alternative endpoint if the first one fails
        const alternativeResponse = await api.post('/drone-models/programming-languages', data);
        return alternativeResponse.data;
      }
    } catch (error) {
      console.error('Error registering programming language:', error);
      throw error;
    }
  },

  // Validate a programming language
  validateProgrammingLanguage: async (languageId: string, file: File): Promise<string[]> => {
    try {
      const formData = new FormData();
      formData.append('file', file);
      
      // Try the primary endpoint
      const response = await api.post(`/programming-languages/${languageId}/validate`, formData, {
        headers: {
          'Content-Type': 'multipart/form-data'
        }
      });
      return response.data;
    } catch (error) {
      try {
        // Fallback to the secondary endpoint
        const formData = new FormData();
        formData.append('file', file);
        
        const response = await api.post(`/drone-models/programming-languages/${languageId}/validate`, formData, {
          headers: {
            'Content-Type': 'multipart/form-data'
          }
        });
        return response.data;
      } catch (secondError) {
        console.error('Failed to validate programming language:', secondError);
        throw new Error('Failed to validate programming language. Please try again later.');
      }
    }
  }
};
