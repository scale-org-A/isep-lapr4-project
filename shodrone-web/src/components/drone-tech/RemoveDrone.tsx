import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { Drone } from '../../types';
import { droneService } from '../../services/droneService';

const RemoveDrone: React.FC = () => {
  const navigate = useNavigate();
  const [drones, setDrones] = useState<Drone[]>([]);
  const [selectedDroneId, setSelectedDroneId] = useState<string>('');
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [confirmRemove, setConfirmRemove] = useState(false);

  useEffect(() => {
    // Fetch active drones when component mounts
    fetchActiveDrones();
  }, []);

  const fetchActiveDrones = async () => {
    try {
      setIsLoading(true);
      setError(null);
      const activeDrones = await droneService.getActiveDrones();
      setDrones(activeDrones);
    } catch (err: any) {
      setError('Failed to load drones: ' + err.message);
    } finally {
      setIsLoading(false);
    }
  };

  const handleDroneChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    setSelectedDroneId(e.target.value);
    setConfirmRemove(false);
  };

  const handleRemoveClick = () => {
    if (!selectedDroneId) {
      setError('Please select a drone to remove');
      return;
    }
    
    setConfirmRemove(true);
  };

  const handleCancelRemove = () => {
    setConfirmRemove(false);
  };

  const handleConfirmRemove = async () => {
    if (!selectedDroneId) {
      setError('Please select a drone to remove');
      return;
    }
    
    try {
      setIsLoading(true);
      setError(null);
      
      // Find the selected drone to get its serial number
      const selectedDrone = drones.find(drone => drone.id === selectedDroneId);
      
      if (!selectedDrone) {
        throw new Error('Selected drone not found');
      }
      
      await droneService.removeDrone(selectedDrone.serialNumber);
      
      setSuccess(`Drone ${selectedDrone.serialNumber} has been removed from inventory`);
      setConfirmRemove(false);
      setSelectedDroneId('');
      
      // Refresh the list of active drones
      await fetchActiveDrones();
      
      // Navigate back to dashboard after success
      setTimeout(() => {
        navigate('/dashboard');
      }, 2000);
    } catch (err: any) {
      setError('Failed to remove drone: ' + err.message);
    } finally {
      setIsLoading(false);
    }
  };

  const formatDate = (dateString: string): string => {
    const date = new Date(dateString);
    return date.toLocaleDateString();
  };

  return (
    <DashboardLayout>
      <div className="max-w-4xl mx-auto">
        <h1 className="text-3xl font-bold mb-6">Remove Drone from Inventory</h1>
        
        {/* Error Message */}
        {error && (
          <div className="mb-4 p-4 text-red-700 bg-red-100 rounded-md">
            <p>{error}</p>
          </div>
        )}
        
        {/* Success Message */}
        {success && (
          <div className="mb-4 p-4 text-green-700 bg-green-100 rounded-md">
            <p>{success}</p>
          </div>
        )}
        
        <div className="bg-white shadow-md rounded-lg p-6 mb-6">
          {drones.length > 0 ? (
            <>
              <div className="mb-6">
                <label htmlFor="drone" className="block text-sm font-medium text-gray-700 mb-1">
                  Select Drone to Remove
                </label>
                <select
                  id="drone"
                  value={selectedDroneId}
                  onChange={handleDroneChange}
                  className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary"
                  disabled={isLoading || confirmRemove}
                >
                  <option value="">-- Select a drone --</option>
                  {drones.map((drone) => (
                    <option key={drone.id} value={drone.id}>
                      {drone.serialNumber} - {drone.model.name} ({formatDate(drone.acquisitionDate)})
                    </option>
                  ))}
                </select>
              </div>
              
              {selectedDroneId && !confirmRemove && (
                <div className="mb-6">
                  <h3 className="text-lg font-medium text-gray-900 mb-3">Selected Drone Details</h3>
                  
                  {(() => {
                    const drone = drones.find(d => d.id === selectedDroneId);
                    if (!drone) return null;
                    
                    return (
                      <div className="bg-gray-50 p-4 rounded-md">
                        <dl className="grid grid-cols-1 md:grid-cols-2 gap-x-4 gap-y-2">
                          <div>
                            <dt className="text-sm font-medium text-gray-500">Serial Number</dt>
                            <dd className="mt-1 text-sm text-gray-900">{drone.serialNumber}</dd>
                          </div>
                          <div>
                            <dt className="text-sm font-medium text-gray-500">Model</dt>
                            <dd className="mt-1 text-sm text-gray-900">{drone.model.name}</dd>
                          </div>
                          <div>
                            <dt className="text-sm font-medium text-gray-500">Status</dt>
                            <dd className="mt-1 text-sm text-gray-900">{drone.status}</dd>
                          </div>
                          <div>
                            <dt className="text-sm font-medium text-gray-500">Acquisition Date</dt>
                            <dd className="mt-1 text-sm text-gray-900">{formatDate(drone.acquisitionDate)}</dd>
                          </div>
                        </dl>
                      </div>
                    );
                  })()}
                </div>
              )}
              
              {!confirmRemove ? (
                <div className="flex justify-end">
                  <button
                    type="button"
                    onClick={handleRemoveClick}
                    disabled={!selectedDroneId || isLoading}
                    className="bg-red-600 text-white py-2 px-6 rounded-md hover:bg-red-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-red-500 disabled:opacity-50"
                  >
                    {isLoading ? 'Processing...' : 'Remove Drone'}
                  </button>
                </div>
              ) : (
                <div className="bg-red-50 border border-red-200 p-4 rounded-md mb-4">
                  <h3 className="text-lg font-medium text-red-800 mb-2">Confirm Removal</h3>
                  <p className="text-red-700 mb-4">
                    Are you sure you want to remove this drone from inventory? This action cannot be undone.
                  </p>
                  <div className="flex justify-end space-x-4">
                    <button
                      type="button"
                      onClick={handleCancelRemove}
                      disabled={isLoading}
                      className="bg-white text-gray-700 py-2 px-6 border border-gray-300 rounded-md hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-gray-500 disabled:opacity-50"
                    >
                      Cancel
                    </button>
                    <button
                      type="button"
                      onClick={handleConfirmRemove}
                      disabled={isLoading}
                      className="bg-red-600 text-white py-2 px-6 rounded-md hover:bg-red-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-red-500 disabled:opacity-50"
                    >
                      {isLoading ? 'Removing...' : 'Confirm Remove'}
                    </button>
                  </div>
                </div>
              )}
            </>
          ) : (
            <div className="text-center py-8 text-gray-500 bg-gray-50 rounded-md">
              {isLoading ? 'Loading drones...' : 'No active drones found in inventory.'}
            </div>
          )}
        </div>
      </div>
    </DashboardLayout>
  );
};

export default RemoveDrone;
