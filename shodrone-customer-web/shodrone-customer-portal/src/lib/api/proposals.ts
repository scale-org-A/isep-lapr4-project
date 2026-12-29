import axios from 'axios';

const API_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080';

// Enhanced interface for show proposal matching the API DTO
interface ShowProposal {
  id: string;
  requestId: string;
  templateId: string;
  description: string;
  creationDate: string;
  status: string;
  creatorId: string;
  videoPath?: string;
  videoDescription?: string;
  droneModels: DroneModelInfo[];
  totalDrones: number;
  figures: Figure[];
  insurance?: InsuranceInfo;
  template?: TemplateInfo;
  showRequest?: ShowRequestInfo;
}

// Interface for drone model information
interface DroneModelInfo {
  id: string;
  name: string;
  quantity: number;
  specifications: string;
}

// Interface for figure in a show
interface Figure {
  id: string;
  code: string;
  name: string;
  description: string;
  duration: number;
  position: number;
}

// Interface for insurance information
interface InsuranceInfo {
  amount: number;
  currency: string;
}

// Interface for template information
interface TemplateInfo {
  id: string;
  name: string;
  content: string;
}

// Interface for show request information
interface ShowRequestInfo {
  id: string;
  showDate: string;
  location: string;
  duration: string;
  customerName: string;
}


export interface ScheduledShow {
  proposalId: string;
  proposalDescription: string;
  requestDate: string;
}

// Function to fetch all show proposals for the authenticated user
async function getShowProposals(token: string): Promise<ShowProposal[]> {
  try {
    // Using the waiting endpoint to get proposals with WAITING status
    const response = await axios.get(`${API_URL}/api/showproposal/waiting`, {
      headers: {
        Authorization: `Bearer ${token}`
      },
      timeout: 10000, // 10 second timeout
      validateStatus: (status) => status < 500 // Accept all status codes less than 500
    });
    
    // Check if the request was successful
    if (response.status >= 200 && response.status < 300) {
      // Ensure we always return an array, even if the API returns null or undefined
      return Array.isArray(response.data) ? response.data : [];
    } else if (response.status === 404) {
      // If resource not found, return empty array
      console.log('No proposals found (404 response)');
      return [];
    } else {
      // For other non-500 errors, log and return empty array
      console.log(`API returned status ${response.status}`);
      return [];
    }
  } catch (error) {
    console.error('Error in getShowProposals:', error);
    if (axios.isAxiosError(error)) {
      if (error.response) {
        // Server responded with a status code outside the 2xx range
        console.log(`Server error: ${error.response.status}`);
        if (error.response.status === 404) {
          return [];
        }
      } else if (error.request) {
        // Request was made but no response was received
        console.log('No response received from server');
      } else {
        // Something happened in setting up the request
        console.log('Error setting up request:', error.message);
      }
    }
    // Return empty array instead of throwing to prevent UI errors
    return [];
  }
}


export async function getScheduledShows(token: string): Promise<ScheduledShow[]> {
  const res = await axios.get<ScheduledShow[]>(
    `${API_URL}/api/showproposal/scheduled`,
    { headers: { Authorization: `Bearer ${token}` }, timeout: 10000 }
  );
  if (!res.status.toString().startsWith('2')) {
    throw new Error(`HTTP ${res.status}`);
  }
  return Array.isArray(res.data) ? res.data : [];
}


// Function to fetch a specific show proposal by ID using US373 - Get Show Info
// Always uses the ShowInfoResource endpoint with sp.getId().toString() format
// No fallback to old ShowProposal endpoint - ShowInfo is the primary endpoint
async function getShowProposalById(token: string, id: string): Promise<ShowProposal> {
  try {
    // Always use the ShowInfo endpoint (US373) - no fallback needed
    // ID should be in the format from sp.getId().toString()
    const response = await axios.get(`${API_URL}/api/showinfo/${id}`, {
      headers: {
        Authorization: `Bearer ${token}`
      }
    });
    return response.data;
  } catch (error) {
    if (axios.isAxiosError(error) && error.response) {
      throw new Error(error.response.data.message || 'Failed to fetch show proposal');
    }
    throw new Error('Network error occurred');
  }
}

// Function to accept a show proposal
async function acceptProposal(token: string, id: string, feedback?: string): Promise<void> {
  try {
    console.log('🔄 Accepting proposal:', id, 'with feedback:', feedback);
    await axios.patch(
      `${API_URL}/api/showproposal/${id}?accept=true${feedback ? `&feedback=${encodeURIComponent(feedback)}` : ''}`,
      {},
      {
        headers: {
          Authorization: `Bearer ${token}`
        }
      }
    );
    console.log('✅ Proposal accepted successfully');
  } catch (error) {
    console.error('❌ Failed to accept proposal:', error);
    if (axios.isAxiosError(error) && error.response) {
      throw new Error(error.response.data.message || 'Failed to accept proposal');
    }
    throw new Error('Network error occurred');
  }
}

// Function to reject a show proposal
async function rejectProposal(token: string, id: string, feedback: string): Promise<void> {
  try {
    console.log('🔄 Rejecting proposal:', id, 'with feedback:', feedback);
    await axios.patch(
      `${API_URL}/api/showproposal/${id}?accept=false&feedback=${encodeURIComponent(feedback)}`,
      {},
      {
        headers: {
          Authorization: `Bearer ${token}`
        }
      }
    );
    console.log('✅ Proposal rejected successfully');
  } catch (error) {
    console.error('❌ Failed to reject proposal:', error);
    if (axios.isAxiosError(error) && error.response) {
      throw new Error(error.response.data.message || 'Failed to reject proposal');
    }
    throw new Error('Network error occurred');
  }
}

export { getShowProposals, getShowProposalById, acceptProposal, rejectProposal };
export type { ShowProposal, Figure, DroneModelInfo, InsuranceInfo, TemplateInfo, ShowRequestInfo };
