import React, { useState } from 'react';
import { Link, useLocation } from 'react-router-dom';
import { useAuth } from '../../contexts/AuthContext';

const Sidebar: React.FC = () => {
  const { user, logout } = useAuth();
  const location = useLocation();
  const [isCollapsed, setIsCollapsed] = useState(false);

  if (!user) return null;

  const { roles } = user;
  console.log('🧩 [Sidebar] user.roles →', roles);
  
  const isActive = (path: string) => location.pathname === path;

  return (
    <div
      className={`
        bg-blue-600 text-white
        ${isCollapsed ? 'w-20' : 'w-64'}
        min-h-screen p-4 transition-all duration-300 border-r border-blue-200
      `}
    >
      <div className="flex items-center justify-between mb-10">
        <h1 className={`font-bold text-white ${isCollapsed ? 'text-xl' : 'text-2xl'}`}>
          {isCollapsed ? 'SD' : 'ShoDrone'}
        </h1>
        <button
          onClick={() => setIsCollapsed(!isCollapsed)}
          className="text-blue-200 hover:text-white focus:outline-none"
        >
          {isCollapsed ? '→' : '←'}
        </button>
      </div>

      <nav>
        <ul className="space-y-2">
          {/* Dashboard always available */}
          <li>
            <Link
              to="/dashboard"
              className={`
                flex items-center py-3 px-4 rounded transition-all
                ${isActive('/dashboard')
                  ? 'bg-blue-700 text-white border-l-4 border-white'
                  : 'hover:bg-blue-700/50 text-blue-50'}
              `}
            >
              <span role="img" aria-label="🏠">🏠</span>
              {!isCollapsed && <span className="ml-2">Dashboard</span>}
            </Link>
          </li>

          {/* Admin */}
          {roles.includes('ADMIN') && (
            <li className="mt-4">
              {!isCollapsed && <div className="text-blue-200 font-medium mb-2 px-4">Admin Settings</div>}
              <ul className="space-y-2">
                <li>
                  <Link
                    to="/admin/users/add"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/admin/users/add')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="➕">➕</span>
                    {!isCollapsed && <span className="ml-2">Add User</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/admin/users/list"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/admin/users/list')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="👥">👥</span>
                    {!isCollapsed && <span className="ml-2">List Users</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/admin/users/deactivate"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/admin/users/deactivate')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="❌">❌</span>
                    {!isCollapsed && <span className="ml-2">Deactivate User</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/admin/users/activate"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/admin/users/activate')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✅">✅</span>
                    {!isCollapsed && <span className="ml-2">Activate User</span>}
                  </Link>
                </li>
              </ul>
            </li>
          )}

          {/* SHOW_DESIGNER Menu */}
          {roles.includes('SHOW_DESIGNER') && (
            <li className="mt-4">
              {!isCollapsed && <div className="text-blue-200 font-medium mb-2 px-4">Show Designer</div>}
              <ul className="space-y-2">
                <li>
                  <Link
                    to="/designer/figures/create"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/designer/figures/create')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🎇">🎇</span>
                    {!isCollapsed && <span className="ml-2">Create Figure</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/designer/categories/add"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/designer/categories/add')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="➕">➕</span>
                    {!isCollapsed && <span className="ml-2">Add Figure Category</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/designer/categories/edit"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/designer/categories/edit')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✏️">✏️</span>
                    {!isCollapsed && <span className="ml-2">Edit Figure Category</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/designer/categories/list"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/designer/categories/list')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📋">📋</span>
                    {!isCollapsed && <span className="ml-2">List Categories</span>}
                  </Link>
                </li>

              </ul>
            </li>
          )}

          {/* CRM Collaborator */}
          {roles.includes('CRM_COLLABORATOR') && (
            <li className="mt-4">
              {!isCollapsed && <div className="text-blue-200 font-medium mb-2 px-4">CRM Collaborator</div>}
              <ul className="space-y-2">
                <li>
                  <Link
                    to="/crm/customers/add"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customers/add')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="👤">👤</span>
                    {!isCollapsed && <span className="ml-2">Add Customer</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/customers/list"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customers/list')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📋">📋</span>
                    {!isCollapsed && <span className="ml-2">List Customers</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/customers/deactivate"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customers/deactivate')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="❌">❌</span>
                    {!isCollapsed && <span className="ml-2">Deactivate Customer</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/customers/activate"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customers/activate')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✅">✅</span>
                    {!isCollapsed && <span className="ml-2">Activate Customer</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/customer-representatives/add"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customer-representatives/add')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="👷">👷</span>
                    {!isCollapsed && <span className="ml-2">Add Customer Representative</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/customer-representatives/list"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customer-representatives/list')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📃">📃</span>
                    {!isCollapsed && <span className="ml-2">List Representatives</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/customer-representatives/edit"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customer-representatives/edit')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✏️">✏️</span>
                    {!isCollapsed && <span className="ml-2">Edit Representative</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/customer-representatives/disable"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/customer-representatives/disable')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🚫">🚫</span>
                    {!isCollapsed && <span className="ml-2">Disable Representative</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/figures/search"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/figures/search')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🔍">🔍</span>
                    {!isCollapsed && <span className="ml-2">Search Figure Catalog</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/show-requests/edit"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/show-requests/edit')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✏️">✏️</span>
                    {!isCollapsed && <span className="ml-2">Edit Show Requests</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/show-requests/list"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/show-requests/list')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📃">📃</span>
                    {!isCollapsed && <span className="ml-2">List Show Requests</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/show-requests/create"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/show-requests/create')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🎫">🎫</span>
                    {!isCollapsed && <span className="ml-2">Create Show Request</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/figures/public"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/figures/public')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🎇">🎇</span>
                    {!isCollapsed && <span className="ml-2">List Public Figures</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/show-proposals/create"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/show-proposals/create')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📝">📝</span>
                    {!isCollapsed && <span className="ml-2">Create Show Proposal</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/show-proposals/add-video"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/show-proposals/add-video')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🎥">🎥</span>
                    {!isCollapsed && <span className="ml-2">Add Video To Proposal</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/show-proposals/add-figure"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/show-proposals/add-figure')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🎇">🎇</span>
                    {!isCollapsed && <span className="ml-2">Add Figure To Proposal</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/crm/show-proposals/send"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/crm/show-proposals/send')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📩">📩</span>
                    {!isCollapsed && <span className="ml-2">Send Proposal</span>}
                  </Link>
                </li>
              </ul>
            </li>
          )}

          {/* CRM Manager */}
          {roles.includes('CRM_MANAGER') && (
            <li className="mt-4">
              {!isCollapsed && <div className="text-blue-200 font-medium mb-2 px-4">CRM Manager</div>}
              <ul className="space-y-2">
                <li>
                  <Link
                    to="/manager/figures/decommission"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/manager/figures/decommission')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🚫">🚫</span>
                    {!isCollapsed && <span className="ml-2">Decommission Figure</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/manager/show-requests/list"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/manager/show-requests/list')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📃">📃</span>
                    {!isCollapsed && <span className="ml-2">List Show Requests</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/manager/show-proposals/templates"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/manager/show-proposals/templates')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📜">📜</span>
                    {!isCollapsed && <span className="ml-2">Configure Proposal Templates</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/manager/documents/generate-validate"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/manager/documents/generate-validate')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📄">📄</span>
                    {!isCollapsed && <span className="ml-2">Generate Validate Document</span>}
                  </Link>
                </li>
              </ul>
            </li>
          )}

          {/* Drone Technician */}
          {roles.includes('DRONE_TECH') && (
            <li className="mt-4">
              <ul className="space-y-2">
                <li>
                  <Link
                    to="/drone-tech/create-drone-model"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/create-drone-model')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="+">➕</span>
                    {!isCollapsed && <span className="ml-2">Create Drone Model</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/add-drone"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/add-drone')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✈️">✈️</span>
                    {!isCollapsed && <span className="ml-2">Add Drone</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/list-drones"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/list-drones')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📋">📋</span>
                    {!isCollapsed && <span className="ml-2">List Drones</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/remove-drone"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/remove-drone')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🗑️">🗑️</span>
                    {!isCollapsed && <span className="ml-2">Remove Drone</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/programming-language/register"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/programming-language/register')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="💻">💻</span>
                    {!isCollapsed && <span className="ml-2">Register Programming Language</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/programming-language/validate"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/programming-language/validate')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✅">✅</span>
                    {!isCollapsed && <span className="ml-2">Validate Programming Language</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/maintenance/add-type"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/maintenance/add-type')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🔧">🔧</span>
                    {!isCollapsed && <span className="ml-2">Add Maintenance Type</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/maintenance/list-types"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/maintenance/list-types')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📃">📃</span>
                    {!isCollapsed && <span className="ml-2">List Maintenance Types</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/maintenance/edit-type"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/maintenance/edit-type')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="✏️">✏️</span>
                    {!isCollapsed && <span className="ml-2">Edit Maintenance Type</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/maintenance/history"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/maintenance/history')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="🗓">🗓</span>
                    {!isCollapsed && <span className="ml-2">Maintenance History</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/maintenance/add-record"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/maintenance/add-record')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="📝">📝</span>
                    {!isCollapsed && <span className="ml-2">Add Maintenance Record</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/usage/register-time"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/usage/register-time')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="⏱">⏱</span>
                    {!isCollapsed && <span className="ml-2">Register Usage Time</span>}
                  </Link>
                </li>
                <li>
                  <Link
                    to="/drone-tech/maintenance/preventive"
                    className={`
                      flex items-center py-3 px-4 rounded transition-all
                      ${isActive('/drone-tech/maintenance/preventive')
                        ? 'bg-blue-700 text-white border-l-4 border-white'
                        : 'hover:bg-blue-700/50 text-blue-50'}
                    `}
                  >
                    <span role="img" aria-label="⚠️">⚠️</span>
                    {!isCollapsed && <span className="ml-2">Preventive Maintenance</span>}
                  </Link>
                </li>
              </ul>
            </li>
          )}

          <li className="mt-auto pt-10">
            <button
              onClick={logout}
              className="w-full flex items-center text-left py-2 px-4 text-blue-100 hover:text-white transition-all"
            >
              <span role="img" aria-label="🚪">🚪</span>
              {!isCollapsed && <span className="ml-2">Logout</span>}
            </button>
          </li>
        </ul>
      </nav>
    </div>
  );
};

export default Sidebar;