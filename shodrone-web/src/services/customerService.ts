import api from './apiConfig';
import { Customer, Address } from '../types';

/**
 * Service for customer-related API calls
 */
export const customerService = {
  /**
   * Get all customers
   */
  getAllCustomers: async (): Promise<Customer[]> => {
    try {
      console.log('Fetching customers from API...');
      const response = await api.get('/customers');
      console.log('API response:', response.data);
      
      // Ensure the backend returned an array
      if (!response.data || !Array.isArray(response.data)) {
        console.error('Invalid data format received from API');
        return [];
      }

      // Normalize backend DTOs to our Customer interface
      const normalized: Customer[] = (response.data as any[]).map((c: any) => {
        const addr = c.address || {};
        return {
          id: c.id ?? c.customerId ?? c.vatNumber ?? c.vat ?? `${Date.now()}${Math.random()}`,
          name: c.name ?? c.customerName ?? '',
          vatNumber: c.vatNumber ?? c.vat ?? '',
          email: c.email ?? c.contactEmail ?? '',
          phoneNumber: c.phoneNumber ?? c.phone ?? '',
          address: {
            street: addr.street ?? c.street ?? '',
            city: addr.city ?? c.city ?? '',
            zipCode: addr.zipCode ?? c.postalCode ?? '',
            country: addr.country ?? c.country ?? '',
          },
          isActive: c.isActive ?? (typeof c.active === 'boolean' ? c.active : (c.status ? c.status === 'ACTIVE' : true)),
        } as Customer;
      });

      return normalized;
    } catch (error) {
      console.error('Error fetching customers:', error);
      // Don't use any fallback data, just return an empty array
      return [];
    }
  },

  /**
   * Get customer by VAT
   */
  getCustomerByVAT: async (vat: string): Promise<Customer> => {
    const response = await api.get(`/customers/${vat}`);
    return response.data;
  },

  /**
   * Create a new customer
   */
  createCustomer: async (customerData: {
    vat: string;
    name: string;
    email: string;
    phone: string;
    address: Address;
  }): Promise<Customer> => {
    const response = await api.post('/customers', customerData);
    return response.data;
  },

  /**
   * Create customer along with representative data, closer to backend DTO used by console app
   */
  createCustomerWithRepresentative: async (payload: {
    vat: string;
    name: string;
    email: string;
    phone: string;
    address: Address;
    customerType: string;
    representative: {
      name: string;
      email: string;
      phone: string;
      position: string;
      password: string;
      username: string;
    };
  }): Promise<Customer> => {
    const response = await api.post('/customers/register', payload);
    return response.data;
  },

  /**
   * Get available customer types (optional convenience). Falls back to default list.
   */
  getCustomerTypes: async (): Promise<string[]> => {
    try {
      const response = await api.get('/customers/types');
      if (response.data && Array.isArray(response.data)) {
        return response.data as string[];
      }
      return ['DELETED', 'INFRINGEMENT', 'CREATED', 'REGULAR', 'VIP'];
    } catch (error) {
      console.warn('Failed to fetch customer types, using defaults.');
      return ['DELETED', 'INFRINGEMENT', 'CREATED', 'REGULAR', 'VIP'];
    }
  },

  /**
   * Update customer information
   */
  updateCustomer: async (
    vat: string,
    customerData: {
      name?: string;
      email?: string;
      phone?: string;
      address?: Address;
    }
  ): Promise<void> => {
    await api.put(`/customers/${vat}`, customerData);
  }
};
