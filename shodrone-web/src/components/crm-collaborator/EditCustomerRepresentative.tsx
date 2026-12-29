import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { customerRepresentativeService } from '../../services/customerRepresentativeService';
import { CustomerRepresentative } from '../../types';

const EditCustomerRepresentative: React.FC = () => {
  const [representatives, setRepresentatives] = useState<CustomerRepresentative[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [selectedRepId, setSelectedRepId] = useState<string | null>(null);
  const [selectedRep, setSelectedRep] = useState<CustomerRepresentative | null>(null);
  const [editOption, setEditOption] = useState<number | null>(null);
  const [newEmail, setNewEmail] = useState<string>('');
  const [newPhone, setNewPhone] = useState<string>('');
  const navigate = useNavigate();

  // Fetch representatives on component mount
  useEffect(() => {
    const fetchRepresentatives = async () => {
      try {
        const data = await customerRepresentativeService.getAllActiveRepresentatives();
        setRepresentatives(data);
      } catch (err) {
        setError('Failed to load customer representatives. Please try again.');
        console.error('Error fetching representatives:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchRepresentatives();
  }, []);

  // Handle representative selection
  const handleSelectRepresentative = (rep: CustomerRepresentative) => {
    setSelectedRepId(rep.id);
    setSelectedRep(rep);
    setEditOption(null);
    setError(null);
    setSuccess(null);
    setNewEmail(rep.email);
    setNewPhone(rep.phoneNumber);
  };

  // Handle edit option selection
  const handleSelectEditOption = (option: number) => {
    setEditOption(option);
  };

  // Handle cancel
  const handleCancel = () => {
    if (editOption !== null) {
      setEditOption(null);
    } else {
      setSelectedRepId(null);
      setSelectedRep(null);
    }
  };

  // Handle submit edit
  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedRepId || editOption === null) return;
    
    setLoading(true);
    setError(null);
    setSuccess(null);
    
    try {
      let updatedRep: CustomerRepresentative | null = null;
      
      if (editOption === 1) { // Edit email
        updatedRep = await customerRepresentativeService.updateRepresentative(selectedRepId, {
          email: newEmail
        });
        setSuccess(`Email successfully updated to: ${newEmail}`);
      } else if (editOption === 2) { // Edit phone
        updatedRep = await customerRepresentativeService.updateRepresentative(selectedRepId, {
          phoneNumber: newPhone
        });
        setSuccess(`Phone number successfully updated to: ${newPhone}`);
      }
      
      // Update the representatives list with the updated representative
      if (updatedRep) {
        setRepresentatives(representatives.map(rep => 
          rep.id === selectedRepId ? { ...rep, ...updatedRep } : rep
        ));
      }
      
      // Reset edit mode
      setEditOption(null);
    } catch (err: any) {
      setError(err.message || 'Failed to update representative. Please try again.');
      console.error('Error updating representative:', err);
    } finally {
      setLoading(false);
    }
  };

  // Handle back to dashboard
  const handleBackToDashboard = () => {
    navigate('/crm-collaborator/dashboard');
  };

  // Render edit form based on selected option
  const renderEditForm = () => {
    if (!selectedRep || editOption === null) return null;
    
    return (
      <form onSubmit={handleSubmit} className="mt-4">
        {editOption === 1 && (
          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="email">
              New Email
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="email"
              type="email"
              value={newEmail}
              onChange={(e) => setNewEmail(e.target.value)}
              required
            />
          </div>
        )}
        
        {editOption === 2 && (
          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="phone">
              New Phone Number
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="phone"
              type="tel"
              value={newPhone}
              onChange={(e) => setNewPhone(e.target.value)}
              required
            />
          </div>
        )}
        
        <div className="flex space-x-4">
          <button
            type="submit"
            disabled={loading}
            className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
          >
            {loading ? 'Updating...' : 'Update'}
          </button>
          <button
            type="button"
            onClick={handleCancel}
            className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
          >
            Cancel
          </button>
        </div>
      </form>
    );
  };

  return (

      <div className="container mx-auto p-6 max-w-4xl">
        <h1 className="text-3xl font-bold mb-6">Edit Customer Representative</h1>
        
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

        {loading && !representatives.length ? (
          <div className="flex justify-center items-center h-64">
            <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
          </div>
        ) : representatives.length === 0 ? (
          <div className="bg-yellow-100 border border-yellow-400 text-yellow-700 px-4 py-3 rounded mb-4" role="alert">
            <p>No customer representatives available.</p>
            <div className="mt-4">
              <button
                onClick={handleBackToDashboard}
                className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                Back to Dashboard
              </button>
            </div>
          </div>
        ) : selectedRep ? (
          <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
            <h2 className="text-xl font-semibold mb-4">
              Editing: {selectedRep.name}
            </h2>
            
            {editOption === null ? (
              <div>
                <p className="mb-4">Current information:</p>
                <ul className="mb-6 list-disc pl-5">
                  <li><strong>Email:</strong> {selectedRep.email}</li>
                  <li><strong>Phone:</strong> {selectedRep.phoneNumber}</li>
                </ul>
                
                <p className="mb-4">What would you like to edit?</p>
                <div className="space-y-2">
                  <button
                    onClick={() => handleSelectEditOption(1)}
                    className="block w-full text-left px-4 py-2 bg-gray-100 hover:bg-gray-200 rounded"
                  >
                    1) Email
                  </button>
                  <button
                    onClick={() => handleSelectEditOption(2)}
                    className="block w-full text-left px-4 py-2 bg-gray-100 hover:bg-gray-200 rounded"
                  >
                    2) Phone Number
                  </button>
                  <button
                    onClick={handleCancel}
                    className="block w-full text-left px-4 py-2 bg-gray-100 hover:bg-gray-200 rounded"
                  >
                    0) Cancel
                  </button>
                </div>
              </div>
            ) : (
              renderEditForm()
            )}
          </div>
        ) : (
          <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
            <h2 className="text-xl font-semibold mb-4">Select a representative to edit:</h2>
            <div className="overflow-x-auto">
              <table className="min-w-full bg-white">
                <thead>
                  <tr>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Name
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Email
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Phone
                    </th>
                    <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                      Action
                    </th>
                  </tr>
                </thead>
                <tbody>
                  {representatives.map((rep) => (
                    <tr key={rep.id}>
                      <td className="py-2 px-4 border-b border-gray-200">{rep.name}</td>
                      <td className="py-2 px-4 border-b border-gray-200">{rep.email}</td>
                      <td className="py-2 px-4 border-b border-gray-200">{rep.phoneNumber}</td>
                      <td className="py-2 px-4 border-b border-gray-200">
                        <button
                          onClick={() => handleSelectRepresentative(rep)}
                          className="text-blue-600 hover:text-blue-900 font-medium"
                        >
                          Edit
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
            <div className="mt-6">
              <button
                onClick={handleBackToDashboard}
                className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              >
                Cancel
              </button>
            </div>
          </div>
        )}
      </div>

  );
};

export default EditCustomerRepresentative;