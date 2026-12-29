import React, { useState, useEffect } from 'react';
import { customerRepService } from '../../services/customerRepService';
import { customerService } from '../../services/customerService';
import { CustomerRepresentative, Customer } from '../../types';

const ListRepresentative: React.FC = () => {
  const [representatives, setRepresentatives] = useState<CustomerRepresentative[]>([]);
  const [customers, setCustomers] = useState<Record<string, Customer>>({});
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [searchTerm, setSearchTerm] = useState<string>('');
  const [filterCustomerId, setFilterCustomerId] = useState<string>('');

  useEffect(() => {
    const fetchData = async () => {
      setLoading(true);
      try {
        // Fetch all representatives
        const repsData = await customerRepService.getAllRepresentatives();
        setRepresentatives(repsData);
        
        // Fetch all customers to map customer IDs to names
        const customersData = await customerService.getAllCustomers();
        const customersMap: Record<string, Customer> = {};
        customersData.forEach(customer => {
          customersMap[customer.id] = customer;
        });
        setCustomers(customersMap);
        
        setError(null);
      } catch (err) {
        setError('Failed to load representatives. Please try again.');
        console.error('Error fetching representatives:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchData();
  }, []);

  const filteredRepresentatives = representatives.filter(rep => {
    const matchesSearch = 
      rep.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
      rep.email.toLowerCase().includes(searchTerm.toLowerCase()) ||
      rep.position.toLowerCase().includes(searchTerm.toLowerCase()) ||
      (customers[rep.customerId]?.name || '').toLowerCase().includes(searchTerm.toLowerCase());
    
    if (filterCustomerId && filterCustomerId !== 'all') {
      return matchesSearch && rep.customerId === filterCustomerId;
    }
    
    return matchesSearch;
  });

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-6">Customer Representatives</h1>
      
      {error && (
        <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
          {error}
        </div>
      )}
      
      <div className="mb-6 flex flex-col md:flex-row md:items-center md:justify-between gap-4">
        <div className="w-full md:w-1/3">
          <input
            type="text"
            placeholder="Search by name, email, position..."
            className="px-4 py-2 border border-gray-300 rounded-md w-full"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
        
        <div className="w-full md:w-1/3">
          <select
            className="px-4 py-2 border border-gray-300 rounded-md w-full"
            value={filterCustomerId}
            onChange={(e) => setFilterCustomerId(e.target.value)}
          >
            <option value="">All Customers</option>
            {Object.values(customers).map(customer => (
              <option key={customer.id} value={customer.id}>
                {customer.name}
              </option>
            ))}
          </select>
        </div>
      </div>
      
      <div className="bg-white rounded-lg shadow overflow-hidden">
        {loading ? (
          <div className="p-8 text-center">
            <div className="inline-block animate-spin rounded-full h-8 w-8 border-t-2 border-b-2 border-blue-600 mb-2"></div>
            <p className="text-gray-500">Loading representatives...</p>
          </div>
        ) : (
          <div className="overflow-x-auto">
            <table className="min-w-full divide-y divide-gray-200">
              <thead className="bg-gray-50">
                <tr>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Name</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Customer</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Position</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Contact</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Actions</th>
                </tr>
              </thead>
              <tbody className="bg-white divide-y divide-gray-200">
                {filteredRepresentatives.length > 0 ? (
                  filteredRepresentatives.map(rep => (
                    <tr key={rep.id} className="hover:bg-gray-50">
                      <td className="px-6 py-4 whitespace-nowrap">
                        <div className="font-medium text-gray-900">{rep.name}</div>
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap">
                        {customers[rep.customerId]?.name || 'Unknown Customer'}
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap">{rep.position}</td>
                      <td className="px-6 py-4">
                        <div>{rep.email}</div>
                        <div className="text-sm text-gray-500">{rep.phoneNumber}</div>
                      </td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                        <a 
                          href={`/crm-collaborator/edit-representative/${rep.id}`}
                          className="text-blue-600 hover:text-blue-900 mr-4"
                        >
                          Edit
                        </a>
                        <a 
                          href={`/crm-collaborator/disable-representative/${rep.id}`}
                          className="text-red-600 hover:text-red-900"
                        >
                          Disable
                        </a>
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan={5} className="px-6 py-8 text-center text-gray-500">
                      {searchTerm || filterCustomerId ? 'No representatives found matching your search criteria' : 'No representatives available'}
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
};

export default ListRepresentative;
