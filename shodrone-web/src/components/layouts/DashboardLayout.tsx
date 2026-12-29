import React from 'react';
import Sidebar from '../navigation/Sidebar';
import { useAuth } from '../../contexts/AuthContext';

type DashboardLayoutProps = {
  children: React.ReactNode;
  hideUserInfo?: boolean;
};

const DashboardLayout: React.FC<DashboardLayoutProps> = ({ children, hideUserInfo = false }) => {
  const { user } = useAuth();

  return (
    <div className="flex min-h-screen bg-gray-50">
      <Sidebar />
      <div className="flex-1 p-6 md:p-8 overflow-auto">
        <div className="max-w-7xl mx-auto">
          {!hideUserInfo && user && (
            <div className="mb-8">
              <div className="bg-white border border-gray-200 rounded-lg p-5 shadow-sm">
                <div className="flex justify-between items-center">
                  <div>
                    <h2 className="text-xl font-semibold text-gray-800">Welcome, {user.username}</h2>
                    <p className="text-gray-500 mt-1">Your roles: {user.roles.join(', ')}</p>
                  </div>
                  <div className="text-right">
                    <p className="font-medium text-blue-600">{user.username}</p>
                    <p className="text-sm text-gray-500">{user.email}</p>
                    <p className="text-xs text-gray-400 mt-1">
                      {user.roles.length > 0 ? user.roles.join(', ') : 'No roles assigned'}
                    </p>
                  </div>
                </div>
              </div>
            </div>
          )}
          {children}
        </div>
      </div>
    </div>
  );
};

export default DashboardLayout;
