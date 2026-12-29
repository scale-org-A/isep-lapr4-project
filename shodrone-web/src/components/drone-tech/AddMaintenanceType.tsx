import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { maintenanceTypeService } from '../../services/maintenanceTypeService';
import { MaintenanceType } from '../../types';

interface MaintenanceTypeForm {
  name: string;
  description: string;
  resetUsage: string;
}

const AddMaintenanceType: React.FC = () => {
  const navigate = useNavigate();
  const [loading, setLoading] = useState<boolean>(false);
  const [success, setSuccess] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);
  const [createdType, setCreatedType] = useState<MaintenanceType | null>(null);
  
  const [formData, setFormData] = useState<MaintenanceTypeForm>({
    name: '',
    description: '',
    resetUsage: 'yes'
  });

  const handleInputChange = (e: React.ChangeEvent<HTMLInputElement | HTMLTextAreaElement>) => {
    const { name, value } = e.target;
    setFormData(prev => ({ ...prev, [name]: value }));
  };

  const handleSelectChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    setFormData(prev => ({ ...prev, [e.target.name]: e.target.value }));
  };

  const validateForm = (): boolean => {
    if (!formData.name.trim()) {
      setError('Maintenance type name is required');
      return false;
    }

    if (!formData.description.trim()) {
      setError('Description is required');
      return false;
    }

    return true;
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    
    if (!validateForm()) {
      return;
    }
    
    setLoading(true);
    setError(null);
    setSuccess(false);
    
    try {
      // Create maintenance type with the API service
      const newType = await maintenanceTypeService.createMaintenanceType({
        name: formData.name,
        description: formData.description,
        resetUsage: formData.resetUsage === 'yes',
      });
      
      setSuccess(true);
      setCreatedType(newType);
      
      // Reset form after successful submission
      setFormData({
        name: '',
        description: '',
        resetUsage: 'yes'
      });
    } catch (err: any) {
      setError(err.message || 'Failed to create maintenance type');
    } finally {
      setLoading(false);
    }
  };

  return (
      <div className="container mx-auto px-4 py-8">
        <h1 className="text-2xl font-bold mb-6">Add Maintenance Type</h1>
        
        {success && createdType && (
          <div className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4">
            <p className="font-bold">✅ SUCCESS: Maintenance type added!</p>
            <p>Maintenance type details:</p>
            <ul className="list-disc pl-5 mt-2">
              <li>Name: {createdType.name}</li>
              <li>Description: {createdType.description}</li>
              <li>Reset Usage: {createdType.resetUsage ? 'Yes' : 'No'}</li>
            </ul>
          </div>
        )}
        
        {error && (
          <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
            <p>❌ ERROR: {error}</p>
          </div>
        )}
        
        <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
          <h2 className="text-xl font-semibold mb-4">Enter Maintenance Type Details</h2>
          <hr className="mb-6" />
          
          <form onSubmit={handleSubmit}>
            <div className="mb-4">
              <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="name">
                Maintenance Name *
              </label>
              <input
                className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                id="name"
                name="name"
                type="text"
                placeholder="Enter maintenance type name"
                value={formData.name}
                onChange={handleInputChange}
                disabled={loading}
              />
            </div>
            
            <div className="mb-4">
              <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="description">
                Maintenance Description *
              </label>
              <textarea
                className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                id="description"
                name="description"
                placeholder="Enter detailed description"
                value={formData.description}
                onChange={handleInputChange}
                rows={4}
                disabled={loading}
              />
            </div>

            <div className="mb-4">
              <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="needsToResetUsageTime">
                Needs to reset the usage time?
              </label>
              <select
                className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                id="resetUsage"
                name="resetUsage"
                value={formData.resetUsage}
                onChange={handleSelectChange}
                disabled={loading}
                required
              >
                <option value="yes">yes</option>
                <option value="no">no</option>
              </select>
            </div>
            
            <div className="flex items-center justify-between">
              <button
                className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                type="submit"
                disabled={loading}
              >
                {loading ? 'Creating...' : 'Create Maintenance Type'}
              </button>
              
              <button
                className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                type="button"
                onClick={() => navigate('/drone-tech/maintenance-types')}
                disabled={loading}
              >
                Back to List
              </button>
            </div>
          </form>
        </div>
      </div>
  );
};

export default AddMaintenanceType;