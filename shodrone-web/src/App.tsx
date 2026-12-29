import React, { useEffect } from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { AuthProvider, useAuth } from './contexts/AuthContext';
import { authService } from './services/authService';
import Login from './components/auth/Login';
import Dashboard from './components/dashboard/Dashboard';
import DashboardLayout from './components/layouts/DashboardLayout';
import TestApiConnection from './components/TestApiConnection';

import ProtectedRoute from './components/ProtectedRoute';

// Admin
import UserManagement from './components/admin/UserManagement';

// Drone Tech
import CreateDroneModel from './components/drone-tech/CreateDroneModel';
import AddDrone from './components/drone-tech/AddDrone';
import ListDrones from './components/drone-tech/ListDrones';
import RemoveDrone from './components/drone-tech/RemoveDrone';
import RegisterProgrammingLanguage from './components/drone-tech/RegisterProgrammingLanguage';
import ValidateProgrammingLanguage from './components/drone-tech/ValidateProgrammingLanguage';
import AddMaintenanceType from './components/drone-tech/AddMaintenanceType';
import ListMaintenanceTypes from './components/drone-tech/ListMaintenanceTypes';
import EditMaintenanceType from './components/drone-tech/EditMaintenanceType';
import MaintenanceHistory from './components/drone-tech/MaintenanceHistory';
import AddMaintenanceRecord from './components/drone-tech/AddMaintenanceRecord';
import RegisterUsageTime from './components/drone-tech/RegisterUsageTime';
import PreventiveMaintenance from './components/drone-tech/PreventiveMaintenance';

// Show Designer
import CreateFigure from './components/show-designer/CreateFigure';
import AddFigureCategory from './components/show-designer/AddFigureCategory';
import EditFigureCategory from './components/show-designer/EditFigureCategory';
import ListFigureCategories from './components/show-designer/ListFigureCategories';
import ToggleCategoryActivation from './components/show-designer/ToggleCategoryActivation';

// CRM Collaborator
import AddCustomer from './components/crm-collaborator/AddCustomer';
import ListCustomers from './components/crm-collaborator/ListCustomers';
import DeactivateCustomer from './components/crm-collaborator/DeactivateCustomer';
import ActivateCustomer from './components/crm-collaborator/ActivateCustomer';
import AddCustomerRepresentative from './components/crm-collaborator/AddCustomerRepresentative';
import ListCustomerRepresentatives from './components/crm-collaborator/ListCustomerRepresentatives';
import EditCustomerRepresentative from './components/crm-collaborator/EditCustomerRepresentative';
import DisableCustomerRepresentative from './components/crm-collaborator/DisableCustomerRepresentative';
import SearchFigureCatalog from './components/crm-collaborator/SearchFigureCatalog';
import EditShowRequest from './components/crm-collaborator/EditShowRequest';
import CreateShowRequest from './components/crm-collaborator/CreateShowRequest';
import ListPublicFigures from './components/crm-collaborator/ListPublicFigures';
import CreateShowProposal from './components/crm-collaborator/CreateShowProposal';
import AddVideoToProposal from './components/crm-collaborator/AddVideoToProposal';
import AddFigureToProposal from './components/crm-collaborator/AddFigureToProposal';
import SendProposal from './components/crm-collaborator/SendProposal';
import ViewShowProposals from './components/proposals/ViewShowProposals';
import TestShowProposals from './components/proposals/TestShowProposals';

// CRM Manager
import DecommissionFigure from './components/crm-manager/DecommissionFigure';
import ListShowRequests from './components/crm-manager/ListShowRequests';
import ConfigureShowProposalTemplates from './components/crm-manager/ConfigureShowProposalTemplates';
import GenerateValidateDocument from './components/crm-manager/GenerateValidateDocument';

