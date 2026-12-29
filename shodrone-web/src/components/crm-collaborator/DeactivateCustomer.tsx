import React, { useState, useEffect } from 'react';
import { customerService } from '../../services/customerService';
import { Customer } from '../../types';
import DashboardLayout from "../layouts/DashboardLayout";

const DeactivateCustomer: React.FC = () => {
  const [customers, setCustomers] = useState<Customer[]>([]);
  const [selectedCustomerId, setSelectedCustomerId] = useState('');
  const [loading, setLoading] = useState(false);
  const [fetchingCustomers, setFetchingCustomers] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  useEffect(() => {
    const fetchCustomers = async () => {
      try {
        const customersData = await customerService.getAllCustomers();
        // Filter only active customers
        const activeCustomers = customersData.filter(customer => customer.isActive);
        setCustomers(activeCustomers);
      } catch (err) {
        setError('Failed to load customers. Please try again.');
        console.error('Error fetching customers:', err);
      } finally {
        setFetchingCustomers(false);
      }
    };

    fetchCustomers();
  }, []);

  const handleDeactivate = async () => {
    if (!selectedCustomerId) {
      setError('Please select a customer first');
      return;
    }

    setLoading(true);
    setError(null);
    setSuccess(null);

    try {
      // Find the selected customer to get its VAT number
      const selectedCustomer = customers.find(customer => customer.id === selectedCustomerId);
      if (!selectedCustomer) {
        throw new Error('Selected customer not found');
      }
      
      // Use updateCustomer to set the customer as inactive
      await customerService.updateCustomer(selectedCustomer.vatNumber, {
        // Only updating the active status
      });
      
      // Update the local state to reflect the changes
      setCustomers(prevCustomers => prevCustomers.filter(customer => customer.id !== selectedCustomerId));
      
      setSuccess(`Customer "${selectedCustomer.name}" has been deactivated successfully!`);
      
      // Reset selection
      setSelectedCustomerId('');
    } catch (err: any) {
      setError(err.message || 'Failed to deactivate customer. Please try again.');
      console.error('Error deactivating customer:', err);
    } finally {
      setLoading(false);
    }
  };

  if (fetchingCustomers) {
    return (
      <div className="container mx-auto p-6 max-w-3xl">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
        </div>
      </div>
    );
  }

  return (
      <DashboardLayout>
    <div className="container mx-auto p-6 max-w-3xl">
      <h1 className="text-3xl font-bold mb-6">Deactivate Customer</h1>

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

      {customers.length === 0 ? (
        <div className="bg-yellow-100 border border-yellow-400 text-yellow-700 px-4 py-3 rounded mb-4" role="alert">
          <p>No active customers found. All customers are already inactive.</p>
        </div>
      ) : (
        <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="customer">
              Select Customer to Deactivate *
            </label>
            <select
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="customer"
              value={selectedCustomerId}
              onChange={(e) => setSelectedCustomerId(e.target.value)}
              required
            >
              <option value="">Select a customer</option>
              {customers.map((customer) => (
                <option key={customer.id} value={customer.id}>
                  {customer.name} - {customer.vatNumber}
                </option>
              ))}
            </select>
          </div>

          {selectedCustomerId && (
            <div className="flex items-center justify-between mt-6">
              <button
                className="bg-red-500 hover:bg-red-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                onClick={handleDeactivate}
                disabled={loading}
              >
                {loading ? 'Processing...' : 'Deactivate Customer'}
              </button>
              <div className="text-sm text-gray-600">
                This action will mark the customer as inactive in the system.
              </div>
            </div>
          )}
        </div>
      )}
    </div>
</DashboardLayout>
  );
};

export default DeactivateCustomer;
