import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { preventiveMaintenanceService, PreventiveMaintenanceDTO } from '../../services/preventiveMaintenanceService';

const PreventiveMaintenance: React.FC = () => {
  const navigate = useNavigate();
  
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [referenceDate, setReferenceDate] = useState<string>('');
  const [maintenanceList, setMaintenanceList] = useState<PreventiveMaintenanceDTO[]>([]);
  const [searched, setSearched] = useState(false);
  
  // Set default date to today
  useEffect(() => {
    const today = new Date();
    const formattedDate = today.toISOString().split('T')[0]; // Format as YYYY-MM-DD
    setReferenceDate(formattedDate);
  }, []);
  
  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    
    if (!referenceDate) {
      setError('Please enter a reference date.');
      return;
    }
    
    setLoading(true);
    setError(null);
    setMaintenanceList([]);
    
    try {
      const data = await preventiveMaintenanceService.listPreventiveMaintenance(referenceDate);
      setMaintenanceList(data);
      setSearched(true);
    } catch (err: any) {
      setError(err.message || 'Failed to fetch preventive maintenance list');
      console.error('Error fetching preventive maintenance list:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold mb-6">List Drones Needing Preventive Maintenance</h1>
      
      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
          <p>[ERROR] {error}</p>
        </div>
      )}
      
      <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
        <form onSubmit={handleSubmit} className="mb-6">
          <div className="mb-4">
            <label htmlFor="referenceDate" className="block text-gray-700 text-sm font-bold mb-2">
              Reference date (yyyy-MM-dd)
            </label>
            <input
              type="date"
              id="referenceDate"
              value={referenceDate}
              onChange={(e) => setReferenceDate(e.target.value)}
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              required
            />
          </div>
          
          <div className="flex items-center">
            <button
              type="submit"
              disabled={loading}
              className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
            >
              {loading ? 'Loading...' : 'Search'}
            </button>
          </div>
        </form>
        
        {loading && (
          <div className="flex justify-center items-center py-8">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          </div>
        )}
        
        {!loading && searched && (
          <div>
            {maintenanceList.length === 0 ? (
              <p className="text-center text-gray-600 py-4">No drones require preventive maintenance.</p>
            ) : (
              <div className="overflow-x-auto">
                <table className="min-w-full bg-white">
                  <thead>
                    <tr className="bg-gray-100 text-gray-600 uppercase text-sm leading-normal">
                      <th className="py-3 px-6 text-left">Serial</th>
                      <th className="py-3 px-6 text-left">Model</th>
                      <th className="py-3 px-6 text-left">Usage</th>
                      <th className="py-3 px-6 text-left">Threshold</th>
                    </tr>
                  </thead>
                  <tbody className="text-gray-600 text-sm">
                    {maintenanceList.map((item, index) => (
                      <tr key={index} className="border-b border-gray-200 hover:bg-gray-50">
                        <td className="py-3 px-6 text-left">{item.serialNumber}</td>
                        <td className="py-3 px-6 text-left">{item.modelName}</td>
                        <td className="py-3 px-6 text-left">{item.usageTime}</td>
                        <td className="py-3 px-6 text-left">{item.thresholdHours}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </div>
        )}
        
        <div className="mt-6">
          <button
            type="button"
            onClick={() => navigate('/dashboard')}
            className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
          >
            Back to Dashboard
          </button>
        </div>
      </div>
    </div>
  );
};

export default PreventiveMaintenance;