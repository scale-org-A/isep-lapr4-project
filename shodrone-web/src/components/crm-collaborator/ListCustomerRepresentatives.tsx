import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';

interface Representative {
  id: string;
  name: string;
  email: string;
  phone: string;
  position: string;
  customer: string;
}

const ListCustomerRepresentatives: React.FC = () => {
  const [representatives, setRepresentatives] = useState<Representative[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [searchTerm, setSearchTerm] = useState<string>('');

  useEffect(() => {
    const fetchRepresentatives = async () => {
      setLoading(true);
      try {
        // Replace with actual API call
        // const response = await api.getCustomerRepresentatives();
        // setRepresentatives(response.data);
        setError(null);
      } catch (err) {
        setError('Failed to load representatives. Please try again.');
        console.error('Error fetching representatives:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchRepresentatives();
  }, []);

  const filteredRepresentatives = representatives.filter(rep => 
    rep.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
    rep.email.toLowerCase().includes(searchTerm.toLowerCase()) ||
    rep.customer.toLowerCase().includes(searchTerm.toLowerCase())
  );

  const handleEdit = (id: string) => {
    // Navigate to edit page or open modal
    console.log(`Edit representative with ID: ${id}`);
  };

  const handleDisable = async (id: string) => {
    try {
      // Replace with actual API call
      // await api.disableRepresentative(id);
      // Update the list after successful disable
      // setRepresentatives(representatives.filter(rep => rep.id !== id));
    } catch (err) {
      setError('Failed to disable representative. Please try again.');
      console.error('Error disabling representative:', err);
    }
  };

  return (
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">Customer Representatives</h1>
        
        {error && (
          <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
            {error}
          </div>
        )}
        
        <div className="mb-6">
          <input
            type="text"
            placeholder="Search representatives..."
            className="px-4 py-2 border border-gray-300 rounded-md w-full md:w-1/3"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
        
        <div className="bg-white rounded-lg shadow overflow-hidden">
          {loading ? (
            <div className="p-4 text-center text-gray-500">Loading representatives...</div>
          ) : (
            <table className="min-w-full divide-y divide-gray-200">
              <thead className="bg-gray-50">
                <tr>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Name</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Email</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Phone</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Position</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Customer</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Actions</th>
                </tr>
              </thead>
              <tbody className="bg-white divide-y divide-gray-200">
                {filteredRepresentatives.length > 0 ? (
                  filteredRepresentatives.map(rep => (
                    <tr key={rep.id}>
                      <td className="px-6 py-4 whitespace-nowrap">{rep.name}</td>
                      <td className="px-6 py-4 whitespace-nowrap">{rep.email}</td>
                      <td className="px-6 py-4 whitespace-nowrap">{rep.phone}</td>
                      <td className="px-6 py-4 whitespace-nowrap">{rep.position}</td>
                      <td className="px-6 py-4 whitespace-nowrap">{rep.customer}</td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                        <button 
                          onClick={() => handleEdit(rep.id)}
                          className="text-indigo-600 hover:text-indigo-900 mr-4"
                        >
                          Edit
                        </button>
                        <button 
                          onClick={() => handleDisable(rep.id)}
                          className="text-red-600 hover:text-red-900"
                        >
                          Disable
                        </button>
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan={6} className="px-6 py-4 text-center text-gray-500">
                      No representatives found
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          )}
        </div>
      </div>
  );
};

export default ListCustomerRepresentatives;
