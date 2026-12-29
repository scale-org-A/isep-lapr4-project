import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { maintenanceTypeService } from '../../services/maintenanceTypeService';
import { MaintenanceType } from '../../types';

const EditMaintenanceType: React.FC = () => {
  const navigate = useNavigate();
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [maintenanceTypes, setMaintenanceTypes] = useState<MaintenanceType[]>([]);
  const [selectedType, setSelectedType] = useState<MaintenanceType | null>(null);
  const [editField, setEditField] = useState<string | null>(null);
  const [newDescription, setNewDescription] = useState<string>('');
  const [newResetUsage, setNewResetUsage] = useState<string>('yes');

  // Fetch maintenance types on component mount
  useEffect(() => {
    fetchMaintenanceTypes();
  }, []);

  const fetchMaintenanceTypes = async () => {
    setLoading(true);
    setError(null);
    try {
      const types = await maintenanceTypeService.getAllMaintenanceTypes();
      setMaintenanceTypes(types);
    } catch (err: any) {
      setError(err.message || 'Failed to fetch maintenance types');
    } finally {
      setLoading(false);
    }
  };

  const handleTypeSelect = (type: MaintenanceType) => {
    setSelectedType(type);
    setEditField(null);
    setSuccess(null);
    setError(null);
    setNewDescription(type.description);
    setNewResetUsage(type.resetUsage ? 'yes' : 'no');
  };

  const handleFieldSelect = (field: string) => {
    setEditField(field);
    setSuccess(null);
    setError(null);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedType || !editField) return;

    setLoading(true);
    setError(null);
    setSuccess(null);
    
    try {
      if (editField === 'description') {
        await maintenanceTypeService.updateMaintenanceType(selectedType.id, {
          description: newDescription
        });
        setSuccess('Maintenance type description updated successfully!');
      } else if (editField === 'resetUsage') {
        await maintenanceTypeService.updateMaintenanceType(selectedType.id, {
          resetUsage: newResetUsage === 'yes'
        });
        setSuccess('Maintenance type usage reset setting updated successfully!');
      }
      
      // Refresh the maintenance types list
      await fetchMaintenanceTypes();
      
      // Reset the edit field
      setEditField(null);
    } catch (err: any) {
      setError(err.message || 'Failed to update maintenance type');
    } finally {
      setLoading(false);
    }
  };

  return (
      <div className="container mx-auto px-4 py-8">
        <h1 className="text-2xl font-bold mb-6">Edit Maintenance Type</h1>
        
        {error && (
          <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
            <p>❌ ERROR: {error}</p>
          </div>
        )}
        
        {success && (
          <div className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4">
            <p className="font-bold">✅ SUCCESS: {success}</p>
          </div>
        )}
        
        <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
          {!maintenanceTypes.length ? (
            <p className="text-yellow-600 font-bold">⚠️ No maintenance types available for editing.</p>
          ) : !selectedType ? (
            <>
              <h2 className="text-xl font-semibold mb-4">Select a maintenance type to edit:</h2>
              <div className="space-y-2">
                {maintenanceTypes.map((type) => (
                  <div 
                    key={type.id}
                    className="p-3 border rounded cursor-pointer hover:bg-gray-100"
                    onClick={() => handleTypeSelect(type)}
                  >
                    <p className="font-bold">{type.name}</p>
                    <p className="text-sm text-gray-600">{type.description}</p>
                    <p className="text-xs text-gray-500">Reset Usage: {type.resetUsage ? 'Yes' : 'No'}</p>
                  </div>
                ))}
              </div>
            </>
          ) : !editField ? (
            <>
              <h2 className="text-xl font-semibold mb-4">Selected: {selectedType.name}</h2>
              <p className="mb-4">Which field do you wish to edit?</p>
              
              <div className="space-y-3 mb-6">
                <button 
                  onClick={() => handleFieldSelect('description')}
                  className="w-full text-left p-3 border rounded hover:bg-gray-100"
                >
                  1) Edit Description
                </button>
                <button 
                  onClick={() => handleFieldSelect('resetUsage')}
                  className="w-full text-left p-3 border rounded hover:bg-gray-100"
                >
                  2) Edit Usage
                </button>
              </div>
              
              <button
                onClick={() => setSelectedType(null)}
                className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                Back to List
              </button>
            </>
          ) : (
            <form onSubmit={handleSubmit}>
              <h2 className="text-xl font-semibold mb-4">
                Editing {editField === 'description' ? 'Description' : 'Usage'} for {selectedType.name}
              </h2>
              
              {editField === 'description' ? (
                <div className="mb-4">
                  <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="description">
                    New Description
                  </label>
                  <textarea
                    className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                    id="description"
                    value={newDescription}
                    onChange={(e) => setNewDescription(e.target.value)}
                    rows={4}
                    disabled={loading}
                    required
                  />
                </div>
              ) : (
                <div className="mb-4">
                  <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="resetUsage">
                    Does this maintenance type require the drone to reset its usage time?
                  </label>
                  <select
                    className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                    id="resetUsage"
                    value={newResetUsage}
                    onChange={(e) => setNewResetUsage(e.target.value)}
                    disabled={loading}
                  >
                    <option value="yes">Yes</option>
                    <option value="no">No</option>
                  </select>
                </div>
              )}
              
              <div className="flex items-center justify-between mt-6">
                <button
                  type="submit"
                  disabled={loading}
                  className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                >
                  {loading ? 'Saving...' : 'Save Changes'}
                </button>
                
                <button
                  type="button"
                  onClick={() => setEditField(null)}
                  className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                  disabled={loading}
                >
                  Back
                </button>
              </div>
            </form>
          )}
        </div>
        
        <button
          onClick={() => navigate('/drone-tech/maintenance-types')}
          className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
          disabled={loading}
        >
          Back to Maintenance Types
        </button>
      </div>
  );
};

export default EditMaintenanceType;