import React, { useState, useEffect } from 'react';
import { customerService } from '../../services/customerService';
import DashboardLayout from "../layouts/DashboardLayout";

const AddCustomer: React.FC = () => {

  const [name, setName] = useState('');
  const [vatNumber, setVatNumber] = useState('');
  const [email, setEmail] = useState('');
  const [phoneNumber, setPhoneNumber] = useState('');
  const [street, setStreet] = useState('');
  const [city, setCity] = useState('');
  const [zipCode, setZipCode] = useState('');
  const [country, setCountry] = useState('');
  const [loading, setLoading] = useState(false);
  // Customer type information
  const [customerTypes, setCustomerTypes] = useState<string[]>(['DELETED', 'INFRINGEMENT', 'CREATED', 'REGULAR', 'VIP']);
  const [customerType, setCustomerType] = useState<string>('CREATED');

  // Representative information
  const [repName, setRepName] = useState('');
  const [repEmail, setRepEmail] = useState('');
  const [repPhone, setRepPhone] = useState('');
  const [repPosition, setRepPosition] = useState('');
  const [repPassword, setRepPassword] = useState('');
  const [repUsername, setRepUsername] = useState('');
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  // Load customer types on mount if available
  useEffect(() => {
    if ((customerService as any).getCustomerTypes) {
      (customerService as any).getCustomerTypes()
        .then((types: string[]) => {
          if (types && types.length > 0) setCustomerTypes(types);
        })
        .catch(() => {/* ignore */});
    }
  }, []);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    setSuccess(null);

    try {
      if (!name || !vatNumber || !email || !phoneNumber || !street || !city || !zipCode || !country || !repName || !repEmail || !repPhone || !repPosition || !repPassword || !repUsername) {
        throw new Error('Please fill all required fields (customer and representative).');
      }

      await customerService.createCustomerWithRepresentative({
        name,
        vat: vatNumber,
        email,
        phone: phoneNumber,
        address: {
          street,
          city,
          zipCode,
          country
        },
        customerType,
        representative: {
          name: repName,
          email: repEmail,
          phone: repPhone,
          position: repPosition,
          password: repPassword,
          username: repUsername
        }
      });

      setSuccess('Customer added successfully!');
      // Reset form
      setName('');
      setVatNumber('');
      setEmail('');
      setPhoneNumber('');
      setStreet('');
      setCity('');
      setZipCode('');
      setCountry('');
      setCustomerType('CREATED');
      setRepName('');
      setRepEmail('');
      setRepPhone('');
      setRepPosition('');
      setRepPassword('');
      setRepUsername('');
    } catch (err: any) {
      setError(err.message || 'Failed to add customer. Please try again.');
      console.error('Error adding customer:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
      <DashboardLayout>
    <div className="container mx-auto p-6 max-w-3xl">
      <h1 className="text-3xl font-bold mb-6">Add New Customer</h1>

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

      <form onSubmit={handleSubmit} className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="name">
            Company Name *
          </label>
          <input
            className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
            id="name"
            type="text"
            placeholder="Enter company name"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />
        </div>

        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="vatNumber">
            VAT Number *
          </label>
          <input
            className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
            id="vatNumber"
            type="text"
            placeholder="Enter VAT number"
            value={vatNumber}
            onChange={(e) => setVatNumber(e.target.value)}
            required
          />
        </div>

        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="email">
            Email *
          </label>
          <input
            className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
            id="email"
            type="email"
            placeholder="Enter email address"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />
        </div>

        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="phoneNumber">
            Phone Number *
          </label>
          <input
            className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
            id="phoneNumber"
            type="tel"
            placeholder="Enter phone number"
            value={phoneNumber}
            onChange={(e) => setPhoneNumber(e.target.value)}
            required
          />
        </div>

        <div className="mb-4">
          <h3 className="text-lg font-semibold mb-2">Address</h3>
          <div className="mb-2">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="street">
              Street *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="street"
              type="text"
              placeholder="Enter street address"
              value={street}
              onChange={(e) => setStreet(e.target.value)}
              required
            />
          </div>
          <div className="mb-2">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="city">
              City *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="city"
              type="text"
              placeholder="Enter city"
              value={city}
              onChange={(e) => setCity(e.target.value)}
              required
            />
          </div>
          <div className="mb-2">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="zipCode">
              Zip Code *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="zipCode"
              type="text"
              placeholder="Enter zip code"
              value={zipCode}
              onChange={(e) => setZipCode(e.target.value)}
              required
            />
          </div>
          <div className="mb-2">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="country">
              Country *
            </label>
            <input
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="country"
              type="text"
              placeholder="Enter country"
              value={country}
              onChange={(e) => setCountry(e.target.value)}
              required
            />
          </div>
        </div>

        {/* Customer Type Selection */}
        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="customerType">
            Customer Type *
          </label>
          <select
            id="customerType"
            value={customerType}
            onChange={(e) => setCustomerType(e.target.value)}
            className="shadow border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
          >
            {customerTypes.map((type) => (
              <option key={type} value={type}>{type}</option>
            ))}
          </select>
        </div>

        {/* Representative Information */}
        <div className="mb-6">
          <h3 className="text-lg font-semibold mb-2">Customer Representative Information</h3>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="repName">
              Name *
            </label>
            <input
              id="repName"
              type="text"
              placeholder="Enter representative name"
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              value={repName}
              onChange={(e) => setRepName(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="repEmail">
              Email *
            </label>
            <input
              id="repEmail"
              type="email"
              placeholder="Enter representative email"
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              value={repEmail}
              onChange={(e) => setRepEmail(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="repPhone">
              Phone Number *
            </label>
            <input
              id="repPhone"
              type="tel"
              placeholder="Enter representative phone number"
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              value={repPhone}
              onChange={(e) => setRepPhone(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="repPosition">
              Position *
            </label>
            <input
              id="repPosition"
              type="text"
              placeholder="Enter position"
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              value={repPosition}
              onChange={(e) => setRepPosition(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="repUsername">
              Username *
            </label>
            <input
              id="repUsername"
              type="text"
              placeholder="Enter username"
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              value={repUsername}
              onChange={(e) => setRepUsername(e.target.value)}
              required
            />
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="repPassword">
              Password *
            </label>
            <input
              id="repPassword"
              type="password"
              placeholder="Enter password"
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              value={repPassword}
              onChange={(e) => setRepPassword(e.target.value)}
              required
            />
          </div>
        </div>

        <div className="flex items-center justify-between">
          <button
            className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
            type="submit"
            disabled={loading}
          >
            {loading ? 'Adding...' : 'Add Customer'}
          </button>
        </div>
      </form>
    </div>
      </DashboardLayout>
  );
};

export default AddCustomer;
