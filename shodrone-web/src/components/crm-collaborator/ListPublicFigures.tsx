import React, { useState, useEffect } from 'react';
import { Figure } from '../../types';
import api from '../../services/apiConfig';

const ListPublicFigures: React.FC = () => {
  const [figures, setFigures] = useState<Figure[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const fetchFigures = async () => {
      setLoading(true);
      try {
        // Following the Java UI pattern which calls listPublicFigures from the controller
        const response = await api.get('/figures/public');
        setFigures(response.data);
        setError(null);
      } catch (err) {
        setError('Failed to load public figures. Please try again.');
        console.error('Error fetching public figures:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchFigures();
  }, []);

  // No filtering in the Java UI version - we display all public figures

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-6">List Public Figures</h1>
      
      {error && (
        <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
          {error}
        </div>
      )}
      
      <div className="bg-white rounded-lg shadow overflow-hidden p-6">
        {loading ? (
          <div className="p-8 text-center">
            <div className="inline-block animate-spin rounded-full h-8 w-8 border-t-2 border-b-2 border-blue-600 mb-2"></div>
            <p className="text-gray-500">Loading figures...</p>
          </div>
        ) : figures.length > 0 ? (
          <div className="space-y-6">
            <h2 className="text-xl font-semibold text-purple-800 border-b border-purple-200 pb-2">Public and Active Figures</h2>
            
            {figures.map(figure => (
              <div key={figure.id} className="border-b border-gray-200 pb-4 mb-4">
                <h3 className="text-lg font-medium text-green-700">Figure {figure.figureCode}</h3>
                <div className="grid grid-cols-1 md:grid-cols-2 gap-2 mt-2">
                  <div>
                    <p><span className="font-medium">Version:</span> {figure.version}</p>
                    <p><span className="font-medium">Description:</span> {figure.description}</p>
                  </div>
                  <div>
                    <p><span className="font-medium">Category:</span> {figure.category}</p>
                    <p><span className="font-medium">Keywords:</span> {figure.keywords}</p>
                    <p><span className="font-medium">Created at:</span> {figure.creationDate} by {figure.creator}</p>
                  </div>
                </div>
              </div>
            ))}
          </div>
        ) : (
          <div className="p-8 text-center">
            <p className="text-yellow-600 font-medium">⚠️ No public figures found!</p>
          </div>
        )}
      </div>
    </div>
  );
};

export default ListPublicFigures;