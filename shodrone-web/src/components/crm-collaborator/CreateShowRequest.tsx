import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { Address, Customer } from '../../types';
import { customerService } from '../../services/customerService';
import { showRequestService } from '../../services/showRequestService';

const CreateShowRequest: React.FC = () => {
  const nav = useNavigate();

  /* ────────────────────────────────  STATE  ──────────────────────────────── */
  const [customers, setCustomers] = useState<Customer[]>([]);
  const [customerVAT, setCustomerVAT] = useState('');
  const [date, setDate] = useState('');
  const [location, setLocation] = useState<Address>({
    street: '',
    city: '',
    zipCode: '',
    country: ''
  });
  const [hasStage, setHasStage] = useState(false);
  const [duration, setDuration] = useState('');
  const [extraInfo, setExtraInfo] = useState('');
  const [description, setDescription] = useState('');
  const [numberOfDrones, setNumberOfDrones] = useState<number>(0);

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState(false);

  /* ─────────────────────────────  LOAD DATA  ─────────────────────────────── */
  useEffect(() => {
    customerService
      .getAllCustomers()
      .then(setCustomers)
      .catch(() => setCustomers([]));
  }, []);

  /* ───────────────────────────────  SUBMIT  ──────────────────────────────── */
  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (
      !customerVAT ||
      !date ||
      !location.street ||
      !location.city ||
      !location.country ||
      !duration ||
      !description ||
      numberOfDrones <= 0
    ) {
      setError('Please fill in all required fields.');
      return;
    }

    setLoading(true);
    setError(null);

    try {
      await showRequestService.createShowRequest({
        customerVAT,
        date,
        location,
        hasStage,
        duration,
        extraInfo,
        description,
        numberOfDrones
      });

      setSuccess(true);
      setTimeout(() => nav('/dashboard'), 1500);
    } catch {
      setError('Failed to create show request. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  /* ────────────────────────────────  UI  ─────────────────────────────────── */
  return (
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">Create Show Request</h1>

        {error && (
          <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
            {error}
          </div>
        )}
        {success && (
          <div className="mb-4 p-3 bg-green-100 border border-green-400 text-green-700 rounded">
            Show request created successfully!
          </div>
        )}

        <form className="space-y-4" onSubmit={handleSubmit}>
          {/* Customer VAT */}
          <div>
            <label className="block text-sm font-medium mb-1">
              Customer (VAT) *
            </label>
            <select
              className="w-full border px-3 py-2 rounded"
              value={customerVAT}
              onChange={e => setCustomerVAT(e.target.value)}
              required
            >
              <option value="">Select customer</option>
              {customers.map(c => (
                <option key={c.id} value={c.vatNumber}>
                  {c.name} — {c.vatNumber}
                </option>
              ))}
            </select>
          </div>

          {/* Date */}
          <div>
            <label className="block text-sm font-medium mb-1">
              Show Date *
            </label>
            <input
              type="date"
              className="w-full border px-3 py-2 rounded"
              value={date}
              onChange={e => setDate(e.target.value)}
              required
            />
          </div>

          {/* Location */}
          <fieldset className="border rounded p-4">
            <legend className="text-sm font-medium">Location *</legend>
            <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
              <input
                type="text"
                placeholder="Street"
                value={location.street}
                onChange={e =>
                  setLocation({ ...location, street: e.target.value })
                }
                className="border px-3 py-2 rounded"
                required
              />
              <input
                type="text"
                placeholder="City"
                value={location.city}
                onChange={e =>
                  setLocation({ ...location, city: e.target.value })
                }
                className="border px-3 py-2 rounded"
                required
              />
              <input
                type="text"
                placeholder="ZIP Code"
                value={location.zipCode}
                onChange={e =>
                  setLocation({ ...location, zipCode: e.target.value })
                }
                className="border px-3 py-2 rounded"
              />
              <input
                type="text"
                placeholder="Country"
                value={location.country}
                onChange={e =>
                  setLocation({ ...location, country: e.target.value })
                }
                className="border px-3 py-2 rounded"
                required
              />
            </div>
          </fieldset>

          {/* Has stage */}
          <div className="flex items-center gap-2">
            <input
              type="checkbox"
              checked={hasStage}
              onChange={e => setHasStage(e.target.checked)}
              id="hasStage"
            />
            <label htmlFor="hasStage">Requires Stage</label>
          </div>

          {/* Duration */}
          <div>
            <label className="block text-sm font-medium mb-1">
              Duration (e.g. 30m, 2h) *
            </label>
            <input
              type="text"
              className="w-full border px-3 py-2 rounded"
              value={duration}
              onChange={e => setDuration(e.target.value)}
              required
            />
          </div>

          {/* Extra info */}
          <div>
            <label className="block text-sm font-medium mb-1">
              Extra Location Info
            </label>
            <textarea
              className="w-full border px-3 py-2 rounded"
              rows={2}
              value={extraInfo}
              onChange={e => setExtraInfo(e.target.value)}
            />
          </div>

          {/* Description */}
          <div>
            <label className="block text-sm font-medium mb-1">
              Description *
            </label>
            <textarea
              className="w-full border px-3 py-2 rounded"
              rows={3}
              value={description}
              onChange={e => setDescription(e.target.value)}
              required
            />
          </div>

          {/* Drones */}
          <div>
            <label className="block text-sm font-medium mb-1">
              Number of Drones *
            </label>
            <input
              type="number"
              min={1}
              className="w-full border px-3 py-2 rounded"
              value={numberOfDrones}
              onChange={e => setNumberOfDrones(parseInt(e.target.value, 10))}
              required
            />
          </div>

          {/* Actions */}
          <div className="flex justify-end gap-4 pt-4">
            <button
              type="button"
              className="px-4 py-2 bg-gray-300 rounded"
              onClick={() => nav('/dashboard')}
            >
              Cancel
            </button>
            <button
              type="submit"
              disabled={loading}
              className={`px-4 py-2 bg-blue-600 text-white rounded ${
                loading ? 'opacity-70 cursor-not-allowed' : ''
              }`}
            >
              {loading ? 'Submitting...' : 'Create Request'}
            </button>
          </div>
        </form>
      </div>
  );
};

export default CreateShowRequest;