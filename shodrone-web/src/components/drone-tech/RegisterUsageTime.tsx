import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { droneService } from '../../services/droneService';
import { droneUsageService } from '../../services/droneUsageService';
import { Drone } from '../../types';

const RegisterUsageTime: React.FC = () => {
  const navigate = useNavigate();
  
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  
  const [drones, setDrones] = useState<Drone[]>([]);
  const [selectedDroneSerial, setSelectedDroneSerial] = useState('');
  const [usageTime, setUsageTime] = useState('');
  
  // Fetch drones on component mount
  useEffect(() => {
    const fetchDrones = async () => {
      setLoading(true);
      try {
        const data = await droneService.getAllDrones();
        setDrones(data);
        if (data.length === 0) {
          setError('No drones available in the database.');
        }
      } catch (err: any) {
        setError(err.message || 'Failed to fetch drones');
        console.error('Error fetching drones:', err);
      } finally {
        setLoading(false);
      }
    };
    
    fetchDrones();
  }, []);
  
  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    
    if (!selectedDroneSerial) {
      setError('Please select a drone.');
      return;
    }
    
    if (!usageTime) {
      setError('Please enter usage time.');
      return;
    }
    
    // Validate time format (HH:mm)
    const timeRegex = /^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$/;
    if (!timeRegex.test(usageTime)) {
      setError('Usage time must be in format HH:mm (e.g., 02:30).');
      return;
    }
    
    setLoading(true);
    setError(null);
    setSuccess(null);
    
    try {
      await droneUsageService.registerUsageTime({
        droneSerialNumber: selectedDroneSerial,
        usageTime: usageTime
      });
      
      setSuccess('Usage time recorded successfully!');
      // Reset form
      setSelectedDroneSerial('');
      setUsageTime('');
      
      // Return to dashboard after a delay
      setTimeout(() => {
        navigate('/dashboard');
      }, 2000);
    } catch (err: any) {
      setError(err.message || 'Failed to register usage time');
      console.error('Error registering usage time:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold mb-6">Register Drone Usage Time</h1>
      
      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
          <p>[ERROR] {error}</p>
        </div>
      )}
      
      {success && (
        <div className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4">
          <p className="font-bold">{'>'} {success}</p>
        </div>
      )}
      
      <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
        {loading && !drones.length ? (
          <div className="flex justify-center items-center py-8">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          </div>
        ) : (
          <form onSubmit={handleSubmit}>
            {/* Drone list */}
            <div className="mb-6">
              <label htmlFor="droneSelect" className="block text-gray-700 text-sm font-bold mb-2">
                Select Drone
              </label>
              
              {drones.length === 0 ? (
                <p className="text-yellow-600">No drones available in the database.</p>
              ) : (
                <select
                  id="droneSelect"
                  value={selectedDroneSerial}
                  onChange={(e) => setSelectedDroneSerial(e.target.value)}
                  className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                  required
                >
                  <option value="" disabled>
                    -- Choose a drone --
                  </option>
                  {drones.map((drone) => (
                    <option key={drone.serialNumber} value={drone.serialNumber}>
                      Serial: {drone.serialNumber} | Model: {drone.model?.name || drone.model?.modelName} | 
                      Status: {drone.status} | Used: {drone.usageTime || '0:00'}
                    </option>
                  ))}
                </select>
              )}
            </div>
            
            {/* Usage time input */}
            <div className="mb-6">
              <label htmlFor="usageTime" className="block text-gray-700 text-sm font-bold mb-2">
                Usage time (HH:mm)
              </label>
              <input
                type="text"
                id="usageTime"
                value={usageTime}
                onChange={(e) => setUsageTime(e.target.value)}
                placeholder="e.g., 02:30"
                pattern="^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$"
                className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                required
              />
              <p className="text-sm text-gray-500 mt-1">Format: hours:minutes (e.g., 02:30)</p>
            </div>
            
            {/* Buttons */}
            <div className="flex items-center justify-between">
              <button
                type="submit"
                disabled={loading}
                className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                {loading ? 'Processing…' : 'Submit'}
              </button>
              <button
                type="button"
                onClick={() => navigate('/dashboard')}
                className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                Cancel
              </button>
            </div>
          </form>
        )}
      </div>
    </div>
  );
};

export default RegisterUsageTime;