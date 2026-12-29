import React, { useState, useEffect } from 'react';
import DashboardLayout from "../layouts/DashboardLayout";
import { Template, TemplateField } from '../../types';
import { templateService } from '../../services/templateService';

const ConfigureShowProposalTemplates: React.FC = () => {
  const [templates, setTemplates] = useState<Template[]>([]);
  const [loading, setLoading] = useState<boolean>(false);
  
  const [selectedTemplateId, setSelectedTemplateId] = useState<string>('');
  const [newTemplateName, setNewTemplateName] = useState('');
  const [newTemplateDescription, setNewTemplateDescription] = useState('');
  const [isCreatingTemplate, setIsCreatingTemplate] = useState(false);
  const [isEditingTemplate, setIsEditingTemplate] = useState(false);
  const [newFieldName, setNewFieldName] = useState('');
  const [newFieldType, setNewFieldType] = useState<'text' | 'number' | 'date' | 'select'>('text');
  const [newFieldRequired, setNewFieldRequired] = useState(false);
  const [newFieldOptions, setNewFieldOptions] = useState('');
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  const selectedTemplate = templates.find(t => t.id === selectedTemplateId);

  // Fetch templates on component mount
  useEffect(() => {
    const fetchTemplates = async () => {
      setLoading(true);
      setError(null);
      try {
        const data = await templateService.getAllTemplates();
        setTemplates(data);
      } catch (err) {
        setError('Failed to load templates. Please try again.');
        console.error('Error fetching templates:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchTemplates();
  }, []);

  const handleCreateTemplate = async () => {
    if (!newTemplateName) {
      setError('Template name is required');
      return;
    }

    setLoading(true);
    setError(null);
    
    try {
      const newTemplate = await templateService.createTemplate({
        name: newTemplateName,
        description: newTemplateDescription,
        fields: []
      });

      setTemplates([...templates, newTemplate]);
      setSelectedTemplateId(newTemplate.id);
      setNewTemplateName('');
      setNewTemplateDescription('');
      setIsCreatingTemplate(false);
      setSuccess('Template created successfully!');
      setTimeout(() => setSuccess(null), 3000);
    } catch (err) {
      setError('Failed to create template. Please try again.');
      console.error('Error creating template:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleAddField = async () => {
    if (!selectedTemplateId) {
      setError('Please select a template first');
      return;
    }

    if (!newFieldName) {
      setError('Field name is required');
      return;
    }

    const newField: TemplateField = {
      id: Date.now().toString(),
      name: newFieldName,
      type: newFieldType,
      required: newFieldRequired,
    };

    if (newFieldType === 'select' && newFieldOptions) {
      newField.options = newFieldOptions.split(',').map(opt => opt.trim());
    }

    const selectedTemplate = templates.find(t => t.id === selectedTemplateId);
    if (!selectedTemplate) {
      setError('Template not found');
      return;
    }

    const updatedTemplate = {
      ...selectedTemplate,
      fields: [...selectedTemplate.fields, newField]
    };

    setLoading(true);
    setError(null);
    
    try {
      await templateService.updateTemplate(updatedTemplate);
      
      setTemplates(templates.map(template => 
        template.id === selectedTemplateId ? updatedTemplate : template
      ));

      setNewFieldName('');
      setNewFieldType('text');
      setNewFieldRequired(false);
      setNewFieldOptions('');
      setSuccess('Field added successfully!');
      setTimeout(() => setSuccess(null), 3000);
    } catch (err) {
      setError('Failed to add field. Please try again.');
      console.error('Error adding field:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleRemoveField = async (fieldId: string) => {
    const selectedTemplate = templates.find(t => t.id === selectedTemplateId);
    if (!selectedTemplate) {
      setError('Template not found');
      return;
    }

    const updatedTemplate = {
      ...selectedTemplate,
      fields: selectedTemplate.fields.filter(field => field.id !== fieldId)
    };

    setLoading(true);
    setError(null);
    
    try {
      await templateService.updateTemplate(updatedTemplate);
      
      setTemplates(templates.map(template => 
        template.id === selectedTemplateId ? updatedTemplate : template
      ));
      
      setSuccess('Field removed successfully!');
      setTimeout(() => setSuccess(null), 3000);
    } catch (err) {
      setError('Failed to remove field. Please try again.');
      console.error('Error removing field:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleSaveTemplate = async () => {
    const selectedTemplate = templates.find(t => t.id === selectedTemplateId);
    if (!selectedTemplate) {
      setError('Template not found');
      return;
    }

    setLoading(true);
    setError(null);
    
    try {
      await templateService.updateTemplate(selectedTemplate);
      setSuccess('Template saved successfully!');
      setTimeout(() => setSuccess(null), 3000);
      setIsEditingTemplate(false);
    } catch (err) {
      setError('Failed to save template. Please try again.');
      console.error('Error saving template:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
      <DashboardLayout>
    <div className="container mx-auto p-6 max-w-4xl">
      <h1 className="text-3xl font-bold mb-6">Configure Show Proposal Templates</h1>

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

      <div className="flex mb-6">
        <div className="w-1/3 pr-4">
          <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
            <h2 className="text-xl font-semibold mb-4">Templates</h2>
            <div className="mb-4">
              <button
                className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline w-full"
                onClick={() => setIsCreatingTemplate(true)}
                disabled={loading}
              >
                Create New Template
              </button>
            </div>
            {loading && !templates.length ? (
              <div className="flex justify-center items-center py-8">
                <div className="animate-spin rounded-full h-8 w-8 border-t-2 border-b-2 border-blue-500"></div>
              </div>
            ) : templates.length === 0 ? (
              <div className="text-center py-8">
                <p className="text-gray-500">No templates available. Create one to get started.</p>
              </div>
            ) : (
              <div className="overflow-y-auto max-h-96">
                <ul className="divide-y divide-gray-200">
                  {templates.map((template) => (
                  <li
                    key={template.id}
                    className={`py-2 px-3 cursor-pointer hover:bg-gray-100 ${
                      selectedTemplateId === template.id ? 'bg-blue-100' : ''
                    }`}
                    onClick={() => {
                      setSelectedTemplateId(template.id);
                      setIsCreatingTemplate(false);
                      setIsEditingTemplate(false);
                      setError(null);
                    }}
                  >
                    <div className="font-medium">{template.name}</div>
                    <div className="text-sm text-gray-600">{template.description}</div>
                  </li>
                ))}
                </ul>
              </div>
            )}
          </div>
        </div>

        <div className="w-2/3">
          {isCreatingTemplate ? (
            <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
              <h2 className="text-xl font-semibold mb-4">Create New Template</h2>
              <div className="mb-4">
                <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="templateName">
                  Template Name *
                </label>
                <input
                  className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                  id="templateName"
                  type="text"
                  placeholder="Enter template name"
                  value={newTemplateName}
                  onChange={(e) => setNewTemplateName(e.target.value)}
                  required
                />
              </div>
              <div className="mb-6">
                <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="templateDescription">
                  Description
                </label>
                <textarea
                  className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                  id="templateDescription"
                  placeholder="Enter template description"
                  value={newTemplateDescription}
                  onChange={(e) => setNewTemplateDescription(e.target.value)}
                  rows={3}
                />
              </div>
              <div className="flex items-center justify-between">
                <button
                  className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                  onClick={handleCreateTemplate}
                  disabled={loading}
                >
                  Create Template
                </button>
                <button
                  className="bg-gray-500 hover:bg-gray-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                  onClick={() => {
                    setIsCreatingTemplate(false);
                    setNewTemplateName('');
                    setNewTemplateDescription('');
                    setError(null);
                  }}
                >
                  Cancel
                </button>
              </div>
            </div>
          ) : selectedTemplate ? (
            <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
              <div className="flex justify-between items-center mb-4">
                <h2 className="text-xl font-semibold">{selectedTemplate.name}</h2>
                <div>
                  <button
                    className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-1 px-3 rounded focus:outline-none focus:shadow-outline mr-2"
                    onClick={() => setIsEditingTemplate(!isEditingTemplate)}
                    disabled={loading}
                  >
                    {isEditingTemplate ? 'Done' : 'Edit Fields'}
                  </button>
                  <button
                    className="bg-green-500 hover:bg-green-700 text-white font-bold py-1 px-3 rounded focus:outline-none focus:shadow-outline"
                    onClick={handleSaveTemplate}
                    disabled={loading}
                  >
                    Save
                  </button>
                </div>
              </div>
              <p className="text-gray-600 mb-4">{selectedTemplate.description}</p>

              {isEditingTemplate && (
                <div className="mb-6 p-4 bg-gray-50 rounded">
                  <h3 className="text-lg font-semibold mb-2">Add New Field</h3>
                  <div className="grid grid-cols-2 gap-4 mb-4">
                    <div>
                      <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="fieldName">
                        Field Name *
                      </label>
                      <input
                        className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                        id="fieldName"
                        type="text"
                        placeholder="Enter field name"
                        value={newFieldName}
                        onChange={(e) => setNewFieldName(e.target.value)}
                      />
                    </div>
                    <div>
                      <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="fieldType">
                        Field Type *
                      </label>
                      <select
                        className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                        id="fieldType"
                        value={newFieldType}
                        onChange={(e) => setNewFieldType(e.target.value as any)}
                      >
                        <option value="text">Text</option>
                        <option value="number">Number</option>
                        <option value="date">Date</option>
                        <option value="select">Select (Dropdown)</option>
                      </select>
                    </div>
                  </div>

                  {newFieldType === 'select' && (
                    <div className="mb-4">
                      <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="fieldOptions">
                        Options (comma separated) *
                      </label>
                      <input
                        className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                        id="fieldOptions"
                        type="text"
                        placeholder="Option 1, Option 2, Option 3"
                        value={newFieldOptions}
                        onChange={(e) => setNewFieldOptions(e.target.value)}
                      />
                    </div>
                  )}

                  <div className="mb-4">
                    <label className="flex items-center">
                      <input
                        type="checkbox"
                        className="form-checkbox h-5 w-5 text-blue-600"
                        checked={newFieldRequired}
                        onChange={(e) => setNewFieldRequired(e.target.checked)}
                      />
                      <span className="ml-2 text-gray-700">Required field</span>
                    </label>
                  </div>

                  <button
                    className="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline"
                    onClick={handleAddField}
                    disabled={loading}
                  >
                    Add Field
                  </button>
                </div>
              )}

              <h3 className="text-lg font-semibold mb-2">Template Fields</h3>
              {selectedTemplate.fields.length === 0 ? (
                <p className="text-gray-600">No fields defined yet. Add some fields to get started.</p>
              ) : (
                <div className="overflow-x-auto">
                  <table className="min-w-full bg-white">
                    <thead>
                      <tr>
                        <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                          Field Name
                        </th>
                        <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                          Type
                        </th>
                        <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                          Required
                        </th>
                        {isEditingTemplate && (
                          <th className="py-2 px-4 border-b border-gray-200 bg-gray-100 text-left text-xs font-semibold text-gray-600 uppercase tracking-wider">
                            Actions
                          </th>
                        )}
                      </tr>
                    </thead>
                    <tbody>
                      {selectedTemplate.fields.map((field) => (
                        <tr key={field.id}>
                          <td className="py-2 px-4 border-b border-gray-200">{field.name}</td>
                          <td className="py-2 px-4 border-b border-gray-200 capitalize">{field.type}</td>
                          <td className="py-2 px-4 border-b border-gray-200">
                            {field.required ? (
                              <span className="text-green-600">Yes</span>
                            ) : (
                              <span className="text-red-600">No</span>
                            )}
                          </td>
                          {isEditingTemplate && (
                            <td className="py-2 px-4 border-b border-gray-200">
                              <button
                                className="text-red-600 hover:text-red-900"
                                onClick={() => handleRemoveField(field.id)}
                              >
                                Remove
                              </button>
                            </td>
                          )}
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
              )}
            </div>
          ) : (
            <div className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4 flex items-center justify-center h-64">
              <p className="text-gray-600">Select a template from the list or create a new one to get started.</p>
            </div>
          )}
        </div>
      </div>
    </div>
      </DashboardLayout>
  );
};

export default ConfigureShowProposalTemplates;
