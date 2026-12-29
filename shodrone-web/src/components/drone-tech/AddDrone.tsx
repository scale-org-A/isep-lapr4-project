import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { DroneModel } from '../../types';
import { droneService } from '../../services/droneService';


const AddDrone: React.FC = () => {
  const navigate = useNavigate();
  const [serialNumber, setSerialNumber] = useState('');
  const [acquisitionDate, setAcquisitionDate] = useState('');
  const [droneModels, setDroneModels] = useState<DroneModel[]>([]);
  const [selectedModelId, setSelectedModelId] = useState<string>('');

  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  useEffect(() => {
    // Fetch drone models when component mounts
    const fetchDroneModels = async () => {
      try {
        setIsLoading(true);
        
        try {
          // Try alternative service as backup
          const models = await droneService.getAllDroneModels();
          if (models && models.length > 0) {
            setDroneModels(models);
            // Handle both field naming conventions
            const firstModelId = models[0].id || models[0].modelId;
            if (firstModelId) {
              setSelectedModelId(String(firstModelId));
            }
            setError(null);
            return;
          }
        } catch (secondError) {
          console.error('Second attempt to load drone models failed:', secondError);
          setError('Failed to load drone models. Please create a drone model first.');
        }
      } catch (err: any) {
        setError('Failed to load drone models: ' + err.message);
      } finally {
        setIsLoading(false);
      }
    };

    fetchDroneModels();
  }, []);


  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    
    // Validate form
    if (!serialNumber) {
      setError('Serial number is required');
      return;
    }

    
    if (!acquisitionDate) {
      setError('Acquisition date is required');
      return;
    }
    
    if (!selectedModelId) {
      setError('Drone model is required');
      return;
    }

    
    try {
      setIsLoading(true);
      setError(null);
      
      console.log('Selected model ID:', selectedModelId);
      console.log('Available models:', droneModels);
      
      // Find the selected drone model object - check both id and modelId properties
      const model = droneModels.find(m => {
        // Convert both to strings for comparison to handle numeric IDs
        const modelId = String(m.id || m.modelId || '');
        return modelId === String(selectedModelId);
      });
      
      console.log('Found model:', model);
      
      if (!model) {
        throw new Error('Selected drone model not found');
      }
      
      // Create the drone with initial maintenance record
      // Make sure we have a valid model name
      const modelName = model.name || '';
      if (!modelName) {
        throw new Error('Model name is missing');
      }
      
      await droneService.addDrone({
        serialNumber,
        acquisitionDate,
        model: modelName // Send just the model name as that's what the backend expects
      });
      
      setSuccess('Drone added to inventory successfully!');
      
      // Navigate back to dashboard after success
      setTimeout(() => {
        navigate('/dashboard');
      }, 2000);
    } catch (err: any) {
      setError('Failed to add drone: ' + err.message);
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <DashboardLayout>
      <div className="max-w-4xl mx-auto">
        <h1 className="text-3xl font-bold mb-6">Add Drone to Inventory</h1>
        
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
          <form onSubmit={handleSubmit}>
            {/* Drone Serial Number */}
            <div className="mb-6">
              <label htmlFor="serialNumber" className="block text-sm font-medium text-gray-700 mb-1">
                Serial Number (format: AAXXX — e.g., AB123)
              </label>
              <input
                type="text"
                id="serialNumber"
                value={serialNumber}
                onChange={(e) => setSerialNumber(e.target.value.toUpperCase())}
                className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary"
                placeholder="Enter drone serial number"
                maxLength={5}
              />
              <p className="mt-1 text-sm text-gray-500">
                Serial number must be 2 uppercase letters followed by 3 digits
              </p>
            </div>
            
            {/* Acquisition Date */}
            <div className="mb-6">
              <label htmlFor="acquisitionDate" className="block text-sm font-medium text-gray-700 mb-1">
                Acquisition Date
              </label>
              <input
                type="date"
                id="acquisitionDate"
                value={acquisitionDate}
                onChange={(e) => setAcquisitionDate(e.target.value)}
                className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary"
                max={new Date().toISOString().split('T')[0]} // Prevent future dates
              />
            </div>
            
            {/* Drone Model Selection */}
            <div className="mb-6">
              <label htmlFor="droneModel" className="block text-sm font-medium text-gray-700 mb-1">
                Drone Model
              </label>
              <select
                id="droneModel"
                value={selectedModelId}
                onChange={(e) => setSelectedModelId(e.target.value)}
                className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary"
                disabled={isLoading || droneModels.length === 0}
              >
                {droneModels.length === 0 ? (
                  <option value="">No drone models available</option>
                ) : (
                  droneModels.map((model) => {
                    // Handle both field naming conventions
                    const id = model.id || model.modelId || '';
                    const name = model.name || model.modelName || 'Unknown Model';
                    
                    // Get programming language info if available
                    let langInfo = '';
                    if (model.programmingLanguage) {
                      const lang = model.programmingLanguage;
                      const langName = lang.languageName || lang.name || '';
                      const langVersion = lang.languageVersion || lang.version || '';
                      if (langName) {
                        langInfo = ` (${langName}${langVersion ? ' ' + langVersion : ''})`;
                      }
                    }
                    
                    return (
                      <option key={id} value={id}>
                        {name}{langInfo}
                      </option>
                    );
                  })
                )}
              </select>
              {droneModels.length === 0 && !isLoading && (
                <p className="mt-1 text-sm text-red-500">
                  No drone models found. Please create a drone model first.
                </p>
              )}
            </div>
            
            {/* Submit Button */}
            <div className="flex justify-end">
              <button
                type="submit"
                disabled={isLoading}
                className="bg-primary text-white py-2 px-6 rounded-md hover:bg-primary-dark focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-primary disabled:opacity-50"
              >
                {isLoading ? 'Adding...' : 'Add Drone to Inventory'}
              </button>
            </div>
          </form>
          </div>
      </div>
    </DashboardLayout>
  );
};

export default AddDrone;
