import axios from 'axios';

const API_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080';

// Interface for login request
interface LoginRequest {
  username: string;
  password: string;
}

// Interface for login response
interface LoginResponse {
  token: string;
  user: {
    id: number;
    username: string;
    email: string;
    roles: string[];
  };
}

// Function to handle user login
async function login(credentials: LoginRequest): Promise<LoginResponse> {
  try {
    const response = await axios.post(`${API_URL}/api/auth/login`, credentials);
    return response.data;
  } catch (error) {
    if (axios.isAxiosError(error) && error.response) {
      throw new Error(error.response.data.message || 'Login failed');
    }
    throw new Error('Network error occurred');
  }
}

// Function to validate token
async function validateToken(token: string): Promise<boolean> {
  try {
    const response = await axios.get(`${API_URL}/api/auth/validate`, {
      headers: {
        Authorization: `Bearer ${token}`
      }
    });
    return !!response.data;
  } catch (error) {
    return false;
  }
}

// Function to handle user logout
async function logout(token: string): Promise<void> {
  try {
    await axios.post(
      `${API_URL}/api/auth/logout`, 
      {}, 
      {
        headers: {
          Authorization: `Bearer ${token}`
        }
      }
    );
    // Clear local storage
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  } catch (error) {
    console.error('Logout error:', error);
    // Still remove from local storage even if API call fails
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  }
}

export { login, validateToken, logout };
export type { LoginRequest, LoginResponse };
