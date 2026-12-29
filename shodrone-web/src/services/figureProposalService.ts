import api from './apiConfig';
import { ShowProposal, Figure } from '../types';
import { showProposalService } from './showProposalService';
import { listActiveFigures } from './figureService';

const ENDPOINT = '/show-proposals';

export interface AddFigurePayload {
  figureId: string;
  position: number;
}

export async function getDraftProposals(): Promise<ShowProposal[]> {
  return await showProposalService.getAllDraftProposals();
}

export async function getActiveFigures(): Promise<Figure[]> {
  return await listActiveFigures();
}

export async function addFigureToProposal(
  proposalId: string,
  payload: AddFigurePayload,
): Promise<ShowProposal> {
  const response = await api.post<ShowProposal>(
    `${ENDPOINT}/${proposalId}/figures`,
    payload,
  );
  return response.data;
}

export default {
  getDraftProposals,
  getActiveFigures,
  addFigureToProposal,
};
