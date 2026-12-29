import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';
import { FigureCategory } from '../../types';
import { listFigureCategories } from '../../services/FigureCategoryService';
import { createFigure, AddFigureRequest } from '../../services/figureService';

const CreateFigure: React.FC = () => {
  const [name, setName] = useState('');
  const [designationCode, setDesignationCode] = useState('');
  const [description, setDescription] = useState('');
  const [categoryId, setCategoryId] = useState('');
  const [categories, setCategories] = useState<FigureCategory[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  // Fetch categories when component mounts
  useEffect(() => {
    const fetchCategories = async () => {
      try {
        setLoading(true);
        const fetchedCategories = await listFigureCategories();
        setCategories(fetchedCategories);
        if (fetchedCategories.length > 0) {
          setCategoryId(fetchedCategories[0].name); // Use name as ID since that's the primary key
        }
      } catch (err: any) {
        setError(`Failed to load categories: ${err.message}`);
        console.error('Error fetching categories:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchCategories();
  }, []);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    
    // Validate form
    if (!name.trim()) {
      setError('Figure name is required');
      return;
    }
    
    if (!designationCode.trim()) {
      setError('Figure code is required');
      return;
    }
    
    if (!description.trim()) {
      setError('Description is required');
      return;
    }
    
    if (!categoryId) {
      setError('Please select a category');
      return;
    }
    
    setLoading(true);
    setError(null);
    setSuccess(null);
    
    try {
      const figureData: AddFigureRequest = {
        name: name.trim(),
        designationCode: designationCode.trim(),
        description: description.trim(),
        categoryId
      };
      
      await createFigure(figureData);
      
      // Reset form on success
      setName('');
      setDesignationCode('');
      setDescription('');
      if (categories.length > 0) {
        setCategoryId(categories[0].name); // Use name as ID since that's the primary key
      } else {
        setCategoryId('');
      }
      
      setSuccess('Figure created successfully!');
      
      // Clear success message after 5 seconds
      setTimeout(() => {
        setSuccess(null);
      }, 5000);
      
    } catch (err: any) {
      setError(`Failed to create figure: ${err.message}`);
      console.error('Error creating figure:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">Create Figure</h1>
        
        {/* Error Message */}
        {error && (
          <div className="mb-6 p-4 text-red-700 bg-red-50 rounded border border-red-200 flex items-start">
            <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-3 mt-0.5 flex-shrink-0" viewBox="0 0 20 20" fill="currentColor">
              <path fillRule="evenodd" d="M18 10a8 8 0 11-16 0 8 8 0 0116 0zm-7 4a1 1 0 11-2 0 1 1 0 012 0zm-1-9a1 1 0 00-1 1v4a1 1 0 102 0V6a1 1 0 00-1-1z" clipRule="evenodd" />
            </svg>
            <p>{error}</p>
          </div>
        )}
        
        {/* Success Message */}
        {success && (
          <div className="mb-6 p-4 text-green-700 bg-green-50 rounded border border-green-200 flex items-start">
            <svg xmlns="http://www.w3.org/2000/svg" className="h-5 w-5 mr-3 mt-0.5 flex-shrink-0" viewBox="0 0 20 20" fill="currentColor">
              <path fillRule="evenodd" d="M10 18a8 8 0 100-16 8 8 0 000 16zm3.707-9.293a1 1 0 00-1.414-1.414L9 10.586 7.707 9.293a1 1 0 00-1.414 1.414l2 2a1 1 0 001.414 0l4-4z" clipRule="evenodd" />
            </svg>
            <p>{success}</p>
          </div>
        )}
        
        <div className="bg-white p-6 rounded-lg shadow-md">
          <p className="text-gray-500 mb-4">This page allows you to create a new drone figure.</p>
          
          <form className="space-y-4" onSubmit={handleSubmit}>
            <div>
              <label htmlFor="figureName" className="block text-sm font-medium text-gray-700">Figure Name</label>
              <input
                id="figureName"
                type="text"
                value={name}
                onChange={(e) => setName(e.target.value)}
                className="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-blue-500 focus:border-blue-500"
                placeholder="Enter figure name"
                disabled={loading}
                required
              />
            </div>
            
            <div>
              <label htmlFor="figureCode" className="block text-sm font-medium text-gray-700">Figure Code</label>
              <input
                id="figureCode"
                type="text"
                value={designationCode}
                onChange={(e) => setDesignationCode(e.target.value)}
                className="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-blue-500 focus:border-blue-500"
                placeholder="Enter figure code"
                disabled={loading}
                required
              />
            </div>
            
            <div>
              <label htmlFor="figureDescription" className="block text-sm font-medium text-gray-700">Description</label>
              <textarea
                id="figureDescription"
                value={description}
                onChange={(e) => setDescription(e.target.value)}
                className="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-blue-500 focus:border-blue-500"
                rows={4}
                placeholder="Enter figure description"
                disabled={loading}
                required
              />
            </div>
            
            <div>
              <label htmlFor="figureCategory" className="block text-sm font-medium text-gray-700">Category</label>
              <select
                id="figureCategory"
                value={categoryId}
                onChange={(e) => setCategoryId(e.target.value)}
                className="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-blue-500 focus:border-blue-500"
                disabled={loading}
                required
              >
                <option value="" disabled>Select a category</option>
                {categories.map((category) => (
                  <option key={category.name} value={category.name}>
                    {category.name}
                  </option>
                ))}
              </select>
              {categories.length === 0 && !loading && (
                <p className="mt-1 text-sm text-red-500">No categories available. Please create a category first.</p>
              )}
            </div>
            
            <div className="pt-4">
              <button
                type="submit"
                disabled={loading || categories.length === 0}
                className={`px-4 py-2 bg-blue-600 text-white rounded-md hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 flex items-center ${loading || categories.length === 0 ? 'opacity-70 cursor-not-allowed' : ''}`}
              >
                {loading ? (
                  <>
                    <svg className="animate-spin -ml-1 mr-2 h-4 w-4 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                      <circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"></circle>
                      <path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                    </svg>
                    Creating...
                  </>
                ) : 'Create Figure'}
              </button>
            </div>
          </form>
        </div>
      </div>
  );
};

export default CreateFigure;
