import React, { useEffect, useState } from 'react';
import { useNavigate, useLocation } from 'react-router-dom';
import {
  listFigureCategories,
  toggleFigureCategory,
} from '../../services/FigureCategoryService';
import { FigureCategory } from '../../types';
import DashboardLayout from "../layouts/DashboardLayout";

const ListFigureCategories: React.FC = () => {
  const [figureCategories, setFigureCategories] = useState<FigureCategory[]>([]);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();
  const location = useLocation();

  // Função para buscar a lista
  const fetchCategories = () => {
    setLoading(true);
    listFigureCategories()
      .then((data) => {
        setFigureCategories(data);
      })
      .catch((err) => {
        console.error('Erro ao carregar categorias:', err);
      })
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    console.log('[ListFigureCategories] useEffect disparou. location =', location);
    fetchCategories();
  }, [location.pathname]);

  const addNewFigureCategory = () => {
    navigate('/designer/categories/add');
  };

  const handleToggle = async (cat: FigureCategory) => {
    const action = cat.active ? 'desativar' : 'ativar';
    const confirmMsg = `Deseja ${action} a categoria "${cat.name}"?`;
    if (!window.confirm(confirmMsg)) {
      return;
    }

    try {
      await toggleFigureCategory(cat.name);
      // Depois de togglear com sucesso, recarrega lista:
      fetchCategories();
    } catch (err: any) {
      console.error(`Erro ao ${action}:`, err);
      alert(`Falha ao ${action} a categoria: ${err.message || ''}`);
    }
  };

  return (
      <DashboardLayout>
    <div className="p-4">
      <h2 className="text-2xl font-bold mb-4">List of Figure Categories</h2>
      <button
        onClick={addNewFigureCategory}
        className="bg-yellow-400 text-white py-2 px-4 rounded hover:bg-yellow-500 mb-4"
      >
        Add Figure Category
      </button>

      {loading && <div>Carregando categorias…</div>}

      {!loading && (
        <div className="overflow-x-auto">
          <table className="min-w-full bg-white rounded shadow">
            <thead>
              <tr>
                <th className="px-4 py-2 border-b">Name</th>
                <th className="px-4 py-2 border-b">Description</th>
                <th className="px-4 py-2 border-b">Active</th>
                <th className="px-4 py-2 border-b">Created At</th>
                <th className="px-4 py-2 border-b">Last Modified</th>
              </tr>
            </thead>
            <tbody>
              {figureCategories.map((fc) => (
                <tr key={fc.name}>
                  <td className="px-4 py-2 border-b">{fc.name}</td>
                  <td className="px-4 py-2 border-b">{fc.description}</td>
                  <td
                    className="px-4 py-2 border-b cursor-pointer text-blue-600 hover:underline"
                    onClick={() => handleToggle(fc)}
                  >
                    {fc.active ? 'Yes' : 'No'}
                  </td>
                  <td className="px-4 py-2 border-b">{fc.createdAt}</td>
                  <td className="px-4 py-2 border-b">{fc.lastModified}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
      </DashboardLayout>
  );
};

export default ListFigureCategories;
