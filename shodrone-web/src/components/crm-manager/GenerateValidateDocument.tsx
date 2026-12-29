import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';
import { showProposalService } from '../../services/showProposalService';
import { ShowProposal } from '../../types';

const GenerateValidateDocument: React.FC = () => {
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);
  const [proposals, setProposals] = useState<ShowProposal[]>([]);
  const [selectedProposal, setSelectedProposal] = useState<ShowProposal | null>(null);
  const [generatedDocument, setGeneratedDocument] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  // Fetch draft proposals on component mount
  useEffect(() => {
    const fetchProposals = async () => {
      setLoading(true);
      setError(null);
      try {
        const data = await showProposalService.getAllDraftProposals();
        setProposals(data);
      } catch (err) {
        setError('Failed to load proposals. Please try again.');
        console.error('Error fetching proposals:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchProposals();
  }, []);

  const handleGenerateDocument = async () => {
    if (!selectedProposal) {
      setError('Please select a proposal first');
      return;
    }
    
    setLoading(true);
    setError(null);
    setSuccess(null);
    setGeneratedDocument(null);
    
    try {
      const updatedProposal = await showProposalService.generateAndValidateDocument(selectedProposal.id);
      setSuccess(`Proposal Document successfully generated for show proposal: ${updatedProposal.id}`);
      setSelectedProposal(updatedProposal);
      if (updatedProposal.document) {
        setGeneratedDocument(updatedProposal.document.document);
      }
    } catch (err) {
      setError('Failed to generate document. Please try again.');
      console.error('Error generating document:', err);
    } finally {
      setLoading(false);
    }
  };

  return (

      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">Generate and Validate Document</h1>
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
          
          {loading ? (
            <div className="flex justify-center items-center py-8">
              <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
            </div>
          ) : (
            <div>
              {proposals.length === 0 ? (
                <div className="text-center py-8">
                  <p className="text-gray-500">There are no available proposals in DRAFT status.</p>
                </div>
              ) : (
                <div className="space-y-6">
                  <div>
                    <h2 className="text-lg font-semibold mb-2">Select a proposal:</h2>
                    <div className="border rounded-md overflow-hidden">
                      <table className="min-w-full divide-y divide-gray-200">
                        <thead className="bg-gray-50">
                          <tr>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">ID</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Customer ID</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Created At</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Status</th>
                            <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Action</th>
                          </tr>
                        </thead>
                        <tbody className="bg-white divide-y divide-gray-200">
                          {proposals.map((proposal) => (
                            <tr 
                              key={proposal.id} 
                              className={selectedProposal?.id === proposal.id ? 'bg-blue-50' : ''}
                              onClick={() => setSelectedProposal(proposal)}
                            >
                              <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{proposal.id}</td>
                              <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{proposal.customerId}</td>
                              <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{new Date(proposal.createdAt).toLocaleDateString()}</td>
                              <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">{proposal.status}</td>
                              <td className="px-6 py-4 whitespace-nowrap text-sm">
                                <button 
                                  className="text-blue-600 hover:text-blue-900"
                                  onClick={() => setSelectedProposal(proposal)}
                                >
                                  Select
                                </button>
                              </td>
                            </tr>
                          ))}
                        </tbody>
                      </table>
                    </div>
                  </div>
                  
                  {selectedProposal && (
                    <div className="pt-4">
                      <button
                        type="button"
                        onClick={handleGenerateDocument}
                        disabled={loading}
                        className={`px-4 py-2 bg-blue-600 text-white rounded-md hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 ${loading ? 'opacity-70 cursor-not-allowed' : ''}`}
                      >
                        Generate Document
                      </button>
                    </div>
                  )}
                  
                  {generatedDocument && (
                    <div className="mt-6">
                      <h2 className="text-lg font-semibold mb-2">Generated Document:</h2>
                      <div className="border p-4 rounded-md bg-gray-50 whitespace-pre-wrap">
                        {generatedDocument}
                      </div>
                    </div>
                  )}
                </div>
              )}
            </div>
          )}
        </div>
      </div>
  );
};

export default GenerateValidateDocument;