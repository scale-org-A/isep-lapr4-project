import api from './apiConfig';  // já aponta para http://localhost:3002/api

// Definimos apenas o “path” relativo a /api
const ENDPOINT = '/proposals';

export interface ShowRequest {
  id: string;
  customerName: string;
  eventDate: string;
  location: string;
  description: string;
}

export interface ProposalTemplate {
  id: string;
  name: string;
  description: string;
}

export interface DroneModel {
  id: string;
  name: string;
  description: string;
}

export interface ShowProposal {
  id?: string;
  requestId: string;
  templateId: string;
  droneModelId: string;
  totalDrones: number;
  description: string;
  creationDate?: string;
  status?: string;
  creatorId?: string;
}

export async function getAvailableShowRequests(): Promise<ShowRequest[]> {
  const response = await api.get<ShowRequest[]>(`${ENDPOINT}/requests`);
  return response.data;
}

export async function getAvailableTemplates(): Promise<ProposalTemplate[]> {
  const response = await api.get<ProposalTemplate[]>(`${ENDPOINT}/templates`);
  return response.data;
}

export async function getAvailableDroneModels(): Promise<DroneModel[]> {
  const response = await api.get<DroneModel[]>(`${ENDPOINT}/drone-models`);
  return response.data;
}

export async function createShowProposal(proposal: ShowProposal): Promise<ShowProposal> {
  const response = await api.post<ShowProposal>(ENDPOINT, proposal);
  return response.data;
}

export async function getUserShowProposals(): Promise<ShowProposal[]> {
  // Use a more specific endpoint to get proposals for the current user
  const response = await api.get<ShowProposal[]>(`${ENDPOINT}/user`);
  console.log('API Response for user proposals:', response.data);
  return response.data;
}

export default {
  getAvailableShowRequests,
  getAvailableTemplates,
  getAvailableDroneModels,
  createShowProposal,
  getUserShowProposals
};
