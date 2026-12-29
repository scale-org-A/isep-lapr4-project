// services/authService.ts
import axios from 'axios';

export type Role = 'ADMIN' | 'DRONE_TECH' | 'SHOW_DESIGNER' | 'CRM_COLLABORATOR' | 'CRM_MANAGER';

export interface UserStorage {
  id: number;
  username: string;
  email: string;
  roles: Role[];
}

export interface LoginResponse {
  token: string;
  user: UserStorage;
}

const API_URL = 'http://localhost:3002/api';

axios.defaults.withCredentials = false;

export const authService = {
  async login(username: string, password: string): Promise<LoginResponse> {
    const resp = await axios.post<LoginResponse>(`${API_URL}/auth/login`, { username, password });
    const { token, user } = resp.data;
    // garante que user.roles é array
    const roles = Array.isArray(user.roles) ? user.roles : [user.roles as any];
    localStorage.setItem('token', token);
    localStorage.setItem('user', JSON.stringify({ ...user, roles }));
    axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
    return { token, user: { ...user, roles } };
  },

  async logout(): Promise<void> {
    try { await axios.post(`${API_URL}/auth/logout`); } catch {}
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    delete axios.defaults.headers.common['Authorization'];
  },

  getCurrentUser(): UserStorage | null {
    const str = localStorage.getItem('user');
    if (!str) return null;
    const u = JSON.parse(str) as UserStorage;
    return { ...u, roles: Array.isArray(u.roles) ? u.roles : [u.roles as any] };
  },

  isAuthenticated(): boolean {
    return !!localStorage.getItem('token');
  },

  setupAuth() {
    const token = localStorage.getItem('token');
    if (token) axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
  }
};
