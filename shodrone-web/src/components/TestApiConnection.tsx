import React, { useState } from 'react';
import axios from 'axios';

function TestApiConnection() {
  const [result, setResult] = useState<string>('');
  const [loading, setLoading] = useState<boolean>(false);
  const [username, setUsername] = useState<string>('admin');
  const [password, setPassword] = useState<string>('Admin123');

  const testConnection = async () => {
    setLoading(true);
    setResult('Testing connection...');
    
    try {
      // Using fetch API as an alternative to axios
      const response = await fetch('http://localhost:3002/api/auth/login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ username, password }),
      });
      
      const data = await response.json();
      setResult(`Connection successful! Response: ${JSON.stringify(data)}`);
    } catch (error) {
      setResult(`Error with fetch: ${error instanceof Error ? error.message : String(error)}`);
      
      // Try with axios as a fallback
      try {
        const axiosResponse = await axios({
          method: 'post',
          url: 'http://localhost:3002/api/auth/login',
          data: { username, password },
          headers: { 'Content-Type': 'application/json' }
        });
        
        setResult(`Axios connection successful! Response: ${JSON.stringify(axiosResponse.data)}`);
      } catch (axiosError) {
        if (axios.isAxiosError(axiosError)) {
          setResult(`Previous fetch error AND Axios error: ${axiosError.message}. Response: ${
            axiosError.response ? JSON.stringify(axiosError.response.data) : 'No response data'
          }`);
        } else {
          setResult(`Previous fetch error AND Unknown axios error: ${String(axiosError)}`);
        }
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="p-4 bg-white rounded shadow">
      <h2 className="text-xl font-bold mb-4">API Connection Test</h2>
      
      <div className="mb-4">
        <label className="block mb-2">Username:</label>
        <input 
          type="text" 
          value={username} 
          onChange={(e) => setUsername(e.target.value)}
          className="w-full p-2 border rounded"
        />
      </div>
      
      <div className="mb-4">
        <label className="block mb-2">Password:</label>
        <input 
          type="password" 
          value={password} 
          onChange={(e) => setPassword(e.target.value)}
          className="w-full p-2 border rounded"
        />
      </div>
      
      <button 
        onClick={testConnection} 
        disabled={loading}
        className="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600 disabled:opacity-50"
      >
        {loading ? 'Testing...' : 'Test Connection'}
      </button>
      
      {result && (
        <div className="mt-4 p-3 bg-gray-100 rounded">
          <pre className="whitespace-pre-wrap">{result}</pre>
        </div>
      )}
    </div>
  );
}

export default TestApiConnection;
