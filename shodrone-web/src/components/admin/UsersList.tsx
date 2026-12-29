import React, { useEffect, useState } from 'react';
import { getAllUsers, User, deactivateUser, activateUser } from '../../services/userService';
import { FiRefreshCw, FiUser, FiUserCheck, FiUserX, FiUsers, FiMail, FiSettings, FiSearch, FiFilter } from 'react-icons/fi';
import { createIconElement } from '../../utils/iconUtils';

/**
 * Component to display and manage all users in the system
 */
const UsersList = () => {
  const [users, setUsers] = useState<User[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [actionLoading, setActionLoading] = useState<string | null>(null);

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

  const handleDeactivateUser = async (username: string) => {
    try {
      setActionLoading(username);
      await deactivateUser(username);
      // Refresh the users list after deactivation
      await loadUsers();
    } catch (err) {
      setError('Failed to deactivate user. Please try again later.');
      console.error(err);
    } finally {
      setActionLoading(null);
    }
  };

  const handleActivateUser = async (username: string) => {
    try {
      setActionLoading(username);
      await activateUser(username);
      // Refresh the users list after activation
      await loadUsers();
    } catch (err) {
      setError('Failed to activate user. Please try again later.');
      console.error(err);
    } finally {
      setActionLoading(null);
    }
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center p-8">
        <div className="loading loading-spinner loading-lg text-primary"></div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="alert alert-error shadow-lg mx-auto max-w-3xl my-4">
        <div>
          <svg xmlns="http://www.w3.org/2000/svg" className="stroke-current flex-shrink-0 h-6 w-6" fill="none" viewBox="0 0 24 24"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>
          <span>{error}</span>
        </div>
      </div>
    );
  }

  return (
    <div className="p-4">
      <div className="flex justify-between items-center mb-6">
        <div className="stats shadow bg-base-200">
          <div className="stat">
            <div className="stat-figure text-primary">
              {createIconElement(FiUsers, { className: "h-8 w-8" })}
            </div>
            <div className="stat-title">Total Users</div>
            <div className="stat-value text-primary">{users.length}</div>
            <div className="stat-desc">{users.filter(u => u.active).length} active</div>
          </div>
        </div>
        <button 
          onClick={loadUsers}
          className="btn btn-primary gap-2"
        >
          {createIconElement(FiRefreshCw, { className: "h-4 w-4" })} Refresh
        </button>
      </div>
      
      {users.length > 0 ? (
        <div className="overflow-x-auto bg-base-100 rounded-lg shadow">
          <table className="table w-full">
            <thead>
              <tr>
                <th>User</th>
                <th>Email</th>
                <th>Roles</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {users.map((user) => (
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
                  <td>
                    <div className="flex items-center gap-2">
                      {createIconElement(FiMail, { className: "h-4 w-4 text-base-content/50" })}
                      <span>{user.email}</span>
                    </div>
                  </td>
                  <td>
                    <div className="flex flex-wrap gap-1">
                      {user.roles?.map(role => (
                        <span key={role} className="badge badge-sm badge-outline">{role}</span>
                      ))}
                    </div>
                  </td>
                  <td>
                    <div className={`badge ${user.active ? 'badge-success' : 'badge-error'} badge-outline gap-1`}>
                      {user.active ? (
                        <>
                          {createIconElement(FiUserCheck, { className: "h-3 w-3" })}
                          Active
                        </>
                      ) : (
                        <>
                          {createIconElement(FiUserX, { className: "h-3 w-3" })}
                          Inactive
                        </>
                      )}
                    </div>
                  </td>
                  <td>
                    <div className="flex items-center gap-2">
                      {user.active ? (
                        <button 
                          className="btn btn-sm btn-outline btn-error btn-square"
                          onClick={() => handleDeactivateUser(user.username)}
                          disabled={actionLoading === user.username}
                          title="Deactivate User"
                        >
                          {actionLoading === user.username ? (
                            <span className="loading loading-spinner loading-xs"></span>
                          ) : createIconElement(FiUserX, { className: "h-4 w-4" })}
                        </button>
                      ) : (
                        <button 
                          className="btn btn-sm btn-outline btn-success btn-square"
                          onClick={() => handleActivateUser(user.username)}
                          disabled={actionLoading === user.username}
                          title="Activate User"
                        >
                          {actionLoading === user.username ? (
                            <span className="loading loading-spinner loading-xs"></span>
                          ) : createIconElement(FiUserCheck, { className: "h-4 w-4" })}
                        </button>
                      )}
                      
                      <div className="dropdown dropdown-end">
                        <label tabIndex={0} className="btn btn-sm btn-ghost btn-square">
                          {createIconElement(FiSettings, { className: "h-4 w-4" })}
                        </label>
                        <ul tabIndex={0} className="dropdown-content z-[1] menu p-2 shadow bg-base-100 rounded-box w-52">
                          <li><a>Edit User</a></li>
                          <li><a>Reset Password</a></li>
                          <li><a className="text-error">Delete User</a></li>
                        </ul>
                      </div>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
          <div className="bg-base-100 p-4 border-t border-base-300 flex justify-between items-center">
            <div className="text-sm text-base-content/70">
              Showing {users.length} users
            </div>
            
            <div className="join">
              <button className="join-item btn btn-sm">«</button>
              <button className="join-item btn btn-sm btn-active">1</button>
              <button className="join-item btn btn-sm">2</button>
              <button className="join-item btn btn-sm">»</button>
            </div>
          </div>
        </div>
      ) : (
        <div className="alert alert-info shadow-lg">
          <div>
            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" className="stroke-current flex-shrink-0 w-6 h-6"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
            <span>No users found. Try refreshing the data.</span>
          </div>
        </div>
      )}
    </div>
  );
};

export default UsersList;