const fs = require('fs');
const path = require('path');

// Define the components to create
const components = [
  // CRM Collaborator components
  { 
    folder: 'crm-collaborator',
    components: [
      'EditCustomerRepresentative',
      'DisableCustomerRepresentative',
      'SearchFigureCatalog',
      'EditShowRequest',
      'CreateShowRequest',
      'ListPublicFigures',
      'CreateShowProposal',
      'AddVideoToProposal',
      'AddFigureToProposal',
      'SendProposal'
    ]
  },
  // CRM Manager components
  {
    folder: 'crm-manager',
    components: [
      'DecommissionFigure',
      'GenerateValidateDocument'
    ]
  },
  // Drone Technician components
  {
    folder: 'drone-tech',
    components: [
      'RegisterProgrammingLanguage',
      'ValidateProgrammingLanguage',
      'AddMaintenanceType',
      'ListMaintenanceTypes',
      'EditMaintenanceType',
      'MaintenanceHistory',
      'AddMaintenanceRecord',
      'RegisterUsageTime',
      'PreventiveMaintenance'
    ]
  }
];

// Template for component files
const getComponentTemplate = (componentName) => `import React from 'react';
import DashboardLayout from '../layouts/DashboardLayout';

const ${componentName}: React.FC = () => {
  return (
    <DashboardLayout>
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">${componentName.replace(/([A-Z])/g, ' $1').trim()}</h1>
        <div className="bg-white p-6 rounded-lg shadow-md">
          <p className="text-gray-500 mb-4">This is a placeholder for the ${componentName.replace(/([A-Z])/g, ' $1').trim()} functionality.</p>
          
          {/* Form will be implemented here */}
          <div className="mt-4 p-4 bg-blue-50 border border-blue-200 rounded">
            <p className="text-blue-700">
              This component needs to be implemented based on the requirements.
            </p>
          </div>
        </div>
      </div>
    </DashboardLayout>
  );
};

export default ${componentName};`;

// Create the components
components.forEach(({ folder, components }) => {
  const folderPath = path.join(__dirname, folder);
  
  // Ensure folder exists
  if (!fs.existsSync(folderPath)) {
    fs.mkdirSync(folderPath, { recursive: true });
  }
  
  // Create each component file
  components.forEach(componentName => {
    const filePath = path.join(folderPath, `${componentName}.tsx`);
    
    // Skip if file already exists
    if (fs.existsSync(filePath)) {
      console.log(`File already exists: ${filePath}`);
      return;
    }
    
    // Write the component file
    fs.writeFileSync(filePath, getComponentTemplate(componentName));
    console.log(`Created: ${filePath}`);
  });
});

console.log('All placeholder components have been created!');
