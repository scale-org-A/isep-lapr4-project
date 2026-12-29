import React, { useState, useEffect } from 'react';
import UsersList from './UsersList';
import AddUserForm from './AddUserForm';
import { FiUsers, FiUserPlus, FiSettings, FiGrid, FiList, FiPlusCircle, FiActivity, FiUser, FiUserCheck, FiUserX } from 'react-icons/fi';
import { getAllUsers, User } from '../../services/userService';
import { createIconElement } from '../../utils/iconUtils';

/**
 * Main user management component that combines the list and form views
 * with a modern dashboard layout.
 */
const UserManagement: React.FC = () => {
  const [activeView, setActiveView] = useState<'dashboard' | 'list' | 'add'>('dashboard');
  const [users, setUsers] = useState<User[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  
  useEffect(() => {
    loadUsers();
  }, []);
  
  const loadUsers = async () => {
    try {
      setLoading(true);
      const data = await getAllUsers();
      setUsers(data);
      setError(null);
    } catch (err) {
      setError('Failed to load users. Please try again later.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleUserAdded = () => {
    // Reload users and switch back to the dashboard view after adding a user
    loadUsers();
    setActiveView('dashboard');
  };

  // Calculate user statistics
  const activeUsers = users.filter(user => user.active).length;
  const inactiveUsers = users.length - activeUsers;
  const adminUsers = users.filter(user => user.roles?.includes('ADMIN')).length;
  
  if (loading && activeView === 'dashboard') {
    return (
      <div className="w-full h-96 flex justify-center items-center">
        <div className="loading loading-spinner loading-lg text-primary"></div>
      </div>
    );
  }
  
  return (
    <div className="w-full">
      {/* Page Header */}
      <div className="bg-gradient-to-r from-primary/10 to-base-200 p-6 mb-8 rounded-xl shadow-lg">
        <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
          <div className="flex items-center gap-3">
            {createIconElement(FiSettings, { className: "h-8 w-8 text-primary" })}
            <div>
              <h1 className="text-3xl font-bold bg-clip-text text-transparent bg-gradient-to-r from-primary to-secondary">User Management</h1>
              <p className="text-base-content/70 mt-1">Manage system users and permissions</p>
            </div>
          </div>
          <div className="flex gap-2">
            <button 
              onClick={() => setActiveView('dashboard')} 
              className={`btn ${activeView === 'dashboard' ? 'btn-primary' : 'btn-ghost'} btn-sm gap-2`}
            >
              {createIconElement(FiGrid, { className: "h-4 w-4" })} Dashboard
            </button>
            <button 
              onClick={() => setActiveView('list')} 
              className={`btn ${activeView === 'list' ? 'btn-primary' : 'btn-ghost'} btn-sm gap-2`}
            >
              {createIconElement(FiList, { className: "h-4 w-4" })} List View
            </button>
            <button 
              onClick={() => setActiveView('add')} 
              className={`btn ${activeView === 'add' ? 'btn-primary' : 'btn-ghost'} btn-sm gap-2`}
            >
              {createIconElement(FiPlusCircle, { className: "h-4 w-4" })} Add User
            </button>
          </div>
        </div>
      </div>
      
      {activeView === 'dashboard' && (
        <div className="space-y-8">
          {/* Stats Cards */}
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
            <div className="stat bg-base-100 shadow-lg rounded-xl border border-base-300 hover:border-primary transition-all duration-300 transform hover:-translate-y-1">
              <div className="stat-figure text-primary">
                {createIconElement(FiUsers, { className: "h-8 w-8" })}
              </div>
              <div className="stat-title font-medium">Total Users</div>
              <div className="stat-value text-primary">{users.length}</div>
              <div className="stat-desc">System accounts</div>
            </div>
            
            <div className="stat bg-base-100 shadow-lg rounded-xl border border-base-300 hover:border-success transition-all duration-300 transform hover:-translate-y-1">
              <div className="stat-figure text-success">
                {createIconElement(FiUserCheck, { className: "h-8 w-8" })}
              </div>
              <div className="stat-title font-medium">Active Users</div>
              <div className="stat-value text-success">{activeUsers}</div>
              <div className="stat-desc">{((activeUsers / users.length) * 100).toFixed(1)}% of total</div>
            </div>
            
            <div className="stat bg-base-100 shadow-lg rounded-xl border border-base-300 hover:border-error transition-all duration-300 transform hover:-translate-y-1">
              <div className="stat-figure text-error">
                {createIconElement(FiUserX, { className: "h-8 w-8" })}
              </div>
              <div className="stat-title font-medium">Inactive Users</div>
              <div className="stat-value text-error">{inactiveUsers}</div>
              <div className="stat-desc">{((inactiveUsers / users.length) * 100).toFixed(1)}% of total</div>
            </div>
            
            <div className="stat bg-base-100 shadow-lg rounded-xl border border-base-300 hover:border-secondary transition-all duration-300 transform hover:-translate-y-1">
              <div className="stat-figure text-secondary">
                {createIconElement(FiUser, { className: "h-8 w-8" })}
              </div>
              <div className="stat-title font-medium">Admin Users</div>
              <div className="stat-value text-secondary">{adminUsers}</div>
              <div className="stat-desc">{((adminUsers / users.length) * 100).toFixed(1)}% of total</div>
            </div>
          </div>
          
          {/* Recent Users & Quick Actions */}
          <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
            <div className="lg:col-span-2 bg-base-100 rounded-xl shadow-lg border border-base-300 p-6">
              <div className="flex justify-between items-center mb-6">
                <h2 className="text-xl font-bold text-base-content">Recent Users</h2>
                <button 
                  onClick={() => setActiveView('list')}
                  className="btn btn-sm btn-ghost"
                >
                  View All
                </button>
              </div>
              
              <div className="overflow-x-auto">
                <table className="table table-zebra w-full">
                  <thead>
                    <tr>
                      <th>User</th>
                      <th>Email</th>
                      <th>Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    {users.slice(0, 5).map((user) => (
                      <tr key={user.username} className="hover">
                        <td>
                          <div className="flex items-center gap-3">
                            <div className="avatar placeholder">
                              <div className="bg-neutral-focus text-neutral-content rounded-full w-10">
                                <span>{user.firstName?.[0]}{user.lastName?.[0]}</span>
                              </div>
                            </div>
                            <div>
                              <div className="font-bold">{user.username}</div>
                              <div className="text-sm opacity-70">{user.firstName} {user.lastName}</div>
                            </div>
                          </div>
                        </td>
                        <td>{user.email}</td>
                        <td>
                          <div className={`badge ${user.active ? 'badge-success' : 'badge-error'} gap-1`}>
                            {user.active ? 'Active' : 'Inactive'}
                          </div>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </div>
            
            <div className="bg-base-100 rounded-xl shadow-lg border border-base-300 p-6">
              <h2 className="text-xl font-bold text-base-content mb-6">Quick Actions</h2>
              
              <div className="space-y-4">
                <button 
                  onClick={() => setActiveView('add')}
                  className="btn btn-primary w-full gap-2 justify-start"
                >
                  {createIconElement(FiUserPlus, { className: "h-5 w-5" })} Add New User
                </button>
                
                <button 
                  onClick={() => setActiveView('list')}
                  className="btn btn-outline btn-secondary w-full gap-2 justify-start"
                >
                  {createIconElement(FiUsers, { className: "h-5 w-5" })} View All Users
                </button>
                
                <button 
                  onClick={loadUsers}
                  className="btn btn-outline w-full gap-2 justify-start"
                >
                  {createIconElement(FiActivity, { className: "h-5 w-5" })} Refresh Data
                </button>
              </div>
              
              <div className="divider"></div>
              
              <div className="bg-base-200 rounded-lg p-4 mt-4">
                <h3 className="font-bold mb-2">System Status</h3>
                <div className="text-sm">
                  <p>Last updated: {new Date().toLocaleTimeString()}</p>
                  <div className="flex items-center gap-2 mt-2">
                    <span className="badge badge-sm badge-success"></span> System online
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      )}
      
      {/* List and Add User Views */}
      {activeView === 'list' && <UsersList />}
      {activeView === 'add' && <AddUserForm onUserAdded={handleUserAdded} />}
    </div>
  );
};

export default UserManagement; 