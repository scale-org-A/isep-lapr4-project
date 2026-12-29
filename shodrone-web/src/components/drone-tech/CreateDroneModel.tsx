import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { DroneWindBehavior, ProgrammingLanguage } from '../../types';
import { droneModelService } from '../../services/droneModelService';

const CreateDroneModel: React.FC = () => {
  const navigate = useNavigate();
  const [name, setName] = useState('');
  const [quantity, setQuantity] = useState(1);
  const [programmingLanguages, setProgrammingLanguages] = useState<ProgrammingLanguage[]>([]);
  const [selectedLanguage, setSelectedLanguage] = useState<string>('');
  const [windBehaviors, setWindBehaviors] = useState<DroneWindBehavior[]>([]);
  const [currentWindBehavior, setCurrentWindBehavior] = useState<DroneWindBehavior>({
    minSpeed: 0,
    maxSpeed: 0,
    drift: 0,
    safeToFly: true
  });
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  useEffect(() => {
    // Fetch programming languages when component mounts
    const fetchProgrammingLanguages = async () => {
      try {
        setIsLoading(true);
        const languages = await droneModelService.getProgrammingLanguages();
        setProgrammingLanguages(languages);
        if (languages.length > 0) {
          // Use languageID (from Java) or id (from frontend) with fallback to string
          const firstLangId = languages[0].languageID || languages[0].id;
          if (firstLangId) {
            setSelectedLanguage(String(firstLangId));
          }
        }
      } catch (err: any) {
        setError('Failed to load programming languages: ' + err.message);
      } finally {
        setIsLoading(false);
      }
    };

    fetchProgrammingLanguages();
  }, []);

  const handleAddWindBehavior = () => {
    // Validate wind behavior parameters
    if (currentWindBehavior.minSpeed < 0 || currentWindBehavior.maxSpeed < 0 || currentWindBehavior.drift < 0) {
      setError('Wind behavior parameters cannot be negative');
      return;
    }

    if (currentWindBehavior.minSpeed > currentWindBehavior.maxSpeed) {
      setError('Minimum speed cannot be greater than maximum speed');
      return;
    }

    // Add the current wind behavior to the list
    setWindBehaviors([...windBehaviors, currentWindBehavior]);

    // Reset the current wind behavior form
    setCurrentWindBehavior({
      minSpeed: 0,
      maxSpeed: 0,
      drift: 0,
      safeToFly: true
    });

    setError(null);
  };

  const handleRemoveWindBehavior = (index: number) => {
    const updatedBehaviors = [...windBehaviors];
    updatedBehaviors.splice(index, 1);
    setWindBehaviors(updatedBehaviors);
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    // Validate form
    if (!name || !selectedLanguage || windBehaviors.length === 0) {
      setError('Please fill in all required fields and add at least one wind behavior');
      return;
    }

    try {
      setIsLoading(true);
      setError(null);

      const requestData = {
        name,
        programmingLanguageId: selectedLanguage,
        windBehaviors,
        quantity,
      };

      const created = await droneModelService.createDroneModel(requestData);
      handleSuccess(created);
    } catch (err: any) {
      console.error('Error creating drone model:', err);
      const message = err.response?.data?.message || JSON.stringify(err.response?.data) || err.message;
      setError('Failed to create drone model: ' + message);
    } finally {
      setIsLoading(false);
    }
  };

  const handleSuccess = (newDroneModel: any) => {
    // Reset form on success
    setName('');
    setSelectedLanguage('');
    setQuantity(1);
    setWindBehaviors([]);
    setCurrentWindBehavior({
      minSpeed: 0,
      maxSpeed: 0,
      drift: 0,
      safeToFly: true
    });
    setSuccess('Drone model created successfully!');

    // Hide success message after 3 seconds
    setTimeout(() => setSuccess(null), 3000);
  };

  return (
    <DashboardLayout>
      <div className="max-w-4xl mx-auto">
        <div className="mb-6">
          <h1 className="text-2xl font-bold text-gray-800">Create Drone Model</h1>
        </div>

        {/* Error Message */}
        {error && (
            <div className="mb-6 p-4 text-red-700 bg-red-50 rounded border border-red-200 flex items-start">
              <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-3 mt-0.5 flex-shrink-0" viewBox="0 0 20 20" fill="currentColor">
                <path fillRule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7 4a1 1 0 11-2 0 1 1 0 012 0zm-1-9a1 1 0 00-1 1v4a1 1 0 102 0V6a1 1 0 00-1-1z" clipRule="evenodd" />
              </svg>
              <p>{error}</p>
            </div>
        )}

        {/* Success Message */}
        {success && (
            <div className="mb-6 p-4 text-green-700 bg-green-50 rounded border border-green-200 flex items-start">
              <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-3 mt-0.5 flex-shrink-0" viewBox="0 0 20 20" fill="currentColor">
                <path fillRule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clipRule="evenodd" />
              </svg>
              <p>{success}</p>
            </div>
        )}

        <div className="bg-white rounded-lg p-6 mb-6 border border-gray-200 shadow-sm">
          <form onSubmit={handleSubmit}>
            {/* Drone Model Name */}
            <div className="mb-6">
              <label htmlFor="name" className="block text-sm font-medium text-gray-700 mb-2">
                Drone Model Name
              </label>
              <div className="relative">
                <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                  <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 text-gray-400" viewBox="0 0 20 20" fill="currentColor">
                    <path d="M13.586 3.586a2 2 0 112.828 2.828l-.793.793-2.828-2.828.793-.793zM11.379 5.793L3 14.172V17h2.828l8.38-8.379-2.83-2.828z" />
                  </svg>
                </div>
                  <input
                      type="text"
                      id="name"
                      name="name"
                      value={name}
                      onChange={(e) => setName(e.target.value)}
                      className="w-full p-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-blue-500 focus:border-blue-500"
                      required
                      placeholder="Enter drone model name"
                  />
                </div>
              </div>

              {/* Quantity Field */}
              <div className="mb-6">
                <label htmlFor="quantity" className="block text-sm font-medium text-gray-700 mb-2">
                  Quantity
                </label>
                <div className="relative">
                  <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                    <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 text-gray-400" viewBox="0 0 20 20" fill="currentColor">
                      <path d="M7 3a1 1 0 000 2h6a1 1 0 100-2H7zM4 7a1 1 0 011-1h10a1 1 0 110 2H5a1 1 0 01-1-1zM2 11a2 2 0 012-2h12a2 2 0 012 2v4a2 2 0 01-2 2H4a2 2 0 01-2-2v-4z" />
                    </svg>
                  </div>
                  <input
                    type="number"
                    id="quantity"
                    name="quantity"
                    value={quantity}
                    onChange={(e) => setQuantity(parseInt(e.target.value) || 1)}
                    className="w-full pl-10 p-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-blue-500 focus:border-blue-500"
                    min="1"
                    required
                  />
                </div>
              </div>

              {/* Programming Language Selection */}
              <div className="mb-6">
                <label htmlFor="language" className="block text-sm font-semibold text-gray-700 mb-2">
                  Programming Language
                </label>
                <div className="relative">
                  <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                    <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 text-gray-400" viewBox="0 0 20 20" fill="currentColor">
                      <path fillRule="evenodd" d="M12.316 3.051a1 1 0 01.633 1.265l-4 12a1 1 0 11-1.898-.632l4-12a1 1 0 011.265-.633zM5.707 6.293a1 1 0 010 1.414L3.414 10l2.293 2.293a1 1 0 11-1.414 1.414l-3-3a1 1 0 010-1.414l3-3a1 1 0 011.414 0zm8.586 0a1 1 0 011.414 0l3 3a1 1 0 010 1.414l-3 3a1 1 0 11-1.414-1.414L16.586 10l-2.293-2.293a1 1 0 010-1.414z" clipRule="evenodd" />
                    </svg>
                  </div>
                  <select
                      id="language"
                      value={selectedLanguage}
                      onChange={(e) => setSelectedLanguage(e.target.value)}
                      className="w-full pl-10 px-4 py-3 border border-gray-300 rounded-lg shadow-sm focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-blue-500 transition-all appearance-none bg-none"
                      disabled={isLoading || programmingLanguages.length === 0}
                  >
                    {programmingLanguages.length === 0 ? (
                        <option value="">No languages available</option>
                    ) : (
                        programmingLanguages.map((lang) => {
                          // Map fields from Java DTO (languageID, languageName, languageVersion)
                          const id = (lang as any).languageID || (lang as any).languageId || (lang as any).id;
                          const name = lang.languageName || lang.name || 'Unknown';
                          const version = lang.languageVersion || lang.version || '';
                          const displayText = version ? `${name} (${version})` : name;

                          return (
                              <option key={id} value={id}>
                                {displayText}
                              </option>
                          );
                        })
                    )}
                  </select>
                </div>
              </div>

              {/* Wind Behaviors Section */}
              <div className="mb-6">
                <h3 className="text-lg font-semibold text-blue-700 mb-4 border-b border-blue-100 pb-2">Wind Behaviors</h3>

                {/* Current Wind Behavior Form */}
                <div className="bg-blue-50 p-6 rounded mb-6 border border-blue-100">
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-4">
                    <div>
                      <label htmlFor="minSpeed" className="block text-sm font-semibold text-blue-700 mb-2">
                        Minimum Speed (km/h)
                      </label>
                      <div className="relative">
                        <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                          <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 text-gray-400" viewBox="0 0 20 20" fill="currentColor">
                            <path fillRule="evenodd" d="M11.3 1.046A1 1 0 0112 2v5h4a1 1 0 01.82 1.573l-7 10A1 1 0 018 18v-5H4a1 1 0 01-.82-1.573l7-10a1 1 0 011.12-.38z" clipRule="evenodd" />
                          </svg>
                        </div>
                        <input
                            type="number"
                            id="minSpeed"
                            value={currentWindBehavior.minSpeed}
                            onChange={(e) => setCurrentWindBehavior({
                              ...currentWindBehavior,
                              minSpeed: Number(e.target.value)
                            })}
                            min="0"
                            className="w-full p-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-blue-500 focus:border-blue-500"
                        />
                      </div>
                    </div>
                    <div>
                      <label htmlFor="maxSpeed" className="block text-sm font-semibold text-blue-700 mb-2">
                        Maximum Speed (km/h)
                      </label>
                      <div className="relative">
                        <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                          <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 text-gray-400" viewBox="0 0 20 20" fill="currentColor">
                            <path fillRule="evenodd" d="M11.3 1.046A1 1 0 0112 2v5h4a1 1 0 01.82 1.573l-7 10A1 1 0 018 18v-5H4a1 1 0 01-.82-1.573l7-10a1 1 0 011.12-.38z" clipRule="evenodd" />
                          </svg>
                        </div>
                        <input
                            type="number"
                            id="maxSpeed"
                            value={currentWindBehavior.maxSpeed}
                            onChange={(e) => setCurrentWindBehavior({
                              ...currentWindBehavior,
                              maxSpeed: Number(e.target.value)
                            })}
                            min="0"
                            className="w-full p-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-blue-500 focus:border-blue-500"
                        />
                      </div>
                    </div>
                  </div>

                  <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-4">
                    <div>
                      <label htmlFor="drift" className="block text-sm font-semibold text-blue-700 mb-2">
                        Drift (degrees)
                      </label>
                      <div className="relative">
                        <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                          <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 text-gray-400" viewBox="0 0 20 20" fill="currentColor">
                            <path fillRule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm1-13a1 1 0 10-2 0v4a1 1 0 00.293.707l2.828 2.829a1 1 0 101.415-1.415L11 9.586V5z" clipRule="evenodd" />
                          </svg>
                        </div>
                        <input
                            type="number"
                            id="drift"
                            value={currentWindBehavior.drift}
                            onChange={(e) => setCurrentWindBehavior({
                              ...currentWindBehavior,
                              drift: Number(e.target.value)
                            })}
                            min="0"
                            className="w-full p-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-blue-500 focus:border-blue-500"
                        />
                      </div>
                    </div>
                    <div className="flex items-center pt-6">
                      <label htmlFor="safeToFly" className="flex items-center cursor-pointer">
                        <div className="relative">
                          <input
                              type="checkbox"
                              id="safeToFly"
                              checked={currentWindBehavior.safeToFly}
                              onChange={(e) => setCurrentWindBehavior({
                                ...currentWindBehavior,
                                safeToFly: e.target.checked
                              })}
                              className="sr-only"
                          />
                          <div className={`block ${currentWindBehavior.safeToFly ? 'bg-blue-500' : 'bg-gray-300'} w-12 h-6 rounded-full transition-colors duration-300`}></div>
                          <div className={`dot absolute left-1 top-1 bg-white w-4 h-4 rounded-full transition-transform duration-300 ${currentWindBehavior.safeToFly ? 'transform translate-x-6' : ''}`}></div>
                        </div>
                        <div className="ml-3 text-sm font-medium text-blue-700">
                          Safe to Fly
                        </div>
                      </label>
                    </div>
                  </div>

                  <button
                      type="button"
                      onClick={handleAddWindBehavior}
                      className="w-full bg-blue-500 hover:bg-blue-600 text-white font-medium py-2 px-6 rounded focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-opacity-50 transition-colors"
                  >
                    <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-2" viewBox="0 0 20 20" fill="currentColor">
                      <path fillRule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm1-11a1 1 0 10-2 0v2H7a1 1 0 100 2h2v2a1 1 0 102 0v-2h2a1 1 0 100-2h-2V7z" clipRule="evenodd" />
                    </svg>
                    Add Wind Behavior
                  </button>
                </div>

                {/* Wind Behaviors List */}
                {windBehaviors.length > 0 && (
                    <div className="mt-8">
                      <h4 className="text-md font-semibold text-gray-900 mb-4 flex items-center">
                        <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-2 text-blue-500" viewBox="0 0 20 20" fill="currentColor">
                          <path d="M5 3a2 2 0 00-2 2v2a2 2 0 002 2h2a2 2 0 002-2V5a2 2 0 00-2-2H5zM5 11a2 2 0 00-2 2v2a2 2 0 002 2h2a2 2 0 002-2v-2a2 2 0 00-2-2H5zM11 5a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2V5zM11 13a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2v-2z" />
                        </svg>
                        Added Wind Behaviors
                      </h4>
                      <div className="bg-white border border-blue-100 rounded overflow-hidden">
                        <table className="min-w-full divide-y divide-gray-200">
                          <thead className="bg-gray-50">
                          <tr>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Min Speed</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Max Speed</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Drift</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Safe to Fly</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Action</th>
                          </tr>
                          </thead>
                          <tbody className="bg-white divide-y divide-gray-200">
                          {windBehaviors.map((behavior, index) => (
                              <tr key={index}>
                                <td className="px-6 py-4 whitespace-nowrap">
                                  <div className="text-sm text-gray-900">{behavior.minSpeed} km/h</div>
                                </td>
                                <td className="px-6 py-4 whitespace-nowrap">
                                  <div className="text-sm text-gray-900">{behavior.maxSpeed} km/h</div>
                                </td>
                                <td className="px-6 py-4 whitespace-nowrap">
                                  <div className="text-sm text-gray-900">{behavior.drift}°</div>
                                </td>
                                <td className="px-6 py-4 whitespace-nowrap">
                              <span className={`px-2 inline-flex text-xs leading-5 font-semibold rounded-full ${behavior.safeToFly ? 'bg-green-100 text-green-800' : 'bg-red-100 text-red-800'}`}>
                                {behavior.safeToFly ? 'Yes' : 'No'}
                              </span>
                                </td>
                                <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                                  <button
                                      type="button"
                                      onClick={() => handleRemoveWindBehavior(index)}
                                      className="text-red-600 hover:text-red-900 focus:outline-none flex items-center"
                                  >
                                    <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-1" viewBox="0 0 20 20" fill="currentColor">
                                      <path fillRule="evenodd" d="M9 2a1 1 0 00-.894.553L7.382 4H4a1 1 0 000 2v10a2 2 0 002 2h8a2 2 0 002-2V6a1 1 0 100-2h-3.382l-.724-1.447A1 1 0 0011 2H9zM7 8a1 1 0 012 0v6a1 1 0 11-2 0V8zm5-1a1 1 0 00-1 1v6a1 1 0 102 0V8a1 1 0 00-1-1z" clipRule="evenodd" />
                                    </svg>
                                    Remove
                                  </button>
                                </td>
                              </tr>
                          ))}
                          </tbody>
                        </table>
                      </div>
                    </div>
                )}
              </div>

              <button
                  type="submit"
                  disabled={isLoading}
                  className="bg-blue-600 hover:bg-blue-700 text-white font-medium py-2 px-6 rounded focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-opacity-50 transition-colors"
              >
                {isLoading ? (
                    <>
                      <svg className="animate-spin -ml-1 mr-3 h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                        <circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"></circle>
                        <path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                      </svg>
                      Creating...
                    </>
                ) : (
                    <>
                      <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-2" viewBox="0 0 20 20" fill="currentColor">
                        <path fillRule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-8.707l-3-3a1 1 0 00-1.414 0l-3 3a1 1 0 001.414 1.414L9 9.414V13a1 1 0 102 0V9.414l1.293 1.293a1 1 0 001.414-1.414z" clipRule="evenodd" />
                      </svg>
                      Create Drone Model
                    </>
                )}
              </button>
            </form>
          </div>
        </div>
      </DashboardLayout>
  );
};

export default CreateDroneModel;