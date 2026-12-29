import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';
import { listActiveFigures, listFiguresByCode, decommissionFigure } from '../../services/figureService';
import { Figure } from '../../types';

const DecommissionFigure: React.FC = () => {
  const [loading, setLoading] = useState<boolean>(false);
  const [loadingFigures, setLoadingFigures] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [activeFigures, setActiveFigures] = useState<Figure[]>([]);
  const [selectedCode, setSelectedCode] = useState<string>('');
  const [figuresByCode, setFiguresByCode] = useState<Figure[]>([]);
  const [selectedVersion, setSelectedVersion] = useState<number | null>(null);
  const [step, setStep] = useState<'selectCode' | 'selectVersion' | 'confirm'>('selectCode');

  // Fetch active figures on component mount
  useEffect(() => {
    const fetchActiveFigures = async () => {
      setLoadingFigures(true);
      setError(null);
      try {
        const figures = await listActiveFigures();
        setActiveFigures(figures);
        
        // If no figures returned and no error, show a message
        if (figures.length === 0) {
          setError('No active figures found in the system.');
        }
      } catch (err) {
        console.error('Error fetching active figures:', err);
        setError('Failed to load active figures. Please try again.');
      } finally {
        setLoadingFigures(false);
      }
    };

    fetchActiveFigures();
  }, []);

  // Fetch figures by code when a code is selected
  useEffect(() => {
    if (selectedCode) {
      const fetchFiguresByCode = async () => {
        setLoading(true);
        setError(null);
        try {
          const figures = await listFiguresByCode(selectedCode);
          setFiguresByCode(figures);
          setStep('selectVersion');
        } catch (err) {
          console.error('Error fetching figures by code:', err);
          setError(`Failed to load figures with code ${selectedCode}. Please try again.`);
        } finally {
          setLoading(false);
        }
      };

      fetchFiguresByCode();
    }
  }, [selectedCode]);

  const handleCodeSelect = (code: string) => {
    setSelectedCode(code);
  };

  const handleVersionSelect = (version: number) => {
    setSelectedVersion(version);
    setStep('confirm');
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedCode || selectedVersion === null) {
      setError('Please select a figure code and version.');
      return;
    }

    setLoading(true);
    setError(null);
    setSuccess(null);
    
    try {
      const result = await decommissionFigure(selectedCode, selectedVersion);
      if (result) {
        setSuccess(`Figure with code ${selectedCode} and version ${selectedVersion} successfully decommissioned!`);
        // Reset form
        setSelectedCode('');
        setSelectedVersion(null);
        setStep('selectCode');
        // Refresh active figures list
        const updatedFigures = await listActiveFigures();
        setActiveFigures(updatedFigures);
      } else {
        setError('Failed to decommission figure. Please try again.');
      }
    } catch (err) {
      setError('An error occurred while decommissioning the figure. Please try again.');
      console.error('Error:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleCancel = () => {
    setSelectedCode('');
    setSelectedVersion(null);
    setStep('selectCode');
    setError(null);
    setSuccess(null);
  };

  return (
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">Decommission Figure</h1>
        <div className="bg-white p-6 rounded-lg shadow-md">
          {error && (
            <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
              {error}
            </div>
          )}
          
          {success && (
            <div className="mb-4 p-3 bg-green-100 border border-green-400 text-green-700 rounded">
              {success}
            </div>
          )}
          
          {loadingFigures ? (
            <div className="flex justify-center items-center h-40">
              <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
            </div>
          ) : activeFigures.length === 0 ? (
            <div className="p-4 bg-yellow-100 border border-yellow-400 text-yellow-700 rounded">
              <p>No active figures found to be decommissioned.</p>
            </div>
          ) : (
            <form className="space-y-6" onSubmit={handleSubmit}>
              {step === 'selectCode' && (
                <div>
                  <h2 className="text-lg font-semibold mb-4">Select Figure Code</h2>
                  <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
                    {activeFigures.map((figure) => (
                      <div 
                        key={`${figure.figureCode}-${figure.version}`}
                        className="border p-4 rounded-md hover:bg-gray-50 cursor-pointer"
                        onClick={() => handleCodeSelect(figure.figureCode)}
                      >
                        <h3 className="font-medium text-purple-700">Figure {figure.figureCode}</h3>
                        <p className="text-sm">Description: {figure.description}</p>
                        <p className="text-sm">Version: {figure.version}</p>
                        <p className="text-sm">Category: {figure.category}</p>
                        <p className="text-sm">Created: {new Date(figure.creationDate).toLocaleDateString()}</p>
                        <p className="text-sm mt-2">
                          Type: 
                          {figure.customerName ? (
                            <span className="text-red-600 font-medium"> Exclusive Figure </span>
                          ) : (
                            <span className="text-green-600 font-medium"> Public Figure</span>
                          )}
                        </p>
                        {figure.customerName && (
                          <p className="text-sm">Customer: {figure.customerName}</p>
                        )}
                      </div>
                    ))}
                  </div>
                </div>
              )}
              
              {step === 'selectVersion' && (
                <div>
                  <h2 className="text-lg font-semibold mb-4">Select Version for Figure Code: {selectedCode}</h2>
                  <div className="space-y-4">
                    {figuresByCode.map((figure) => (
                      <div 
                        key={`${figure.figureCode}-${figure.version}`}
                        className="border p-4 rounded-md hover:bg-gray-50 cursor-pointer"
                        onClick={() => handleVersionSelect(figure.version)}
                      >
                        <h3 className="font-medium">Version: {figure.version}</h3>
                        <p className="text-sm">Created: {new Date(figure.creationDate).toLocaleDateString()}</p>
                      </div>
                    ))}
                  </div>
                  <div className="mt-4">
                    <button
                      type="button"
                      onClick={handleCancel}
                      className="px-4 py-2 bg-gray-300 text-gray-700 rounded-md hover:bg-gray-400 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
                    >
                      Back
                    </button>
                  </div>
                </div>
              )}
              
              {step === 'confirm' && (
                <div>
                  <h2 className="text-lg font-semibold mb-4">Confirm Decommission</h2>
                  <div className="p-4 bg-yellow-50 border border-yellow-200 rounded-md mb-4">
                    <p>Are you sure you want to decommission this figure?</p>
                    <p className="font-medium mt-2">Figure Code: {selectedCode}</p>
                    <p className="font-medium">Version: {selectedVersion}</p>
                  </div>
                  
                  <div className="flex space-x-4">
                    <button
                      type="submit"
                      disabled={loading}
                      className={`px-4 py-2 bg-red-600 text-white rounded-md hover:bg-red-700 focus:outline-none focus:ring-2 focus:ring-red-500 focus:ring-offset-2 ${loading ? 'opacity-70 cursor-not-allowed' : ''}`}
                    >
                      {loading ? 'Processing...' : 'Confirm Decommission'}
                    </button>
                    <button
                      type="button"
                      onClick={handleCancel}
                      className="px-4 py-2 bg-gray-300 text-gray-700 rounded-md hover:bg-gray-400 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
                    >
                      Cancel
                    </button>
                  </div>
                </div>
              )}
            </form>
          )}
        </div>
      </div>
  );
};

export default DecommissionFigure;