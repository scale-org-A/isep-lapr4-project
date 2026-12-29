import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';
import { programmingLanguageService } from '../../services/programmingLanguageService';
import { ProgrammingLanguage } from '../../types';

const ValidateProgrammingLanguage: React.FC = () => {
  const [loading, setLoading] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);
  const [programmingLanguages, setProgrammingLanguages] = useState<ProgrammingLanguage[]>([]);
  const [selectedLanguage, setSelectedLanguage] = useState<string>('');
  const [file, setFile] = useState<File | null>(null);
  const [validationErrors, setValidationErrors] = useState<string[]>([]);
  const [isValidated, setIsValidated] = useState<boolean>(false);

  // Fetch programming languages when component mounts
  useEffect(() => {
    const fetchProgrammingLanguages = async () => {
      try {
        setLoading(true);
        const languages = await programmingLanguageService.getProgrammingLanguages();
        setProgrammingLanguages(languages);
        if (languages.length > 0) {
          // Use languageID (from Java) or id (from frontend) with fallback to string
          const firstLangId = languages[0].languageID || languages[0].id;
          if (firstLangId) {
            setSelectedLanguage(String(firstLangId));
          }
        }
      } catch (err: any) {
        setError('Failed to load programming languages: ' + err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchProgrammingLanguages();
  }, []);

  const handleFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    if (e.target.files && e.target.files.length > 0) {
      setFile(e.target.files[0]);
      // Reset validation state when file changes
      setIsValidated(false);
      setValidationErrors([]);
      setSuccess(null);
      setError(null);
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setError(null);
    setSuccess(null);
    setValidationErrors([]);
    setIsValidated(false);
    
    if (!selectedLanguage) {
      setError('Please select a programming language');
      setLoading(false);
      return;
    }

    if (!file) {
      setError('Please select a file to validate');
      setLoading(false);
      return;
    }
    
    try {
      const errors = await programmingLanguageService.validateProgrammingLanguage(selectedLanguage, file);
      setIsValidated(true);
      setValidationErrors(errors);
      
      if (errors.length === 0) {
        setSuccess('The file is valid!');
      }
    } catch (err: any) {
      setError('An error occurred during validation: ' + err.message);
      console.error('Error:', err);
    } finally {
      setLoading(false);
    }
  };

  // Find the selected language name for display
  const getSelectedLanguageName = () => {
    const language = programmingLanguages.find(lang => {
      const id = lang.languageID || lang.id;
      return String(id) === selectedLanguage;
    });
    
    if (language) {
      const name = language.languageName || language.name || 'Unknown';
      const version = language.languageVersion || language.version || '';
      return version ? `${name} (${version})` : name;
    }
    
    return 'Selected Language';
  };

  return (
      <div className="max-w-4xl mx-auto">
        <div className="mb-6">
          <h1 className="text-2xl font-bold text-gray-800">Validate Programming Language</h1>
        </div>
        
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
        
        <div className="bg-white rounded-lg p-6 border border-gray-200 shadow-sm">
          <form className="space-y-6" onSubmit={handleSubmit}>
            {/* Programming Language Selection */}
            <div>
              <label htmlFor="programmingLanguage" className="block text-sm font-medium text-gray-700 mb-1">
                Programming Language
              </label>
              <select
                id="programmingLanguage"
                value={selectedLanguage}
                onChange={(e) => setSelectedLanguage(e.target.value)}
                className="w-full p-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-blue-500 focus:border-blue-500"
                disabled={loading}
                required
              >
                <option value="" disabled>Select a programming language</option>
                {programmingLanguages.map((lang) => {
                  const id = lang.languageID || lang.id;
                  const name = lang.languageName || lang.name || 'Unknown';
                  const version = lang.languageVersion || lang.version || '';
                  const displayText = version ? `${name} (${version})` : name;
                  
                  return (
                    <option key={id} value={id}>
                      {displayText}
                    </option>
                  );
                })}
              </select>
            </div>
            
            {/* File Upload */}
            <div>
              <label htmlFor="file" className="block text-sm font-medium text-gray-700 mb-1">
                File to Validate
              </label>
              <input
                type="file"
                id="file"
                onChange={handleFileChange}
                className="w-full p-2 border border-gray-300 rounded focus:outline-none focus:ring-1 focus:ring-blue-500 focus:border-blue-500"
                disabled={loading}
                required
              />
              {file && (
                <p className="mt-1 text-sm text-gray-500">
                  Selected file: {file.name}
                </p>
              )}
            </div>
            
            {/* Submit Button */}
            <div>
              <button
                type="submit"
                disabled={loading}
                className={`px-4 py-2 bg-blue-600 text-white rounded-md hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2 ${loading ? 'opacity-70 cursor-not-allowed' : ''} flex items-center`}
              >
                {loading ? (
                  <>
                    <svg className="animate-spin -ml-1 mr-2 h-4 w-4 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                      <circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"></circle>
                      <path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                    </svg>
                    Validating...
                  </>
                ) : 'Validate File'}
              </button>
            </div>
          </form>
        </div>
        
        {/* Validation Results */}
        {isValidated && validationErrors.length > 0 && (
          <div className="mt-6 bg-white rounded-lg p-6 border border-gray-200 shadow-sm">
            <h2 className="text-xl font-semibold text-red-600 mb-4">Validation Errors</h2>
            <p className="mb-4">The file is not valid for {getSelectedLanguageName()}. The following errors were found:</p>
            <ul className="list-disc pl-5 space-y-2">
              {validationErrors.map((error, index) => (
                <li key={index} className="text-gray-700">{error}</li>
              ))}
            </ul>
          </div>
        )}
      </div>
  );
};

export default ValidateProgrammingLanguage;