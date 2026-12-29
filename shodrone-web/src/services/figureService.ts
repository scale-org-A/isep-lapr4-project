
import { Figure } from '../types';
import { getAuthHeaders, parseResponseBody, throwIfErrorStatus } from './apiUtils';

const API_URL = 'http://localhost:3002/api';
const REST_API_BASE_URL = `${API_URL}/figures`;

/**
 * Define o payload para criação de nova figura.
 */
export interface AddFigureRequest {
  name: string;
  designationCode: string;
  description: string;
  categoryId: string;
}

/**
 * Cria uma nova figura (POST /api/figures).
 * Recebe um objeto AddFigureRequest e retorna a Figure criada.
 */
export async function createFigure(
  payload: AddFigureRequest
): Promise<Figure> {
  const response = await fetch(REST_API_BASE_URL, {
    method: 'POST',
    headers: getAuthHeaders(),
    body: JSON.stringify(payload),
  });

  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(
    response.status,
    parsedBody,
    `Figura '${payload.name}' já existe`
  );

  return parsedBody as Figure;
}

/**
 * Lists all active figures
 */
export async function listActiveFigures(): Promise<Figure[]> {
  const response = await fetch(`${REST_API_BASE_URL}/active`, {
    method: 'GET',
    headers: getAuthHeaders(),
  });

  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, 'Failed to fetch active figures');

  return parsedBody as Figure[];
}

/**
 * Lists all figures with a specific code
 */
export async function listFiguresByCode(code: string): Promise<Figure[]> {
  const response = await fetch(`${REST_API_BASE_URL}/code/${code}`, {
    method: 'GET',
    headers: getAuthHeaders(),
  });

  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, `Failed to fetch figures with code ${code}`);

  return parsedBody as Figure[];
}

/**
 * Decommissions a figure
 */
export async function listCategories(): Promise<string[]> {
  const response = await fetch(`${REST_API_BASE_URL}/categories`, {
    method: 'GET',
    headers: getAuthHeaders(),
  });
  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, 'Failed to fetch figure categories');
  return parsedBody as string[];
}

/**
 * Searches figures by category name
 */
export async function searchByCategory(categoryName: string): Promise<Figure[]> {
  const response = await fetch(`${REST_API_BASE_URL}/search/by-category?name=${encodeURIComponent(categoryName)}`, {
    method: 'GET',
    headers: getAuthHeaders(),
  });
  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, 'Failed to search figures by category');
  return parsedBody as Figure[];
}

/**
 * Searches figures by keyword(s) (comma-separated)
 */
export async function searchByKeyword(keywords: string[]): Promise<Figure[]> {
  const query = keywords.map(k => encodeURIComponent(k.trim())).join(',');
  const response = await fetch(`${REST_API_BASE_URL}/search/by-keywords?keywords=${query}`, {
    method: 'GET',
    headers: getAuthHeaders(),
  });
  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, 'Failed to search figures by keywords');
  return parsedBody as Figure[];
}

/**
 * Searches figures by category AND keywords
 */
export async function searchByCategoryAndKeyword(categoryName: string, keywords: string[]): Promise<Figure[]> {
  const query = keywords.map(k => encodeURIComponent(k.trim())).join(',');
  const response = await fetch(`${REST_API_BASE_URL}/search/by-category-keywords?category=${encodeURIComponent(categoryName)}&keywords=${query}`, {
    method: 'GET',
    headers: getAuthHeaders(),
  });
  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, 'Failed to search figures by category & keywords');
  return parsedBody as Figure[];
}

export async function decommissionFigure(code: string, version: number): Promise<boolean> {
  const response = await fetch(`${REST_API_BASE_URL}/${code}/decommission`, {
    method: 'PUT',
    headers: {
      ...getAuthHeaders(),
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({ version }),
  });

  if (response.status === 204) {
    return true;
  }

  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, 'Failed to decommission figure');

  return false;
}
