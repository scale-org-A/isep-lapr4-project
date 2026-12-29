
import { FigureCategory } from '../types';
import { getAuthHeaders, parseResponseBody, throwIfErrorStatus } from './apiUtils';

// API base URL - points to your Spring Boot backend
const API_URL = 'http://localhost:3002/api';
const REST_API_BASE_URL = `${API_URL}/figurecategories`;

/**
 * Define o payload para criação de nova categoria.
 */
export interface AddFigureCategoryRequest {
  name: string;
  description: string;
}

/**
 * Payload para atualização (patch) de descrição de categoria existente.
 */
export interface UpdateFigureCategoryDescriptionRequest {
  newDescription: string;
}

/**
 * Devolve uma Promise que resolve com o array de FigureCategory.
 */
export const listFigureCategories = (): Promise<FigureCategory[]> => {
  return fetch(REST_API_BASE_URL, {
    headers: getAuthHeaders(),
  })
    .then(async (res) => {
      if (!res.ok) {
        throw new Error(`Erro ao carregar categorias: ${res.status}`);
      }
      const arr = (await res.json()) as FigureCategory[];
      return arr.map(fc => ({
        ...fc,
        createdAt: new Date(fc.createdAt).toLocaleString(),
        lastModified: new Date(fc.lastModified).toLocaleString(),
      }));
    });
};

/**
 * Cria uma nova categoria (POST /api/figurecategories).
 */
export async function createFigureCategory(
  payload: AddFigureCategoryRequest
): Promise<void> {
  const response = await fetch(REST_API_BASE_URL, {
    method: 'POST',
    headers: getAuthHeaders(),
    body: JSON.stringify(payload),
  });

  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody, `Categoria '${payload.name}' já existe`);
  // se chegar aqui, status está entre 200 e 399
}

/**
 * Atualiza apenas a descrição de uma categoria existente (PATCH /api/figurecategories/{name}).
 * Retorna a categoria atualizada.
 */
export async function updateFigureCategory(
  name: string,
  newDescription: string
): Promise<FigureCategory> {
  const response = await fetch(`${REST_API_BASE_URL}/${encodeURIComponent(name)}`, {
    method: 'PATCH',
    headers: getAuthHeaders(),
    body: JSON.stringify({ newDescription }),
  });

  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody);
  return parsedBody as FigureCategory;
}

/**
 * Alterna (toggle) o estado de ativa/inativa de uma categoria (PATCH /api/figurecategories/{name}/toggle).
 * Retorna a categoria atualizada.
 */
export async function toggleFigureCategory(name: string): Promise<FigureCategory> {
  const response = await fetch(`${REST_API_BASE_URL}/${encodeURIComponent(name)}/toggle`, {
    method: 'PATCH',
    headers: getAuthHeaders(),
  });

  const parsedBody = await parseResponseBody(response);
  throwIfErrorStatus(response.status, parsedBody);
  return parsedBody as FigureCategory;
}