const AppRoutes: React.FC = () => {
  const { isAuthenticated } = useAuth();

  return (
    <Routes>
      {/* Public route */}
      <Route
        path="/login"
        element={isAuthenticated ? <Navigate to="/dashboard" replace /> : <Login />}
      />

      {/* Dashboard */}
      <Route
        path="/dashboard"
        element={
          <ProtectedRoute>
            <Dashboard />
          </ProtectedRoute>
        }
      />

      {/* Admin */}
      <Route
        path="/admin/users"
        element={
          <ProtectedRoute requiredRoles={['ADMIN']}>
            <DashboardLayout>
              <UserManagement />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />

      {/* CRM Collaborator */}
      <Route
        path="/crm/customers/add"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <AddCustomer />
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/customers/list"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <ListCustomers />
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/customers/deactivate"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DeactivateCustomer />
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/customers/activate"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <ActivateCustomer />
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/customer-representatives/add"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <AddCustomerRepresentative />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/customer-representatives/list"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <ListCustomerRepresentatives />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/customer-representatives/edit"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <EditCustomerRepresentative />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/customer-representatives/disable"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <DisableCustomerRepresentative />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/figures/search"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <SearchFigureCatalog />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/figures/public"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <ListPublicFigures />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/show-requests/create"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <CreateShowRequest />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/show-requests/edit"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <EditShowRequest />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/show-proposals/create"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <CreateShowProposal />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/show-proposals/add-video"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <AddVideoToProposal />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/show-proposals/add-figure"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <AddFigureToProposal />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/crm/show-proposals/send"
        element={
          <ProtectedRoute requiredRoles={['CRM_COLLABORATOR', 'ADMIN']}>
            <DashboardLayout>
              <SendProposal />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/proposals"
        element={
          <ProtectedRoute>
            <ViewShowProposals />
          </ProtectedRoute>
        }
      />
      <Route
        path="/test-proposals"
        element={
          <ProtectedRoute>
            <TestShowProposals />
          </ProtectedRoute>
        }
      />

      {/* Show Designer */}
      <Route
        path="/designer/figures/create"
        element={
          <ProtectedRoute requiredRoles={['SHOW_DESIGNER', 'ADMIN']}>
            <DashboardLayout>
              <CreateFigure />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/designer/categories/add"
        element={
          <ProtectedRoute requiredRoles={['SHOW_DESIGNER', 'ADMIN']}>
            <AddFigureCategory />
          </ProtectedRoute>
        }
      /> 
      <Route
        path="/designer/categories/edit"
        element={
          <ProtectedRoute requiredRoles={['SHOW_DESIGNER', 'ADMIN']}>
            <EditFigureCategory />
          </ProtectedRoute>
        }
      /> 
      <Route
        path="/designer/categories/list"
        element={
          <ProtectedRoute requiredRoles={['SHOW_DESIGNER', 'ADMIN']}>
            <ListFigureCategories />
          </ProtectedRoute>
        }
      />
      

      {/* Drone Technician */}
      <Route
        path="/drone-tech/create-drone-model"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <CreateDroneModel />
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/add-drone"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <AddDrone />
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/list-drones"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <ListDrones />
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/remove-drone"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <RemoveDrone />
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/programming-language/register"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <RegisterProgrammingLanguage />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/programming-language/validate"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <ValidateProgrammingLanguage />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/maintenance/add-type"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <AddMaintenanceType />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/maintenance/list-types"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <ListMaintenanceTypes />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/maintenance/edit-type"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <EditMaintenanceType />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/maintenance/history"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <MaintenanceHistory />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/maintenance/add-record"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <AddMaintenanceRecord />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/usage/register-time"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <RegisterUsageTime />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/drone-tech/maintenance/preventive"
        element={
          <ProtectedRoute requiredRoles={['DRONE_TECH', 'ADMIN']}>
            <DashboardLayout>
              <PreventiveMaintenance />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />

      {/* CRM Manager */}
      <Route
        path="/manager/figures/decommission"
        element={
          <ProtectedRoute requiredRoles={['CRM_MANAGER', 'ADMIN']}>
            <DashboardLayout>
              <DecommissionFigure />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />
      <Route
        path="/manager/show-requests/list"
        element={
          <ProtectedRoute requiredRoles={['CRM_MANAGER', 'ADMIN']}>
            <ListShowRequests />
          </ProtectedRoute>
        }
      />
      <Route
        path="/manager/show-proposals/templates"
        element={
          <ProtectedRoute requiredRoles={['CRM_MANAGER', 'ADMIN']}>
            <ConfigureShowProposalTemplates />
          </ProtectedRoute>
        }
      />
      <Route
        path="/manager/documents/generate-validate"
        element={
          <ProtectedRoute requiredRoles={['CRM_MANAGER', 'ADMIN']}>
            <DashboardLayout>
              <GenerateValidateDocument />
            </DashboardLayout>
          </ProtectedRoute>
        }
      />

      {/* Default & catch-all */}
      <Route
        path="/"
        element={
          isAuthenticated ? <Navigate to="/dashboard" replace /> : <Navigate to="/login" replace />
        }
      />
      <Route
        path="*"
        element={
          isAuthenticated ? <Navigate to="/dashboard" replace /> : <Navigate to="/login" replace />
        }
      />
    </Routes>
  );
};

const App: React.FC = () => {
  useEffect(() => {
    authService.setupAuth();
  }, []);

  return (
    <AuthProvider>
      <Router>
        <div className="min-h-screen bg-gray-100">
          <AppRoutes />
        </div>
      </Router>
    </AuthProvider>
  );
};

export default App;