import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { customerRepService } from '../../services/customerRepService';
import { customerService } from '../../services/customerService';
import { CustomerRepresentative, Customer } from '../../types';

const DisableRepresentative: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  
  const [representative, setRepresentative] = useState<CustomerRepresentative | null>(null);
  const [customer, setCustomer] = useState<Customer | null>(null);
  const [loading, setLoading] = useState(false);
  const [fetchingData, setFetchingData] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  useEffect(() => {
    const fetchData = async () => {
      if (!id) {
        setError('Representative ID is missing');
        setFetchingData(false);
        return;
      }

      try {
        // Fetch representative data
        const representativeData = await customerRepService.getRepresentativeById(id);
        setRepresentative(representativeData);
        
        // Fetch all customers and find the one matching the representative's customerId
        const customersData = await customerService.getAllCustomers();
        const customerData = customersData.find(c => c.id === representativeData.customerId);
        if (customerData) {
          setCustomer(customerData);
        } else {
          throw new Error('Customer not found');
        }
        
        setError(null);
      } catch (err) {
        setError('Failed to load representative data. Please try again.');
        console.error('Error fetching representative data:', err);
      } finally {
        setFetchingData(false);
      }
    };

    fetchData();
  }, [id]);

  const handleDisable = async () => {
    if (!id) {
      setError('Representative ID is missing');
      return;
    }

    setLoading(true);
    setError(null);
    setSuccess(null);

    try {
      await customerRepService.disableRepresentative(id);
      
      setSuccess('Representative has been disabled successfully!');
      
      // Redirect after a short delay
      setTimeout(() => {
        navigate('/crm-collaborator/list-representative');
      }, 2000);
    } catch (err: any) {
      setError(err.message || 'Failed to disable representative. Please try again.');
      console.error('Error disabling representative:', err);
    } finally {
      setLoading(false);
    }
  };

  if (fetchingData) {
    return (
      <div className="p-6">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
        </div>
      </div>
    );
  }

  if (!representative || !customer) {
    return (
      <div className="p-6">
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
          <p>Representative not found or data could not be loaded.</p>
        </div>
        <button
          className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
          onClick={() => navigate('/crm-collaborator/list-representative')}
        >
          Back to Representatives
        </button>
      </div>
    );
  }

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-6">Disable Customer Representative</h1>

      {error && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
          <p>{error}</p>
        </div>
      )}

      {success && (
        <div className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4" role="alert">
          <p>{success}</p>
        </div>
      )}

      <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
        <div className="mb-6">
          <h2 className="text-xl font-semibold mb-4">Are you sure you want to disable this representative?</h2>
          
          <div className="bg-gray-50 p-4 rounded-lg mb-4">
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <div>
                <p className="text-sm font-medium text-gray-500">Name</p>
                <p className="text-base font-medium">{representative.name}</p>
              </div>
              <div>
                <p className="text-sm font-medium text-gray-500">Position</p>
                <p className="text-base">{representative.position}</p>
              </div>
              <div>
                <p className="text-sm font-medium text-gray-500">Email</p>
                <p className="text-base">{representative.email}</p>
              </div>
              <div>
                <p className="text-sm font-medium text-gray-500">Phone</p>
                <p className="text-base">{representative.phoneNumber}</p>
              </div>
              <div>
                <p className="text-sm font-medium text-gray-500">Customer</p>
                <p className="text-base">{customer.name}</p>
              </div>
            </div>
          </div>
          
          <div className="bg-yellow-50 border-l-4 border-yellow-400 p-4 mb-4">
            <div className="flex">
              <div className="flex-shrink-0">
                <svg className="h-5 w-5 text-yellow-400" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 20 20" fill="currentColor">
                  <path fillRule="evenodd" d="M8.257 3.099c.765-1.36 2.722-1.36 3.486 0l5.58 9.92c.75 1.334-.213 2.98-1.742 2.98H4.42c-1.53 0-2.493-1.646-1.743-2.98l5.58-9.92zM11 13a1 1 0 11-2 0 1 1 0 012 0zm-1-8a1 1 0 00-1 1v3a1 1 0 002 0V6a1 1 0 00-1-1z" clipRule="evenodd" />
                </svg>
              </div>
              <div className="ml-3">
                <p className="text-sm text-yellow-700">
                  Disabling this representative will prevent them from being associated with new show requests or proposals. This action can be reversed later.
                </p>
              </div>
            </div>
          </div>
        </div>

        <div className="flex items-center justify-between">
          <button
            className="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
            onClick={handleDisable}
            disabled={loading}
          >
            {loading ? 'Processing...' : 'Disable Representative'}
          </button>
          <button
            className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
            type="button"
            onClick={() => navigate('/crm-collaborator/list-representative')}
          >
            Cancel
          </button>
        </div>
      </div>
    </div>
  );
};

export default DisableRepresentative;
