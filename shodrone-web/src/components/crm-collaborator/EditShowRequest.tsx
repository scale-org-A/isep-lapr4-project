import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import api from '../../services/apiConfig';

interface ShowRequest {
  id: string;
  customerId: string;
  customerName?: string;
  representativeId: string;
  representativeName?: string;
  eventDate: string;
  eventLocation: string;
  eventType: string;
  description: string;
  status: string;
  budget: number;
  attendees: number;
}

const EditShowRequest: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const navigate = useNavigate();
  
  const [showRequest, setShowRequest] = useState<ShowRequest | null>(null);
  const [eventDate, setEventDate] = useState('');
  const [eventLocation, setEventLocation] = useState('');
  const [eventType, setEventType] = useState('');
  const [description, setDescription] = useState('');
  const [budget, setBudget] = useState<number>(0);
  const [attendees, setAttendees] = useState<number>(0);
  
  const [loading, setLoading] = useState<boolean>(false);
  const [fetchingData, setFetchingData] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  useEffect(() => {
    const fetchShowRequest = async () => {
      if (!id) {
        setError('Show request ID is missing');
        setFetchingData(false);
        return;
      }

      try {
        const response = await api.get(`/show-requests/${id}`);
        const requestData = response.data;
        setShowRequest(requestData);
        
        // Set form fields
        setEventDate(requestData.eventDate);
        setEventLocation(requestData.eventLocation);
        setEventType(requestData.eventType);
        setDescription(requestData.description);
        setBudget(requestData.budget);
        setAttendees(requestData.attendees);
        
        setError(null);
      } catch (err) {
        setError('Failed to load show request data. Please try again.');
        console.error('Error fetching show request:', err);
      } finally {
        setFetchingData(false);
      }
    };

    fetchShowRequest();
  }, [id]);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    
    if (!id || !showRequest) {
      setError('Show request data is missing');
      return;
    }
    
    // Validate form
    if (!eventDate || !eventLocation || !eventType || !description || budget <= 0 || attendees <= 0) {
      setError('Please fill in all required fields with valid values.');
      return;
    }

    setLoading(true);
    setError(null);
    setSuccess(null);
    
    try {
      await api.put(`/show-requests/${id}`, {
        eventDate,
        eventLocation,
        eventType,
        description,
        budget,
        attendees
      });

      setSuccess('Show request updated successfully!');
      
      // Redirect after a short delay
      setTimeout(() => {
        navigate('/crm-collaborator/list-show-request');
      }, 2000);
    } catch (err: any) {
      setError(err.message || 'Failed to update show request. Please try again.');
      console.error('Error updating show request:', err);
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

  if (!showRequest) {
    return (
      <div className="p-6">
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
          <p>Show request not found or could not be loaded.</p>
        </div>
        <button
          className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
          onClick={() => navigate('/crm-collaborator/list-show-request')}
        >
          Back to Show Requests
        </button>
      </div>
    );
  }

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-6">Edit Show Request</h1>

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
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4 mb-4">
            <div>
              <p className="text-sm font-medium text-gray-500">Customer</p>
              <p className="text-base font-medium">{showRequest.customerName}</p>
            </div>
            <div>
              <p className="text-sm font-medium text-gray-500">Representative</p>
              <p className="text-base">{showRequest.representativeName}</p>
            </div>
            <div>
              <p className="text-sm font-medium text-gray-500">Status</p>
              <p className="text-base">
                <span className={`inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium ${
                  showRequest.status === 'PENDING' ? 'bg-yellow-100 text-yellow-800' : 
                  showRequest.status === 'APPROVED' ? 'bg-green-100 text-green-800' : 
                  showRequest.status === 'REJECTED' ? 'bg-red-100 text-red-800' : 
                  'bg-gray-100 text-gray-800'
                }`}>
                  {showRequest.status}
                </span>
              </p>
            </div>
          </div>
        </div>

        <form onSubmit={handleSubmit}>
          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="eventDate">
              Event Date *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="eventDate"
              type="date"
              value={eventDate}
              onChange={(e) => setEventDate(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="eventLocation">
              Event Location *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="eventLocation"
              type="text"
              placeholder="Enter event location"
              value={eventLocation}
              onChange={(e) => setEventLocation(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="eventType">
              Event Type *
            </label>
            <select
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="eventType"
              value={eventType}
              onChange={(e) => setEventType(e.target.value)}
              required
            >
              <option value="">Select event type</option>
              <option value="CORPORATE">Corporate Event</option>
              <option value="WEDDING">Wedding</option>
              <option value="BIRTHDAY">Birthday Party</option>
              <option value="FESTIVAL">Festival</option>
              <option value="CONCERT">Concert</option>
              <option value="OTHER">Other</option>
            </select>
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="description">
              Description *
            </label>
            <textarea
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="description"
              placeholder="Enter event description"
              rows={4}
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="budget">
              Budget (€) *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="budget"
              type="number"
              min="0"
              step="100"
              placeholder="Enter budget"
              value={budget}
              onChange={(e) => setBudget(Number(e.target.value))}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="attendees">
              Expected Attendees *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="attendees"
              type="number"
              min="1"
              placeholder="Enter number of attendees"
              value={attendees}
              onChange={(e) => setAttendees(Number(e.target.value))}
              required
            />
          </div>

          <div className="flex items-center justify-between">
            <button
              className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              type="submit"
              disabled={loading}
            >
              {loading ? 'Updating...' : 'Update Show Request'}
            </button>
            <button
              className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
              type="button"
              onClick={() => navigate('/crm-collaborator/list-show-request')}
            >
              Cancel
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default EditShowRequest;