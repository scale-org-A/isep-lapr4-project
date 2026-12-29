import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { maintenanceTypeService } from '../../services/maintenanceTypeService';
import { MaintenanceType } from '../../types';

const ListMaintenanceTypes: React.FC = () => {
  const navigate = useNavigate();
  const [maintenanceTypes, setMaintenanceTypes] = useState<MaintenanceType[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  useEffect(() => {
    fetchMaintenanceTypes();
  }, []);

  const fetchMaintenanceTypes = async () => {
    setLoading(true);
    setError(null);
    setSuccess(null);
    try {
      const data = await maintenanceTypeService.getAllMaintenanceTypes();
      setMaintenanceTypes(data);
    } catch (err: any) {
      setError(err.message || 'Failed to load maintenance types. Please try again.');
      console.error('Error fetching maintenance types:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleAddNew = () => {
    navigate('/drone-tech/maintenance-types/add');
  };

  const handleEdit = () => {
    navigate('/drone-tech/maintenance-types/edit');
  };

  const handleBack = () => {
    navigate('/drone-tech');
  };

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold text-blue-600 mb-6">List of Maintenance Types</h1>
      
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
        {loading ? (
          <div className="flex justify-center items-center py-8">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          </div>
        ) : maintenanceTypes.length === 0 ? (
          <div className="text-center py-8">
            <p className="text-lg text-gray-600">No maintenance types found.</p>
          </div>
        ) : (
          <>
            <h2 className="text-xl font-semibold text-blue-600 mb-4">═══════════ Maintenance Types ═══════════</h2>
            
            <div className="overflow-x-auto">
              <table className="w-full border-collapse">
                <thead>
                  <tr className="border-b-2 border-gray-300">
                    <th className="py-2 px-4 text-left w-1/4">Name</th>
                    <th className="py-2 px-4 text-left w-1/2">Description</th>
                    <th className="py-2 px-4 text-left w-1/4">Needs to reset the usage time?</th>
                  </tr>
                </thead>
                <tbody>
                  {maintenanceTypes.map((type, index) => (
                    <tr key={type.id} className={index % 2 === 0 ? 'bg-gray-50' : 'bg-white'}>
                      <td className="py-3 px-4 border-b border-gray-200">{type.name}</td>
                      <td className="py-3 px-4 border-b border-gray-200">{type.description}</td>
                      <td className="py-3 px-4 border-b border-gray-200">{type.resetUsage ? 'Yes' : 'No'}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
            
            <div className="border-t-2 border-gray-300 mt-4 pt-4 text-center">
              <p className="text-gray-600">Press Enter to continue</p>
            </div>
          </>
        )}
      </div>
      
      <div className="flex justify-between mt-6">
        <button
          onClick={handleBack}
          className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
        >
          Back
        </button>
        
        <div>
          <button
            onClick={handleAddNew}
            className="bg-green-500 hover:bg-green-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline mr-2"
          >
            Add New Type
          </button>
          <button
            onClick={handleEdit}
            className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
          >
            Edit Type
          </button>
        </div>
      </div>
    </div>
  );
};

export default ListMaintenanceTypes;