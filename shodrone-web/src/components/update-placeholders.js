const fs = require('fs');
const path = require('path');

// Define the component template
const getComponentTemplate = (componentName, folderName) => {
  // Convert component name from PascalCase to Title Case with spaces
  const displayName = componentName.replace(/([A-Z])/g, ' $1').trim();
  
  return `import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';

const ${componentName}: React.FC = () => {
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);

  // Add any component-specific state and effects here

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    
    try {
      // Replace with actual API call when implementing
      // await api.someFunction();
      console.log('Form submitted');
      // Show success message or redirect
    } catch (err) {
      setError('An error occurred. Please try again.');
      console.error('Error:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <DashboardLayout>
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">${displayName}</h1>
        <div className="bg-white p-6 rounded-lg shadow-md">
          {error && (
            <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
              {error}
            </div>
          )}
          
          <p className="text-gray-500 mb-4">This page will allow users to ${displayName.toLowerCase()}.</p>
          
          <form className="space-y-4" onSubmit={handleSubmit}>
            {/* Form fields will be added here based on requirements */}
            
            <div className="pt-4">
              <button
                type="submit"
                disabled={loading}
                className={\`px-4 py-2 bg-blue-600 text-white rounded-md hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 \${loading ? 'opacity-70 cursor-not-allowed' : ''}\`}
              >
                {loading ? 'Processing...' : 'Submit'}
              </button>
            </div>
          </form>
        </div>
      </div>
    </DashboardLayout>
  );
};

export default ${componentName};`;
};

// Define the list component template
const getListComponentTemplate = (componentName, itemName) => {
  // Convert component name from PascalCase to Title Case with spaces
  const displayName = componentName.replace(/([A-Z])/g, ' $1').trim();
  
  return `import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';

interface ${itemName} {
  id: string;
  name: string;
  // Add other properties as needed
}

const ${componentName}: React.FC = () => {
  const [items, setItems] = useState<${itemName}[]>([]);
  const [loading, setLoading] = useState<boolean>(true);
  const [error, setError] = useState<string | null>(null);
  const [searchTerm, setSearchTerm] = useState<string>('');

  useEffect(() => {
    const fetchItems = async () => {
      setLoading(true);
      try {
        // Replace with actual API call
        // const response = await api.getItems();
        // setItems(response.data);
        setError(null);
      } catch (err) {
        setError('Failed to load data. Please try again.');
        console.error('Error fetching data:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchItems();
  }, []);

  const filteredItems = items.filter(item => 
    item.name.toLowerCase().includes(searchTerm.toLowerCase())
  );

  return (
    <DashboardLayout>
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">${displayName}</h1>
        
        {error && (
          <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
            {error}
          </div>
        )}
        
        <div className="mb-6">
          <input
            type="text"
            placeholder="Search..."
            className="px-4 py-2 border border-gray-300 rounded-md w-full md:w-1/3"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
        
        <div className="bg-white rounded-lg shadow overflow-hidden">
          {loading ? (
            <div className="p-4 text-center text-gray-500">Loading...</div>
          ) : (
            <table className="min-w-full divide-y divide-gray-200">
              <thead className="bg-gray-50">
                <tr>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Name</th>
                  <th className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Actions</th>
                </tr>
              </thead>
              <tbody className="bg-white divide-y divide-gray-200">
                {filteredItems.length > 0 ? (
                  filteredItems.map(item => (
                    <tr key={item.id}>
                      <td className="px-6 py-4 whitespace-nowrap">{item.name}</td>
                      <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                        <button 
                          className="text-indigo-600 hover:text-indigo-900 mr-4"
                        >
                          Edit
                        </button>
                      </td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan={2} className="px-6 py-4 text-center text-gray-500">
                      No items found
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          )}
        </div>
      </div>
    </DashboardLayout>
  );
};

export default ${componentName};`;
};

// Define components to update
const componentsToUpdate = [
  // CRM Manager components
  {
    folder: 'crm-manager',
    components: [
      { name: 'DecommissionFigure', type: 'form' },
      { name: 'GenerateValidateDocument', type: 'form' }
    ]
  },
  // Drone Technician components
  {
    folder: 'drone-tech',
    components: [
      { name: 'RegisterProgrammingLanguage', type: 'form' },
      { name: 'ValidateProgrammingLanguage', type: 'form' },
      { name: 'AddMaintenanceType', type: 'form' },
      { name: 'ListMaintenanceTypes', type: 'list', itemName: 'MaintenanceType' },
      { name: 'EditMaintenanceType', type: 'form' },
      { name: 'MaintenanceHistory', type: 'list', itemName: 'MaintenanceRecord' },
      { name: 'AddMaintenanceRecord', type: 'form' },
      { name: 'RegisterUsageTime', type: 'form' },
      { name: 'PreventiveMaintenance', type: 'form' }
    ]
  },
  // Show Designer components
  {
    folder: 'show-designer',
    components: [
      { name: 'ToggleCategoryActivation', type: 'list', itemName: 'Category' }
    ]
  },
  // CRM Collaborator components
  {
    folder: 'crm-collaborator',
    components: [
      { name: 'EditCustomerRepresentative', type: 'form' },
      { name: 'DisableCustomerRepresentative', type: 'form' },
      { name: 'SearchFigureCatalog', type: 'list', itemName: 'Figure' },
      { name: 'EditShowRequest', type: 'form' },
      { name: 'CreateShowRequest', type: 'form' },
      { name: 'ListPublicFigures', type: 'list', itemName: 'Figure' },
      { name: 'CreateShowProposal', type: 'form' },
      { name: 'AddVideoToProposal', type: 'form' },
      { name: 'AddFigureToProposal', type: 'form' },
      { name: 'SendProposal', type: 'form' }
    ]
  }
];

// Update the components
componentsToUpdate.forEach(({ folder, components }) => {
  components.forEach(({ name, type, itemName }) => {
    const filePath = path.join(__dirname, folder, `${name}.tsx`);
    
    // Skip if file doesn't exist
    if (!fs.existsSync(filePath)) {
      console.log(`File doesn't exist: ${filePath}`);
      return;
    }
    
    // Generate the appropriate template
    const template = type === 'list' 
      ? getListComponentTemplate(name, itemName) 
      : getComponentTemplate(name, folder);
    
    // Write the updated component file
    fs.writeFileSync(filePath, template);
    console.log(`Updated: ${filePath}`);
  });
});

console.log('All placeholder components have been updated!');
