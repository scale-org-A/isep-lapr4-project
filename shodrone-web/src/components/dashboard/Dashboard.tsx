import React from 'react';
import { useAuth } from '../../contexts/AuthContext';
import DashboardLayout from '../layouts/DashboardLayout';
import { Link } from 'react-router-dom';
// IMPORT CORRETO: aponte para src/index.ts, onde Role foi definido
import { Role } from '../../types/index';

const Dashboard: React.FC = () => {
  const { user } = useAuth();

  if (!user) {
    return <div>Loading...</div>;
  }

  // hasRole agora recebe exatamente um literal do tipo Role
  const hasRole = (roleName: Role) => {
    return user.roles.includes(roleName);
  };

  // Conteúdo específico para cada função, na ordem de prioridade
  const getDashboardContent = () => {
    if (hasRole('ADMIN')) {
      return (
        <div className="bg-blue-50 border border-blue-200 p-4 rounded-lg">
          <h3 className="text-lg font-medium text-blue-800 mb-2">Admin Dashboard</h3>
          <p className="text-blue-600 mb-4">
            Welcome to the admin dashboard. Here you can manage users and system settings.
          </p>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <Link
              to="/admin/users"
              className="block bg-white p-4 rounded shadow border-l-4 border-blue-500 hover:bg-blue-50 transition duration-300"
            >
              <h4 className="font-bold text-gray-700">User Management</h4>
              <p className="text-sm text-gray-600">Add, edit, or deactivate system users</p>
            </Link>
            <div className="bg-white p-4 rounded shadow border-l-4 border-blue-500">
              <h4 className="font-bold text-gray-700">System Settings</h4>
              <p className="text-sm text-gray-600">Configure application settings</p>
            </div>
          </div>
        </div>
      );
    }

    if (hasRole('CRM_COLLABORATOR')) {
      return (
        <div className="bg-yellow-50 border border-yellow-200 p-4 rounded-lg">
          <h3 className="text-lg font-medium text-yellow-800 mb-2">CRM Collaborator Dashboard</h3>
          <p className="text-yellow-600 mb-4">Manage customer relationships and show requests.</p>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="bg-white p-4 rounded shadow border-l-4 border-yellow-500">
              <h4 className="font-bold text-gray-700">Customer Management</h4>
              <p className="text-sm text-gray-600">Add and manage customer information</p>
            </div>
            <div className="bg-white p-4 rounded shadow border-l-4 border-yellow-500">
              <h4 className="font-bold text-gray-700">Show Requests</h4>
              <p className="text-sm text-gray-600">Create and manage show requests</p>
            </div>
          </div>
        </div>
      );
    }


    if (hasRole('DRONE_TECH')) {
      return (
        <div className="bg-green-50 border border-green-200 p-4 rounded-lg">
          <h3 className="text-lg font-medium text-green-800 mb-2">Drone Technician Dashboard</h3>
          <p className="text-green-600 mb-4">Manage drone models and inventory.</p>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <Link
              to="/drone-tech/create-drone-model"
              className="block bg-white p-4 rounded shadow border-l-4 border-green-500 hover:bg-green-50 transition duration-300"
            >
              <h4 className="font-bold text-gray-700">Create Drone Model</h4>
              <p className="text-sm text-gray-600">Add new drone models to the system</p>
            </Link>
            <Link
              to="/drone-tech/add-drone"
              className="block bg-white p-4 rounded shadow border-l-4 border-green-500 hover:bg-green-50 transition duration-300"
            >
              <h4 className="font-bold text-gray-700">Add Drone</h4>
              <p className="text-sm text-gray-600">Add new drones to the inventory</p>
            </Link>
            <Link
              to="/drone-tech/list-drones"
              className="block bg-white p-4 rounded shadow border-l-4 border-green-500 hover:bg-green-50 transition duration-300"
            >
              <h4 className="font-bold text-gray-700">List Drones</h4>
              <p className="text-sm text-gray-600">View all drones in the inventory</p>
            </Link>
            <Link
              to="/drone-tech/remove-drone"
              className="block bg-white p-4 rounded shadow border-l-4 border-green-500 hover:bg-green-50 transition duration-300"
            >
              <h4 className="font-bold text-gray-700">Remove Drone</h4>
              <p className="text-sm text-gray-600">Remove drones from the inventory</p>
            </Link>
          </div>
        </div>
      );
    }

    if (hasRole('SHOW_DESIGNER')) {
      return (
        <div className="bg-yellow-50 border border-yellow-200 p-4 rounded-lg">
          <h3 className="text-lg font-medium text-yellow-800 mb-2">Show Designer Dashboard</h3>
          <p className="text-yellow-600 mb-4">
            Create and manage drone show figures and categories.
          </p>
          <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
            <div className="bg-white p-4 rounded shadow border-l-4 border-yellow-500">
              <h4 className="font-bold text-gray-700">Figures</h4>
              <p className="text-sm text-gray-600">Create and manage drone figures</p>
            </div>
            <div className="bg-white p-4 rounded shadow border-l-4 border-yellow-500">
              <h4 className="font-bold text-gray-700">Figure Categories</h4>
              <p className="text-sm text-gray-600">Manage figure categories</p>
            </div>
          </div>
        </div>
      );
    }

    return (
      <div className="bg-gray-50 border border-gray-200 p-4 rounded-lg">
        <h3 className="text-lg font-medium text-gray-800 mb-2">Welcome to ShoDrone</h3>
        <p className="text-gray-600">
          Please contact your administrator if you need access to specific features.
        </p>
      </div>
    );
  };

  return (
    <DashboardLayout>
      <div>
        <h1 className="text-3xl font-bold mb-6">Dashboard</h1>

        <div className="bg-white shadow overflow-hidden sm:rounded-lg mb-6">
          <div className="px-4 py-5 sm:px-6">
            <h3 className="text-lg leading-6 font-medium text-gray-900">User Information</h3>
            <p className="mt-1 max-w-2xl text-sm text-gray-500">Personal details and roles</p>
          </div>
          <div className="border-t border-gray-200">
            <dl>
              <div className="bg-gray-50 px-4 py-5 sm:grid sm:grid-cols-3 sm:gap-4 sm:px-6">
                <dt className="text-sm font-medium text-gray-500">Username</dt>
                <dd className="mt-1 text-sm text-gray-900 sm:mt-0 sm:col-span-2">{user.username}</dd>
              </div>
              <div className="bg-white px-4 py-5 sm:grid sm:grid-cols-3 sm:gap-4 sm:px-6">
                <dt className="text-sm font-medium text-gray-500">Email address</dt>
                <dd className="mt-1 text-sm text-gray-900 sm:mt-0 sm:col-span-2">{user.email}</dd>
              </div>
              <div className="bg-gray-50 px-4 py-5 sm:grid sm:grid-cols-3 sm:gap-4 sm:px-6">
                <dt className="text-sm font-medium text-gray-500">Roles</dt>
                <dd className="mt-1 text-sm text-gray-900 sm:mt-0 sm:col-span-2">
                  {user.roles.map((r) => (
                    <span
                      key={r}
                      className="px-2 inline-flex text-xs leading-5 font-semibold rounded-full bg-green-100 text-green-800 mr-1"
                    >
                      {r}
                    </span>
                  ))}
                </dd>
              </div>
            </dl>
          </div>
        </div>

        {/* Conteúdo específico para cada role */}
        {getDashboardContent()}
      </div>
    </DashboardLayout>
  );
};

export default Dashboard;
