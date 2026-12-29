
/**
 * Retorna os headers padrão (incluindo Authorization, se houver token).
 */
export function getAuthHeaders(): Record<string, string> {
  const token = localStorage.getItem('token');
  console.log('[getAuthHeaders] token do localStorage:', token); // ← debug
  const headers: Record<string, string> = {
    'Content-Type': 'application/json',
  };
  if (token) {
    headers['Authorization'] = `Bearer ${token}`;
  }
  return headers;
}

/**
 * Lê o corpo da resposta como texto e converte para objeto, ou retorna string bruta em caso de falha.
 */
export async function parseResponseBody(response: Response): Promise<string | any> {
  const raw = await response.text();
  try {
    return JSON.parse(raw);
  } catch {
    return raw;
  }
}

/**
 * Lança um erro apropriado caso o status seja >= 400.
 */
export function throwIfErrorStatus(
  status: number,
  parsedBody: any,
  default409Msg?: string
): never | void {
  if (status === 409) {
    const mensagem = (parsedBody && parsedBody.message) ? parsedBody.message : default409Msg;
    throw new Error(mensagem);
  }
  if (status >= 400) {
    const mensagem = (parsedBody && parsedBody.message)
      ? parsedBody.message
      : JSON.stringify(parsedBody) || `Erro ${status}`;
    throw new Error(mensagem);
  }
}
