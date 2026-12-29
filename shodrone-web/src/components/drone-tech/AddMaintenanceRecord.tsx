import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { droneService } from '../../services/droneService';
import { maintenanceTypeService } from '../../services/maintenanceTypeService';
import { maintenanceRecordService } from '../../services/maintenanceRecordService';
import { Drone, MaintenanceType } from '../../types';

const AddMaintenanceRecord: React.FC = () => {
  const navigate = useNavigate();

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  const [drones, setDrones] = useState<Drone[]>([]);
  const [maintenanceTypes, setMaintenanceTypes] = useState<MaintenanceType[]>([]);

  // Form fields
  const [selectedDroneSerial, setSelectedDroneSerial] = useState('');
  const [selectedMaintenanceTypeName, setSelectedMaintenanceTypeName] = useState('');
  const [maintenanceDate, setMaintenanceDate] = useState(new Date().toISOString().split('T')[0]);
  const [description, setDescription] = useState('');

  // Initial data fetch
  useEffect(() => {
    const fetchData = async () => {
      setLoading(true);
      try {
        const [dronesData, mtData] = await Promise.all([
          droneService.getAllDrones(),
          maintenanceTypeService.getAllMaintenanceTypes(),
        ]);
        setDrones(dronesData);
        setMaintenanceTypes(mtData);
      } catch (err: any) {
        setError(err.message || 'Failed to load data');
      } finally {
        setLoading(false);
      }
    };

    fetchData();
  }, []);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!selectedDroneSerial || !selectedMaintenanceTypeName) {
      setError('Please select a drone and a maintenance type.');
      return;
    }

    setLoading(true);
    setError(null);
    setSuccess(null);

    try {
      await maintenanceRecordService.addMaintenanceRecord({
        droneSerialNumber: selectedDroneSerial,
        maintenanceTypeName: selectedMaintenanceTypeName,
        date: maintenanceDate,
        description,
      });
      setSuccess('Maintenance record added successfully!');
      setTimeout(() => navigate('/drone-tech/maintenance-records'), 1500);
    } catch (err: any) {
      setError(err.message || 'Failed to add maintenance record');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold mb-6">Add Drone Maintenance Record</h1>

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
        {loading ? (
          <div className="flex justify-center items-center py-8">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600"></div>
          </div>
        ) : (
          <form onSubmit={handleSubmit}>
            {/* Drone select */}
            <div className="mb-4">
              <label htmlFor="droneSelect" className="block text-gray-700 text-sm font-bold mb-2">
                Select Drone
              </label>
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
                {drones.map((d) => (
                  <option key={d.serialNumber} value={d.serialNumber}>
                    {d.serialNumber} | {d.model?.name || d.model?.modelName} | {d.status}
                  </option>
                ))}
              </select>
            </div>

            {/* Maintenance type select */}
            <div className="mb-4">
              <label htmlFor="mtSelect" className="block text-gray-700 text-sm font-bold mb-2">
                Select Maintenance Type
              </label>
              <select
                id="mtSelect"
                value={selectedMaintenanceTypeName}
                onChange={(e) => setSelectedMaintenanceTypeName(e.target.value)}
                className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                required
              >
                <option value="" disabled>
                  -- Choose a maintenance type --
                </option>
                {maintenanceTypes.map((mt) => (
                  <option key={mt.id} value={mt.name}>
                    {mt.name} | {mt.description} | Reset Usage: {mt.resetUsage ? 'Yes' : 'No'}
                  </option>
                ))}
              </select>
            </div>

            {/* Date */}
            <div className="mb-4">
              <label htmlFor="date" className="block text-gray-700 text-sm font-bold mb-2">
                Maintenance date (yyyy-MM-dd)
              </label>
              <input
                type="date"
                id="date"
                value={maintenanceDate}
                onChange={(e) => setMaintenanceDate(e.target.value)}
                className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                required
              />
            </div>

            {/* Description */}
            <div className="mb-6">
              <label htmlFor="description" className="block text-gray-700 text-sm font-bold mb-2">
                Description (max 100 letters)
              </label>
              <textarea
                id="description"
                value={description}
                onChange={(e) => setDescription(e.target.value)}
                className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                rows={4}
                maxLength={100}
                required
              />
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
                onClick={() => navigate('/drone-tech/maintenance-records')}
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

export default AddMaintenanceRecord;
