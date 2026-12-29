// components/ProtectedRoute.tsx
import React, { ReactNode, useState, useEffect } from 'react';
import { Navigate, useLocation } from 'react-router-dom';
import api from '../services/apiConfig';
import { useAuth } from '../contexts/AuthContext';
import { Role } from '../services/authService';  // ← adicione esta linha

interface ProtectedRouteProps {
  children: ReactNode;
  requiredRoles?: Role[];
}

const ProtectedRoute: React.FC<ProtectedRouteProps> = ({ children, requiredRoles }) => {
  const { user, isAuthenticated } = useAuth();
  const [checking, setChecking] = useState(true);
  const location = useLocation();

  useEffect(() => {
    // valida no backend
    api.get('/auth/validate')
      .then(() => setChecking(false))
      .catch(() => setChecking(false));
  }, []);

  if (checking) return <div>Carregando...</div>;

  if (!isAuthenticated) {
    return <Navigate to="/login" state={{ from: location }} replace />;
  }

  if (requiredRoles && user) {
    const ok = user.roles.some(r => requiredRoles.includes(r));
    if (!ok) return <Navigate to="/dashboard" replace />;
  }

  return <>{children}</>;
};

export default ProtectedRoute;
