import React, { useEffect, useState } from 'react';
import { createUser, getRoles, User } from '../../services/userService';
import { FiSave, FiUser, FiUsers, FiMail, FiLock, FiUserPlus } from 'react-icons/fi';
import { createIconElement } from '../../utils/iconUtils';

interface AddUserFormProps {
  onUserAdded?: () => void;
}

/**
 * Component with a form to create new system users
 */
const AddUserForm: React.FC<AddUserFormProps> = ({ onUserAdded }) => {
  const [availableRoles, setAvailableRoles] = useState<string[]>([]);
  const [formData, setFormData] = useState<Partial<User>>({
    username: '',
    password: '',
    firstName: '',
    lastName: '',
    email: '',
    roles: []
  });
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<boolean>(false);

  useEffect(() => {
    loadRoles();
  }, []);

  const loadRoles = async () => {
    try {
      const roles = await getRoles();
      setAvailableRoles(roles);
    } catch (err) {
      setError('Failed to load available roles. Please try again later.');
      console.error(err);
    }
  };

  const handleInputChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  const handleRoleChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    const selectedOptions = Array.from(e.target.selectedOptions, option => option.value);
    setFormData(prev => ({ ...prev, roles: selectedOptions }));
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    setSuccess(false);

    try {
      await createUser(formData as User);
      setSuccess(true);
      setFormData({
        username: '',
        password: '',
        firstName: '',
        lastName: '',
        email: '',
        roles: []
      });
      if (onUserAdded) {
        onUserAdded();
      }
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to create user. Please try again.');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="p-4">
      {success && (
        <div className="alert alert-success shadow-lg mb-6">
          <div>
            <svg xmlns="http://www.w3.org/2000/svg" className="stroke-current flex-shrink-0 h-6 w-6" fill="none" viewBox="0 0 24 24"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>
            <span>User created successfully!</span>
          </div>
        </div>
      )}
      
      {error && (
        <div className="alert alert-error shadow-lg mb-6">
          <div>
            <svg xmlns="http://www.w3.org/2000/svg" className="stroke-current flex-shrink-0 h-6 w-6" fill="none" viewBox="0 0 24 24"><path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>
            <span>{error}</span>
          </div>
        </div>
      )}
      
      <div className="card bg-base-100 shadow-xl">
        <div className="card-body">
          <h2 className="card-title text-primary flex items-center gap-2 mb-6">
            {createIconElement(FiUserPlus, { className: "h-6 w-6" })}
            Add New User
          </h2>
          
          <form onSubmit={handleSubmit} className="space-y-6">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              {/* Left column */}
              <div className="space-y-4">
                <div className="form-control w-full">
                  <label className="label">
                    <span className="label-text font-medium flex items-center gap-2">
                      {createIconElement(FiUser, { className: "text-primary" })} Username
                    </span>
                  </label>
                  <input
                    className="input input-bordered w-full focus:input-primary"
                    id="username"
                    name="username"
                    type="text"
                    placeholder="Enter username"
                    value={formData.username}
                    onChange={handleInputChange}
                    required
                  />
                </div>
                
                <div className="form-control w-full">
                  <label className="label">
                    <span className="label-text font-medium flex items-center gap-2">
                      {createIconElement(FiLock, { className: "text-primary" })} Password
                    </span>
                  </label>
                  <input
                    className="input input-bordered w-full focus:input-primary"
                    id="password"
                    name="password"
                    type="password"
                    placeholder="Enter password"
                    value={formData.password}
                    onChange={handleInputChange}
                    required
                  />
                </div>
                
                <div className="form-control w-full">
                  <label className="label">
                    <span className="label-text font-medium flex items-center gap-2">
                      {createIconElement(FiMail, { className: "text-primary" })} Email
                    </span>
                  </label>
                  <input
                    className="input input-bordered w-full focus:input-primary"
                    id="email"
                    name="email"
                    type="email"
                    placeholder="Enter email address"
                    value={formData.email}
                    onChange={handleInputChange}
                    required
                  />
                </div>
              </div>
              
              {/* Right column */}
              <div className="space-y-4">
                <div className="form-control w-full">
                  <label className="label">
                    <span className="label-text font-medium">First Name</span>
                  </label>
                  <input
                    className="input input-bordered w-full focus:input-primary"
                    id="firstName"
                    name="firstName"
                    type="text"
                    placeholder="Enter first name"
                    value={formData.firstName}
                    onChange={handleInputChange}
                    required
                  />
                </div>
                
                <div className="form-control w-full">
                  <label className="label">
                    <span className="label-text font-medium">Last Name</span>
                  </label>
                  <input
                    className="input input-bordered w-full focus:input-primary"
                    id="lastName"
                    name="lastName"
                    type="text"
                    placeholder="Enter last name"
                    value={formData.lastName}
                    onChange={handleInputChange}
                    required
                  />
                </div>
                
                <div className="form-control w-full">
                  <label className="label">
                    <span className="label-text font-medium flex items-center gap-2">
                      {createIconElement(FiUsers, { className: "text-primary" })} Roles
                    </span>
                  </label>
                  <select
                    className="select select-bordered w-full focus:select-primary"
                    id="roles"
                    name="roles"
                    multiple
                    value={formData.roles as string[]}
                    onChange={handleRoleChange}
                    required
                    size={5}
                  >
                    {availableRoles.map(role => (
                      <option key={role} value={role}>{role}</option>
                    ))}
                  </select>
                  <label className="label">
                    <span className="label-text-alt">Hold Ctrl/Cmd to select multiple roles</span>
                  </label>
                </div>
              </div>
            </div>
            
            <div className="divider"></div>
            
            <div className="flex justify-end">
              <button
                className={`btn btn-primary gap-2 ${loading ? 'loading' : ''}`}
                type="submit"
                disabled={loading}
              >
                {!loading && createIconElement(FiSave, { className: "h-5 w-5" })}
                {loading ? 'Creating User...' : 'Create User'}
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default AddUserForm; 