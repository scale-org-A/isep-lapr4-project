import api from './apiConfig';

// API endpoint for user management

export interface User {
  username: string;
  firstName: string;
  lastName: string;
  email: string;
  roles: string[];
  active: boolean;
  password?: string;
}

/**
 * Get all users from the system
 * @returns Promise with the list of users
 */
export const getAllUsers = async (): Promise<User[]> => {
  try {
    const response = await api.get('/users');
    console.log('Raw API response:', JSON.stringify(response.data, null, 2));
    
    // If the response is already in the expected format, return it directly
    if (response.data.length > 0 && response.data[0].username !== undefined) {
      console.log('Data already in expected format');
      return response.data;
    }
    
    return response.data.map((user: any) => {
      console.log('Processing user:', user);
      // Handle the case where user data is in the identity object
      const identity = user.identity || {};
      
      // Create a user object with fallbacks for missing properties
      const processedUser = {
        username: identity.username || user.username || 'Unknown',
        firstName: identity.firstName || user.firstName || '',
        lastName: identity.lastName || user.lastName || '',
        email: identity.email || user.email || '',
        roles: Array.isArray(identity.roles) 
          ? identity.roles.map((r: any) => typeof r === 'string' ? r : r.toString())
          : Array.isArray(user.roles)
            ? user.roles.map((r: any) => typeof r === 'string' ? r : r.toString())
            : [],
        active: user.active !== undefined ? user.active : true
      };
      
      console.log('Processed user:', processedUser);
      return processedUser;
    });
  } catch (error) {
    console.error('Error fetching users:', error);
    throw error;
  }
};

/**
 * Get a specific user by username
 * @param username The username to lookup
 * @returns Promise with the user data
 */
export const getUserByUsername = async (username: string): Promise<User> => {
  try {
    const response = await api.get(`/users/${username}`);
    return response.data;
  } catch (error) {
    console.error(`Error fetching user ${username}:`, error);
    throw error;
  }
};

/**
 * Get all available roles for users
 * @returns Promise with the list of role names
 */
export const getRoles = async (): Promise<string[]> => {
  try {
    const response = await api.get('/users/roles');
    return response.data;
  } catch (error) {
    console.error('Error fetching roles:', error);
    throw error;
  }
};

/**
 * Create a new user
 * @param user The user data to create
 * @returns Promise with the created user
 */
export const createUser = async (user: User): Promise<User> => {
  try {
    const response = await api.post('/users', user);
    const createdUser = response.data;
    return {
      username: createdUser.username?.username || createdUser.username,
      firstName: createdUser.name?.firstName || '',
      lastName: createdUser.name?.lastName || '',
      email: createdUser.email?.email || createdUser.email,
      roles: Array.isArray(createdUser.roles) 
        ? createdUser.roles.map((r: any) => typeof r === 'string' ? r : r.toString())
        : [],
      active: createdUser.active !== undefined ? createdUser.active : true
    };
  } catch (error) {
    console.error('Error creating user:', error);
    throw error;
  }
};

/**
 * Get all active users
 * @returns Promise with the list of active users
 */
export const getActiveUsers = async (): Promise<User[]> => {
  try {
    const response = await api.get('/users/active');
    return response.data;
  } catch (error) {
    console.error('Error fetching active users:', error);
    throw error;
  }
};

/**
 * Deactivate a user
 * @param username The username of the user to deactivate
 * @returns Promise with the updated user data
 */
export const deactivateUser = async (username: string): Promise<User> => {
  try {
    const response = await api.put(`/users/deactivate/${username}`);
    const updatedUser = response.data;
    return {
      username: updatedUser.username?.username || updatedUser.username,
      firstName: updatedUser.name?.firstName || '',
      lastName: updatedUser.name?.lastName || '',
      email: updatedUser.email?.email || updatedUser.email,
      roles: Array.isArray(updatedUser.roles) 
        ? updatedUser.roles.map((r: any) => typeof r === 'string' ? r : r.toString())
        : [],
      active: false
    };
  } catch (error) {
    console.error(`Error deactivating user ${username}:`, error);
    throw error;
  }
};

/**
 * Get all deactivated users
 * @returns Promise with the list of deactivated users
 */
export const getDeactivatedUsers = async (): Promise<User[]> => {
  try {
    const response = await api.get('/users/inactive');
    return response.data;
  } catch (error) {
    console.error('Error fetching inactive users:', error);
    throw error;
  }
};

/**
 * Activate a user
 * @param username The username of the user to activate
 * @returns Promise with the updated user data
 */
export const activateUser = async (username: string): Promise<User> => {
  try {
    const response = await api.put(`/users/activate/${username}`);
    const updatedUser = response.data;
    return {
      username: updatedUser.username?.username || updatedUser.username,
      firstName: updatedUser.name?.firstName || '',
      lastName: updatedUser.name?.lastName || '',
      email: updatedUser.email?.email || updatedUser.email,
      roles: Array.isArray(updatedUser.roles) 
        ? updatedUser.roles.map((r: any) => typeof r === 'string' ? r : r.toString())
        : [],
      active: true
    };
  } catch (error) {
    console.error(`Error activating user ${username}:`, error);
    throw error;
  }
}; 