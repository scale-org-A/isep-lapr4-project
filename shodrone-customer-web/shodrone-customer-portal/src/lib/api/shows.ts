import axios from 'axios';
import type { ShowProposal, Figure } from './proposals';

const API_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080';

// Interface for show
interface Show {
  id: string;
  title: string;
  description: string;
  status: 'SCHEDULED' | 'COMPLETED' | 'CANCELLED';
  showDate: string;
  location: string;
  duration: number;
  figures: Figure[];
  droneModels: DroneModel[];
}

// Interface for drone model
interface DroneModel {
  id: string;
  name: string;
  description: string;
  specifications: string;
}

// Function to fetch all accepted show proposals for the authenticated user
async function getShows(token: string): Promise<ShowProposal[]> {
  try {
    // Using the accepted endpoint to get proposals with ACCEPTED status
    const response = await axios.get(`${API_URL}/api/showproposal/accepted`, {
      headers: {
        Authorization: `Bearer ${token}`
      }
    });
    // Ensure we always return an array, even if the API returns null or undefined
    return Array.isArray(response.data) ? response.data : [];
  } catch (error) {
    if (axios.isAxiosError(error) && error.response) {
      // If the API returns a 404 or similar status, return an empty array instead of throwing
      if (error.response.status === 404) {
        return [];
      }
      throw new Error(error.response.data.message || 'Failed to fetch shows');
    }
    throw new Error('Network error occurred');
  }
}

// Function to fetch a specific show by ID using the showinfo endpoint
async function getShowById(token: string, id: string): Promise<Show> {
  try {
    const response = await axios.get(`${API_URL}/api/showinfo/${id}`, {
      headers: {
        Authorization: `Bearer ${token}`
      }
    });
    return response.data;
  } catch (error) {
    if (axios.isAxiosError(error) && error.response) {
      throw new Error(error.response.data.message || 'Failed to fetch show');
    }
    throw new Error('Network error occurred');
  }
}

export { getShows, getShowById };
export type { Show, DroneModel };
