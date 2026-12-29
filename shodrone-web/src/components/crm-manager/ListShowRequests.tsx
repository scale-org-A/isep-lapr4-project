import React, { useState } from 'react';
import { showRequestService } from '../../services/showRequestService';
import { ShowRequest } from '../../types';
import DashboardLayout from "../layouts/DashboardLayout";

const ListShowRequests: React.FC = () => {
  const [customerVAT, setCustomerVAT] = useState<string>('');
  const [showRequests, setShowRequests] = useState<ShowRequest[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [submitted, setSubmitted] = useState(false);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!customerVAT.trim()) {
      setError('Please enter a customer VAT');
      return;
    }
    
    setLoading(true);
    setError(null);
    setSubmitted(true);
    
    try {
      const requestsData = await showRequestService.getShowRequestsByCustomer(customerVAT);
      setShowRequests(requestsData);
    } catch (err: any) {
      setError(err.message || 'Failed to load show requests. Please try again.');
      console.error('Error fetching show requests:', err);
    } finally {
      setLoading(false);
    }
  };

  const getStatusBadgeClass = (status: string) => {
    switch (status) {
      case 'PENDING':
        return 'bg-yellow-100 text-yellow-800';
      case 'APPROVED':
        return 'bg-green-100 text-green-800';
      case 'REJECTED':
        return 'bg-red-100 text-red-800';
      case 'COMPLETED':
        return 'bg-blue-100 text-blue-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  };

  const formatDate = (dateString: string | Date) => {
    const date = new Date(dateString);
    return date.toLocaleDateString();
  };

  return (
    <DashboardLayout>
      <div className="container mx-auto p-6 max-w-6xl">
        <h1 className="text-3xl font-bold mb-6">List Show Requests</h1>
        
        <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
          <form onSubmit={handleSubmit} className="mb-6">
            <div className="mb-4">
              <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="customerVAT">
                Customer VAT
              </label>
              <div className="flex">
                <input
                  className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                  id="customerVAT"
                  type="text"
                  placeholder="Enter customer VAT"
                  value={customerVAT}
                  onChange={(e) => setCustomerVAT(e.target.value)}
                  required
                />
                <button
                  type="submit"
                  className="ml-2 bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                  disabled={loading}
                >
                  {loading ? (
                    <span className="flex items-center">
                      <svg className="animate-spin -ml-1 mr-2 h-4 w-4 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                        <circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"></circle>
                        <path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                      </svg>
                      Loading
                    </span>
                  ) : (
                    'Search'
                  )}
                </button>
              </div>
            </div>
          </form>
          
          {error && (
            <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
              <p>{error}</p>
            </div>
          )}

          {submitted && showRequests.length === 0 ? (
            <div className="bg-yellow-100 border border-yellow-400 text-yellow-700 px-4 py-3 rounded mb-4" role="alert">
              <p>No show requests found for this customer.</p>
            </div>
          ) : submitted && showRequests.length > 0 ? (
        <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
          <div className="overflow-x-auto">
            <table className="min-w-full bg-white">
              <thead>
                <tr>
                  <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                    Customer
                  </th>
                  <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                    Date
                  </th>
                  <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                    Location
                  </th>
                  <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                    Duration
                  </th>
                  <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                    # Drones
                  </th>
                  <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                    Status
                  </th>
                  <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                    Actions
                  </th>
                </tr>
              </thead>
              <tbody>
                {showRequests.map((request) => (
                  <tr key={request.id}>
                    <td className="py-2 px-4 border-b border-gray-200">{request.customerId}</td>
                    <td className="py-2 px-4 border-b border-gray-200">{formatDate(request.date)}</td>
                    <td className="py-2 px-4 border-b border-gray-200">
                      {request.location.city}, {request.location.country}
                    </td>
                    <td className="py-2 px-4 border-b border-gray-200">{request.duration}</td>
                    <td className="py-2 px-4 border-b border-gray-200">{request.numberOfDrones}</td>
                    <td className="py-2 px-4 border-b border-gray-200">
                      <span
                        className={`px-2 inline-flex text-xs leading-5 font-semibold rounded-full ${getStatusBadgeClass(
                          request.status
                        )}`}
                      >
                        {request.status}
                      </span>
                    </td>
                    <td className="py-2 px-4 border-b border-gray-200">
                      <button
                        className="text-blue-600 hover:text-blue-900 mr-2"
                        onClick={() => {
                          // View details functionality would go here
                          alert(`View details for request ${request.id}`);
                        }}
                      >
                        View
                      </button>
                      {request.status === 'PENDING' && (
                        <>
                          <button
                            className="text-green-600 hover:text-green-900 mr-2"
                            onClick={async () => {
                              try {
                                await showRequestService.updateShowRequestStatus(request.id, 'APPROVED');
                                // Update the local state to reflect the change
                                setShowRequests(prevRequests => 
                                  prevRequests.map(req => 
                                    req.id === request.id ? { ...req, status: 'APPROVED' } : req
                                  )
                                );
                              } catch (err) {
                                console.error('Error approving request:', err);
                                setError('Failed to approve request. Please try again.');
                              }
                            }}
                          >
                            Approve
                          </button>
                          <button
                            className="text-red-600 hover:text-red-900"
                            onClick={async () => {
                              try {
                                await showRequestService.updateShowRequestStatus(request.id, 'REJECTED');
                                // Update the local state to reflect the change
                                setShowRequests(prevRequests => 
                                  prevRequests.map(req => 
                                    req.id === request.id ? { ...req, status: 'REJECTED' } : req
                                  )
                                );
                              } catch (err) {
                                console.error('Error rejecting request:', err);
                                setError('Failed to reject request. Please try again.');
                              }
                            }}
                          >
                            Reject
                          </button>
                        </>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
          ) : null}
        </div>
      </div>
    </DashboardLayout>
  );
};

export default ListShowRequests;

// Add this function to the showRequestService.ts file
// getShowRequestsByCustomer: async (customerVAT: string): Promise<ShowRequest[]> => {
//   const response = await api.get(`/show-requests/customer/${customerVAT}`);
//   return response.data;
// },
