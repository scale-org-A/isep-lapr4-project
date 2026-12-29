import React, { createContext, useContext, useState, useEffect } from 'react';
import { authService, Role, UserStorage, LoginResponse } from '../services/authService';

interface AuthContextType {
  user: UserStorage | null;
  isAuthenticated: boolean;
  loading: boolean;
  login: (u: string, p: string) => Promise<LoginResponse>;
  logout: () => Promise<void>;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [user, setUser] = useState<UserStorage | null>(null);
  const [isAuthenticated, setIsAuthenticated] = useState<boolean>(false);
  const [loading, setLoading] = useState<boolean>(true);

  useEffect(() => {
    authService.setupAuth();
    const u = authService.getCurrentUser();
    console.log('🧩 [AuthContext] getCurrentUser() →', u);
    setUser(u);
    setIsAuthenticated(!!u);
    setLoading(false);
  }, []);

  const login = async (username: string, password: string) => {
    setLoading(true);
    const resp = await authService.login(username, password);
    console.log('🧩 [AuthContext] login() responsed user:', resp.user);
    setUser(resp.user);
    setIsAuthenticated(true);
    setLoading(false);
    return resp;
  };

  const logout = async () => {
    setLoading(true);
    await authService.logout();
    setUser(null);
    setIsAuthenticated(false);
    setLoading(false);
  };

  return (
    <AuthContext.Provider value={{ user, isAuthenticated, loading, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = (): AuthContextType => {
  const ctx = useContext(AuthContext);
  if (!ctx) throw new Error('useAuth must be inside AuthProvider');
  return ctx;
};
