import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';
import { Drone, DroneModel } from '../../types';
import { droneService } from '../../services/droneService';
import { droneModelService } from '../../services/droneModelService';

const ListDrones: React.FC = () => {
  const [droneModels, setDroneModels] = useState<DroneModel[]>([]);
  const [selectedModelId, setSelectedModelId] = useState<string>('');
  const [drones, setDrones] = useState<Drone[]>([]);
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    // Fetch drone models when component mounts
    const fetchDroneModels = async () => {
      try {
        setIsLoading(true);
        const models = await droneModelService.getDroneModels();
        setDroneModels(models);
      } catch (err: any) {
        setError('Failed to load drone models: ' + err.message);
      } finally {
        setIsLoading(false);
      }
    };

    fetchDroneModels();
  }, []);

  useEffect(() => {
    // Fetch drones when a model is selected
    if (selectedModelId) {
      fetchDronesByModel(selectedModelId);
    }
  }, [selectedModelId]);

  const fetchDronesByModel = async (modelId: string) => {
    try {
      setIsLoading(true);
      setError(null);
      
      // Find the selected model to get its name
      const selectedModel = droneModels.find(model => model.id === modelId || model.modelId === modelId);
      
      if (!selectedModel) {
        throw new Error('Selected model not found');
      }
      
      // Get the model name, handling both field naming conventions
      const modelName = selectedModel.name || selectedModel.modelName || '';
      
      if (!modelName) {
        throw new Error('Model name is missing');
      }
      
      const fetchedDrones = await droneService.getDronesByModel(modelName);
      setDrones(fetchedDrones);
    } catch (err: any) {
      setError('Failed to load drones: ' + err.message);
      setDrones([]);
    } finally {
      setIsLoading(false);
    }
  };

  const handleModelChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    setSelectedModelId(e.target.value);
  };

  const formatDate = (dateString: string): string => {
    const date = new Date(dateString);
    return date.toLocaleDateString();
  };

  const getStatusBadgeClass = (status: string): string => {
    switch (status) {
      case 'AVAILABLE':
        return 'bg-green-100 text-green-800';
      case 'IN_USE':
        return 'bg-blue-100 text-blue-800';
      case 'MAINTENANCE':
        return 'bg-yellow-100 text-yellow-800';
      case 'RETIRED':
        return 'bg-red-100 text-red-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  };

  return (
    <DashboardLayout>
      <div className="max-w-6xl mx-auto">
        <h1 className="text-3xl font-bold mb-6">List Drones from Inventory</h1>
        
        {/* Error Message */}
        {error && (
          <div className="mb-4 p-4 text-red-700 bg-red-100 rounded-md">
            <p>{error}</p>
          </div>
        )}
        
        <div className="bg-white shadow-md rounded-lg p-6 mb-6">
          <div className="mb-6">
            <label htmlFor="droneModel" className="block text-sm font-medium text-gray-700 mb-1">
              Select Drone Model
            </label>
            <select
              id="droneModel"
              value={selectedModelId}
              onChange={handleModelChange}
              className="w-full md:w-1/2 px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-primary focus:border-primary"
              disabled={isLoading || droneModels.length === 0}
            >
              <option value="">-- Select a drone model --</option>
              {droneModels.map((model) => (
                <option key={model.id} value={model.id}>
                  {model.name}
                </option>
              ))}
            </select>
            {droneModels.length === 0 && !isLoading && (
              <p className="mt-1 text-sm text-red-500">
                No drone models found. Please create a drone model first.
              </p>
            )}
          </div>
          
          {selectedModelId && (
            <div>
              <h2 className="text-xl font-semibold mb-4">
                {isLoading ? 'Loading drones...' : `Drones for model: ${droneModels.find(m => m.id === selectedModelId)?.name || ''}`}
              </h2>
              
              {drones.length > 0 ? (
                <div className="overflow-x-auto">
                  <table className="min-w-full divide-y divide-gray-200">
                    <thead className="bg-gray-50">
                      <tr>
                        <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                          Serial Number
                        </th>
                        <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                          Status
                        </th>
                        <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                          Acquisition Date
                        </th>
                        <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                          Maintenance Records
                        </th>
                      </tr>
                    </thead>
                    <tbody className="bg-white divide-y divide-gray-200">
                      {drones.map((drone) => (
                        <tr key={drone.id}>
                          <td className="px-6 py-4 whitespace-nowrap text-sm font-medium text-gray-900">
                            {drone.serialNumber}
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                            <span className={`px-2 inline-flex text-xs leading-5 font-semibold rounded-full ${getStatusBadgeClass(drone.status)}`}>
                              {drone.status}
                            </span>
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                            {formatDate(drone.acquisitionDate)}
                          </td>
                          <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                            {drone.maintenanceRecords?.length || 0} records
                          </td>
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
              ) : (
                !isLoading && (
                  <div className="text-center py-8 text-gray-500 bg-gray-50 rounded-md">
                    No drones found for this model.
                  </div>
                )
              )}
            </div>
          )}
        </div>
      </div>
    </DashboardLayout>
  );
};

export default ListDrones;
