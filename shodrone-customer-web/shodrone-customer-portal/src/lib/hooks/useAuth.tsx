'use client';

import { createContext, useContext, useState, useEffect, ReactNode } from 'react';
import { login as apiLogin, logout as apiLogout, validateToken } from '../api/auth';
import type { LoginResponse } from '../api/auth';

interface User {
  id: number;
  username: string;
  email: string;
  roles: string[];
}

interface AuthContextType {
  user: User | null;
  token: string | null;
  isLoading: boolean;
  error: string | null;
  login: (username: string, password: string) => Promise<void>;
  logout: () => Promise<void>;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

// Constants for better session management
const TOKEN_STORAGE_KEY = 'shodrone_auth_token';
const USER_STORAGE_KEY = 'shodrone_user_data';
const TOKEN_EXPIRY_KEY = 'shodrone_token_expiry';
const REFRESH_INTERVAL = 5 * 60 * 1000; // 5 minutes
const TOKEN_VALIDITY_HOURS = 24; // 24 hours

function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<User | null>(null);
  const [token, setToken] = useState<string | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  // Helper function to set token with expiry
  const setTokenWithExpiry = (tokenValue: string, userData: User) => {
    const expiryTime = Date.now() + (TOKEN_VALIDITY_HOURS * 60 * 60 * 1000);
    
    // Store in localStorage with expiry
    localStorage.setItem(TOKEN_STORAGE_KEY, tokenValue);
    localStorage.setItem(USER_STORAGE_KEY, JSON.stringify(userData));
    localStorage.setItem(TOKEN_EXPIRY_KEY, expiryTime.toString());
    
    // Set cookie with longer expiry for middleware
    const maxAge = TOKEN_VALIDITY_HOURS * 60 * 60; // seconds
    document.cookie = `token=${tokenValue}; path=/; max-age=${maxAge}; samesite=strict; secure=${window.location.protocol === 'https:'}`;
    
    // Update state
    setToken(tokenValue);
    setUser(userData);
  };

  // Helper function to check if token is expired
  const isTokenExpired = (): boolean => {
    const expiryTime = localStorage.getItem(TOKEN_EXPIRY_KEY);
    if (!expiryTime) return true;
    
    return Date.now() > parseInt(expiryTime);
  };

  // Helper function to clear all auth data
  const clearAuthData = () => {
    // Clear localStorage
    localStorage.removeItem(TOKEN_STORAGE_KEY);
    localStorage.removeItem(USER_STORAGE_KEY);
    localStorage.removeItem(TOKEN_EXPIRY_KEY);
    
    // Clear cookie
    document.cookie = 'token=; path=/; expires=Thu, 01 Jan 1970 00:00:00 GMT';
    
    // Clear state
    setToken(null);
    setUser(null);
    setError(null);
  };

  // Validate token periodically
  useEffect(() => {
    let intervalId: NodeJS.Timeout;
    
    const validateCurrentToken = async () => {
      const currentToken = localStorage.getItem(TOKEN_STORAGE_KEY);
      
      if (currentToken && !isTokenExpired()) {
        try {
          const isValid = await validateToken(currentToken);
          if (!isValid) {
            console.log('Token validation failed, clearing auth data');
            clearAuthData();
          }
        } catch (error) {
          console.error('Token validation error:', error);
          clearAuthData();
        }
      } else if (currentToken && isTokenExpired()) {
        console.log('Token expired, clearing auth data');
        clearAuthData();
      }
    };

    if (token) {
      // Validate immediately
      validateCurrentToken();
      
      // Set up periodic validation
      intervalId = setInterval(validateCurrentToken, REFRESH_INTERVAL);
    }

    return () => {
      if (intervalId) {
        clearInterval(intervalId);
      }
    };
  }, [token]);

  // Initialize auth state from localStorage and cookies
  useEffect(() => {
    const initializeAuth = async () => {
      try {
        const storedToken = localStorage.getItem(TOKEN_STORAGE_KEY);
        const storedUser = localStorage.getItem(USER_STORAGE_KEY);
        
        if (storedToken && storedUser && !isTokenExpired()) {
          // Validate token with the server
          const isValid = await validateToken(storedToken);
          
          if (isValid) {
            const userData = JSON.parse(storedUser);
            setToken(storedToken);
            setUser(userData);
            
            // Ensure cookie is set for middleware
            const expiryTime = localStorage.getItem(TOKEN_EXPIRY_KEY);
            const remainingTime = expiryTime ? Math.max(0, parseInt(expiryTime) - Date.now()) / 1000 : 0;
            
            if (remainingTime > 0) {
              document.cookie = `token=${storedToken}; path=/; max-age=${Math.floor(remainingTime)}; samesite=strict; secure=${window.location.protocol === 'https:'}`;
            }
            
            console.log('Auth initialized successfully from stored data');
          } else {
            // Token is invalid, clear stored data
            console.log('Stored token is invalid, clearing data');
            clearAuthData();
          }
        } else {
          // No valid stored data, clear everything
          clearAuthData();
        }
      } catch (error) {
        console.error('Auth initialization error:', error);
        clearAuthData();
      } finally {
        setIsLoading(false);
      }
    };

    initializeAuth();
  }, []);

  const login = async (username: string, password: string) => {
    setIsLoading(true);
    setError(null);
    
    try {
      const response: LoginResponse = await apiLogin({ username, password });
      
      // Store auth data with improved persistence
      setTokenWithExpiry(response.token, response.user);
      
      console.log('Login successful, session will persist for', TOKEN_VALIDITY_HOURS, 'hours');
    } catch (error) {
      setError(error instanceof Error ? error.message : 'Login failed');
      throw error;
    } finally {
      setIsLoading(false);
    }
  };

  const logout = async () => {
    setIsLoading(true);
    
    try {
      if (token) {
        await apiLogout(token);
      }
      
      console.log('Logout successful, clearing all auth data');
    } catch (error) {
      console.error('Logout error:', error);
    } finally {
      clearAuthData();
      setIsLoading(false);
    }
  };

  const value = {
    user,
    token,
    isLoading,
    error,
    login,
    logout
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (context === undefined) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
}

export { AuthProvider };
export type { User };
