import api from './apiConfig';      // já sabe baseURL = http://localhost:3002/api
import { ShowProposal } from './proposalService';

const ENDPOINT = '/proposals/videos';

export interface VideoUploadResponse {
  proposalId: string;
  videoPath: string;
  videoDescription: string;
  uploadDate: string;
}

export async function getAvailableProposals(): Promise<ShowProposal[]> {
  const response = await api.get<ShowProposal[]>(`${ENDPOINT}/available`);
  return response.data;
}

export async function uploadVideo(
  proposalId: string,
  videoFile: File,
  description: string
): Promise<VideoUploadResponse> {
  const formData = new FormData();
  formData.append('proposalId', proposalId);
  formData.append('videoFile', videoFile);
  formData.append('description', description);

  const response = await api.post<VideoUploadResponse>(`${ENDPOINT}/upload`, formData, {
    headers: { 'Content-Type': 'multipart/form-data' },
  });
  return response.data;
}

export default {
  getAvailableProposals,
  uploadVideo,
};
