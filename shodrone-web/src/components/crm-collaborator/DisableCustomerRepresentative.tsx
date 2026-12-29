import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { customerRepresentativeService } from '../../services/customerRepresentativeService';
import { CustomerRepresentative } from '../../types';

const DisableCustomerRepresentative: React.FC = () => {
  const [representatives, setRepresentatives] = useState<CustomerRepresentative[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [selectedRepId, setSelectedRepId] = useState<string | null>(null);
  const [confirmDisable, setConfirmDisable] = useState<boolean>(false);
  const navigate = useNavigate();

  // Fetch active representatives on component mount
  useEffect(() => {
    const fetchRepresentatives = async () => {
      try {
        const data = await customerRepresentativeService.getAllActiveRepresentatives();
        setRepresentatives(data);
      } catch (err) {
        setError('Failed to load customer representatives. Please try again.');
        console.error('Error fetching representatives:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchRepresentatives();
  }, []);

  // Handle representative selection
  const handleSelectRepresentative = (id: string) => {
    setSelectedRepId(id);
    setConfirmDisable(true);
    setError(null);
  };

  // Handle cancel
  const handleCancel = () => {
    setSelectedRepId(null);
    setConfirmDisable(false);
  };

  // Handle confirm disable
  const handleConfirmDisable = async () => {
    if (!selectedRepId) return;
    
    setLoading(true);
    try {
      await customerRepresentativeService.disableRepresentative(selectedRepId);
      setSuccess(`Representative has been successfully disabled.`);
      
      // Remove the disabled representative from the list
      setRepresentatives(representatives.filter(rep => rep.id !== selectedRepId));
      setSelectedRepId(null);
      setConfirmDisable(false);
    } catch (err: any) {
      setError(err.message || 'Failed to disable representative. Please try again.');
      console.error('Error disabling representative:', err);
    } finally {
      setLoading(false);
    }
  };

  // Handle back to dashboard
  const handleBackToDashboard = () => {
    navigate('/crm-collaborator/dashboard');
  };

  return (
      <div className="container mx-auto p-6 max-w-4xl">
        <h1 className="text-3xl font-bold mb-6">Disable Customer Representative</h1>
        
        {error && (
          <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
            <p>{error}</p>
          </div>
        )}
        
        {success && (
          <div className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4" role="alert">
            <p>{success}</p>
          </div>
        )}

        {loading ? (
          <div className="flex justify-center items-center h-64">
            <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
          </div>
        ) : confirmDisable ? (
          <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
            <p className="mb-4">Are you sure you want to disable this representative?</p>
            <div className="flex space-x-4">
              <button
                onClick={handleConfirmDisable}
                disabled={loading}
                className="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                {loading ? 'Processing...' : 'Confirm Disable'}
              </button>
              <button
                onClick={handleCancel}
                className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                Cancel
              </button>
            </div>
          </div>
        ) : representatives.length === 0 ? (
          <div className="bg-yellow-100 border border-yellow-400 text-yellow-700 px-4 py-3 rounded mb-4" role="alert">
            <p>No active customer representatives available.</p>
            <div className="mt-4">
              <button
                onClick={handleBackToDashboard}
                className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                Back to Dashboard
              </button>
            </div>
          </div>
        ) : (
          <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
            <h2 className="text-xl font-semibold mb-4">Select a representative to disable:</h2>
            <div className="overflow-x-auto">
              <table className="min-w-full bg-white">
                <thead>
                  <tr>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      #
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Name
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Status
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Action
                    </th>
                  </tr>
                </thead>
                <tbody>
                  {representatives.map((rep, index) => (
                    <tr key={rep.id}>
                      <td className="py-2 px-4 border-b border-gray-200">{index + 1}</td>
                      <td className="py-2 px-4 border-b border-gray-200">{rep.name}</td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        <span className="px-2 inline-flex text-xs leading-5 font-semibold rounded-full bg-green-100 text-green-800">
                          Active
                        </span>
                      </td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        <button
                          onClick={() => handleSelectRepresentative(rep.id)}
                          className="text-red-600 hover:text-red-900 font-medium"
                        >
                          Disable
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
            <div className="mt-6">
              <button
                onClick={handleBackToDashboard}
                className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                Cancel
              </button>
            </div>
          </div>
        )}
      </div>
  );
};

export default DisableCustomerRepresentative;