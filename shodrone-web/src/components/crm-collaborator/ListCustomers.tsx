import React, { useState, useEffect } from 'react';
import { customerService } from '../../services/customerService';
import { Customer } from '../../types';
import DashboardLayout from "../layouts/DashboardLayout";
import api from '../../services/apiConfig';

const ListCustomers: React.FC = () => {
  const [customers, setCustomers] = useState<Customer[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [apiStatus, setApiStatus] = useState<string>('Checking API status...');

  // Check API status
  useEffect(() => {
    const checkApiStatus = async () => {
      try {
        await api.get('/health-check');
        setApiStatus('API is online');
      } catch (err) {
        setApiStatus('API is offline or unreachable');
        console.error('API health check failed:', err);
      }
    };
    
    checkApiStatus();
  }, []);

  useEffect(() => {
    const fetchCustomers = async () => {
      try {
        console.log('Fetching customers from API...');
        const customersData = await customerService.getAllCustomers();
        console.log('Customers data received:', customersData);
        
        // Check if we got valid data
        if (customersData && Array.isArray(customersData) && customersData.length > 0) {
          setCustomers(customersData);
        } else {
          // If API returned empty array, show appropriate message
          setCustomers([]);
          if (apiStatus.includes('offline')) {
            setError('Cannot load customers: API is offline or unreachable.');
          }
        }
      } catch (err) {
        setError('Failed to load customers. Please try again.');
        console.error('Error fetching customers:', err);
        // Ensure customers is empty when there's an error
        setCustomers([]);
      } finally {
        setLoading(false);
      }
    };

    fetchCustomers();
  }, [apiStatus]);

  if (loading) {
    return (
      <div className="container mx-auto p-6 max-w-4xl">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
        </div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="container mx-auto p-6 max-w-4xl">
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
          <p>{error}</p>
        </div>
      </div>
    );
  }

  return (
    <DashboardLayout>
      <div className="container mx-auto p-6 max-w-4xl">
        <h1 className="text-3xl font-bold mb-6">Customer List</h1>
        
        {/* API Status Indicator */}
        <div className={`mb-4 p-3 rounded ${apiStatus.includes('offline') ? 'bg-red-100 border border-red-400 text-red-700' : 'bg-blue-100 border border-blue-400 text-blue-700'}`}>
          <p><strong>API Status:</strong> {apiStatus}</p>
          <p className="text-sm mt-1">API URL: {api.defaults.baseURL}/customers</p>
        </div>

        {error && (
          <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
            <p>{error}</p>
          </div>
        )}

        {loading ? (
          <div className="flex justify-center items-center h-64">
            <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
          </div>
        ) : customers.length === 0 ? (
          <div className="bg-yellow-100 border border-yellow-400 text-yellow-700 px-4 py-3 rounded mb-4" role="alert">
            <p>No customers found. Please add some customers first.</p>
            <p className="text-sm mt-2">If you believe this is an error, please check that:</p>
            <ul className="list-disc ml-5 text-sm">
              <li>The backend API is running at {api.defaults.baseURL}</li>
              <li>The customers endpoint is correctly configured</li>
              <li>There are customers in the database</li>
            </ul>
          </div>
        ) : (
          <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
            <div className="overflow-x-auto">
              <table className="min-w-full bg-white">
                <thead>
                  <tr>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Name
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      VAT Number
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Email
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Phone
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Status
                    </th>
                  </tr>
                </thead>
                <tbody>
                  {customers.map((customer) => (
                    <tr key={customer.id}>
                      <td className="py-2 px-4 border-b border-gray-200">{customer.name}</td>
                      <td className="py-2 px-4 border-b border-gray-200">{customer.vatNumber}</td>
                      <td className="py-2 px-4 border-b border-gray-200">{customer.email}</td>
                      <td className="py-2 px-4 border-b border-gray-200">{customer.phoneNumber}</td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        <span
                          className={`px-2 inline-flex text-xs leading-5 font-semibold rounded-full ${
                            customer.isActive
                              ? 'bg-green-100 text-green-800'
                              : 'bg-red-100 text-red-800'
                          }`}
                        >
                          {customer.isActive ? 'Active' : 'Inactive'}
                        </span>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>
        )}
      </div>
    </DashboardLayout>
  );
};

export default ListCustomers;
