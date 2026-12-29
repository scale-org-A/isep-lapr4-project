import React, { useState, useEffect } from 'react';
import DashboardLayout from '../layouts/DashboardLayout';
import { Figure } from '../../types';
import {
  listCategories,
  searchByCategory,
  searchByKeyword,
  searchByCategoryAndKeyword,
} from '../../services/figureService';

const SearchFigureCatalog: React.FC = () => {
  const [figures, setFigures] = useState<Figure[]>([]);
  const [categories, setCategories] = useState<string[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const [searchMode, setSearchMode] = useState<'CATEGORY' | 'KEYWORD' | 'BOTH'>('CATEGORY');
  const [selectedCategory, setSelectedCategory] = useState('');
  const [keywordsInput, setKeywordsInput] = useState('');

  /* ─────────────────────────────────  DATA  ────────────────────────────────── */
  useEffect(() => {
    listCategories()
      .then(setCategories)
      .catch(() => setCategories([]));
  }, []);

  const performSearch = async () => {
    try {
      setLoading(true);
      setError(null);

      let result: Figure[] = [];
      if (searchMode === 'CATEGORY') {
        result = await searchByCategory(selectedCategory);
      } else if (searchMode === 'KEYWORD') {
        const kws = keywordsInput.split(',').map(k => k.trim()).filter(Boolean);
        result = await searchByKeyword(kws);
      } else {
        const kws = keywordsInput.split(',').map(k => k.trim()).filter(Boolean);
        result = await searchByCategoryAndKeyword(selectedCategory, kws);
      }
      setFigures(result);
    } catch {
      setError('Search failed');
    } finally {
      setLoading(false);
    }
  };

  /* ─────────────────────────────────  UI  ─────────────────────────────────── */
  return (
      <div className="p-6">
        <h1 className="text-2xl font-bold mb-6">Search Figure Catalog</h1>

        {/* Search mode */}
        <div className="mb-4 flex gap-6">
          {(['CATEGORY', 'KEYWORD', 'BOTH'] as const).map(mode => (
            <label key={mode} className="flex items-center gap-2">
              <input
                type="radio"
                value={mode}
                checked={searchMode === mode}
                onChange={() => setSearchMode(mode)}
              />
              {mode === 'CATEGORY' ? 'By Category' : mode === 'KEYWORD' ? 'By Keyword' : 'Both'}
            </label>
          ))}
        </div>

        {/* Category selector */}
        {(searchMode === 'CATEGORY' || searchMode === 'BOTH') && (
          <div className="mb-4">
            <label className="block mb-1 text-sm font-medium">Category</label>
            <select
              className="border px-3 py-2 rounded w-full md:w-1/3"
              value={selectedCategory}
              onChange={e => setSelectedCategory(e.target.value)}
            >
              <option value="">-- select --</option>
              {categories.map(c => (
                <option key={c} value={c}>
                  {c}
                </option>
              ))}
            </select>
          </div>
        )}

        {/* Keyword input */}
        {(searchMode === 'KEYWORD' || searchMode === 'BOTH') && (
          <div className="mb-4">
            <label className="block mb-1 text-sm font-medium">Keywords (comma separated)</label>
            <input
              type="text"
              className="border px-3 py-2 rounded w-full md:w-1/3"
              value={keywordsInput}
              onChange={e => setKeywordsInput(e.target.value)}
            />
          </div>
        )}

        <button
          onClick={performSearch}
          className="bg-blue-600 text-white px-4 py-2 rounded mb-6"
        >
          Search
        </button>

        {error && (
          <div className="mb-4 p-3 bg-red-100 border border-red-400 text-red-700 rounded">
            {error}
          </div>
        )}

        {/* Results */}
        <div className="bg-white rounded-lg shadow overflow-hidden">
          {loading ? (
            <div className="p-4 text-center text-gray-500">Loading...</div>
          ) : (
            <table className="min-w-full divide-y divide-gray-200">
              <thead className="bg-gray-50">
                <tr>
                  {['Code', 'Description', 'Category', 'Version'].map(h => (
                    <th
                      key={h}
                      className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider"
                    >
                      {h}
                    </th>
                  ))}
                </tr>
              </thead>
              <tbody className="bg-white divide-y divide-gray-200">
                {figures.length ? (
                  figures.map(f => (
                    <tr key={f.id}>
                      <td className="px-6 py-4 whitespace-nowrap">{(f as any).figureCode ?? f.id}</td>
                      <td className="px-6 py-4 whitespace-nowrap">{f.description}</td>
                      <td className="px-6 py-4 whitespace-nowrap">{f.category}</td>
                      <td className="px-6 py-4 whitespace-nowrap">{f.version}</td>
                    </tr>
                  ))
                ) : (
                  <tr>
                    <td colSpan={4} className="px-6 py-4 text-center text-gray-500">
                      No figures found
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          )}
        </div>
      </div>
  );
};

export default SearchFigureCatalog;