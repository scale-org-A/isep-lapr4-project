import React, { useEffect, useState } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';
import api from '../../services/apiConfig';

interface Proposal {
  id: string;
  description: string;
  status: string;
  creationDate: string;
  [key: string]: any; // Allow any other properties
}

const TestShowProposals: React.FC = () => {
  const [proposals, setProposals] = useState<Proposal[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  // Always include a test proposal to verify the UI works
  const testProposal: Proposal = {
    id: 'test-123',
    description: 'Test Proposal for John Doe',
    status: 'PENDING',
    creationDate: new Date().toISOString(),
    creatorId: 'john.doe'
  };

  useEffect(() => {
    const fetchData = async () => {
      try {
        // Log the current user from local storage
        const userJson = localStorage.getItem('user');
        console.log('Current user from localStorage:', userJson);
        
        // Direct API calls to different endpoints
        console.log('Trying API calls...');
        
        try {
          const response = await api.get('/api/proposals');
          console.log('/api/proposals response:', response.data);
          if (response.data && Array.isArray(response.data) && response.data.length > 0) {
            setProposals(response.data);
            return;
          }
        } catch (e1) {
          console.error('/api/proposals failed:', e1);
        }
        
        try {
          const response = await api.get('/proposals');
          console.log('/proposals response:', response.data);
          if (response.data && Array.isArray(response.data) && response.data.length > 0) {
            setProposals(response.data);
            return;
          }
        } catch (e2) {
          console.error('/proposals failed:', e2);
        }
        
        try {
          const response = await api.get('/api/proposals/user');
          console.log('/api/proposals/user response:', response.data);
          if (response.data && Array.isArray(response.data) && response.data.length > 0) {
            setProposals(response.data);
            return;
          }
        } catch (e3) {
          console.error('/api/proposals/user failed:', e3);
        }
        
        // If all API calls fail, use test data
        console.log('All API calls failed or returned no data, using test data');
        setProposals([testProposal]);
      } catch (err) {
        console.error('Error fetching proposals:', err);
        setError('Failed to load proposals');
        setProposals([testProposal]); // Still show test data on error
      } finally {
        setLoading(false);
      }
    };

    fetchData();
  }, []);

  if (loading) {
    return (
      <DashboardLayout>
        <div className="container mx-auto p-6">
          <h1 className="text-3xl font-bold mb-6">Show Proposals (Test)</h1>
          <div className="flex justify-center items-center h-64">
            <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
          </div>
        </div>
      </DashboardLayout>
    );
  }

  return (
    <DashboardLayout>
      <div className="container mx-auto p-6">
        <h1 className="text-3xl font-bold mb-6">Show Proposals (Test)</h1>
        
        {error && (
          <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4">
            {error}
          </div>
        )}
        
        <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
          <h2 className="text-xl font-semibold mb-4">Debug Information</h2>
          <pre className="bg-gray-100 p-4 rounded overflow-auto max-h-40 mb-4">
            {JSON.stringify({ apiBaseUrl: api.defaults.baseURL }, null, 2)}
          </pre>
          
          <h2 className="text-xl font-semibold mb-4">Proposals ({proposals.length})</h2>
          
          {proposals.length === 0 ? (
            <div className="text-center py-4">No proposals found</div>
          ) : (
            <div className="overflow-x-auto">
              <table className="min-w-full bg-white">
                <thead>
                  <tr>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      ID
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Description
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Status
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Date
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Raw Data
                    </th>
                  </tr>
                </thead>
                <tbody>
                  {proposals.map((proposal, index) => (
                    <tr key={proposal.id || index}>
                      <td className="py-2 px-4 border-b border-gray-200">
                        {proposal.id ? proposal.id.substring(0, 8) + '...' : 'N/A'}
                      </td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        {proposal.description || 'No description'}
                      </td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        <span
                          className={`px-2 inline-flex text-xs leading-5 font-semibold rounded-full ${
                            proposal.status === 'DRAFT' || proposal.status === 'PENDING'
                              ? 'bg-yellow-100 text-yellow-800'
                              : proposal.status === 'APPROVED'
                              ? 'bg-green-100 text-green-800'
                              : proposal.status === 'REJECTED'
                              ? 'bg-red-100 text-red-800'
                              : 'bg-blue-100 text-blue-800'
                          }`}
                        >
                          {proposal.status || 'UNKNOWN'}
                        </span>
                      </td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        {proposal.creationDate
                          ? new Date(proposal.creationDate).toLocaleDateString()
                          : 'N/A'}
                      </td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        <details>
                          <summary className="cursor-pointer text-blue-500">View Raw</summary>
                          <pre className="text-xs mt-2 p-2 bg-gray-100 rounded overflow-auto max-h-40">
                            {JSON.stringify(proposal, null, 2)}
                          </pre>
                        </details>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      </div>
    </DashboardLayout>
  );
};

export default TestShowProposals;
