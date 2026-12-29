
import React, { useState, useEffect, FormEvent } from 'react';
import {
  listFigureCategories,
  updateFigureCategory,
} from '../../services/FigureCategoryService';
import { FigureCategory } from '../../types';
import DashboardLayout from "../layouts/DashboardLayout";

const EditFigureCategory: React.FC = () => {
  const [categories, setCategories] = useState<FigureCategory[]>([]);
  const [selectedName, setSelectedName] = useState<string>('');
  const [newDescription, setNewDescription] = useState<string>('');
  const [loadingCategories, setLoadingCategories] = useState<boolean>(true);
  const [submitting, setSubmitting] = useState<boolean>(false);
  const [error, setError] = useState<string | null>(null);
  const [success, setSuccess] = useState<string | null>(null);

  // Carrega a lista de categorias no mount
  useEffect(() => {
    const fetchCategories = async () => {
      try {
        const data = await listFigureCategories();
        setCategories(data);
      } catch (err) {
        setError('Falha ao carregar categorias. Tente novamente.');
        console.error('Erro ao buscar categorias:', err);
      } finally {
        setLoadingCategories(false);
      }
    };

    fetchCategories();
  }, []);

  const handleSubmit = async (e: FormEvent) => {
    e.preventDefault();
    setError(null);
    setSuccess(null);

    if (!selectedName) {
      setError('Selecione uma categoria para editar.');
      return;
    }
    if (!newDescription.trim()) {
      setError('A nova descrição não pode ficar vazia.');
      return;
    }

    setSubmitting(true);
    try {
      await updateFigureCategory(selectedName, newDescription.trim());
      setSuccess('Descrição atualizada com sucesso!');
      setNewDescription('');

      // Recarrega a lista para refletir data atualizado de lastModified, se necessário
      const updatedList = await listFigureCategories();
      setCategories(updatedList);
    } catch (err: any) {
      setError(err.message || 'Falha ao atualizar categoria. Tente novamente.');
      console.error('Erro ao atualizar descrição:', err);
    } finally {
      setSubmitting(false);
    }
  };

  if (loadingCategories) {
    return (
      <div className="container mx-auto p-6 max-w-3xl">
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-blue-500"></div>
        </div>
      </div>
    );
  }

  return (
      <DashboardLayout>
    <div className="container mx-auto p-6 max-w-3xl">
      <h1 className="text-3xl font-bold mb-6">Edit Figure Category</h1>

      {error && (
        <div
          className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4"
          role="alert"
        >
          <p>{error}</p>
        </div>
      )}

      {success && (
        <div
          className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4"
          role="alert"
        >
          <p>{success}</p>
        </div>
      )}

      {categories.length === 0 ? (
        <div
          className="bg-yellow-100 border border-yellow-400 text-yellow-700 px-4 py-3 rounded mb-4"
          role="alert"
        >
          <p>Nenhuma categoria encontrada. Crie categorias primeiro.</p>
        </div>
      ) : (
        <form
          onSubmit={handleSubmit}
          className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4"
        >
          {/* Select para escolher a categoria */}
          <div className="mb-4">
            <label
              htmlFor="categorySelect"
              className="block text-gray-700 text-sm font-bold mb-2"
            >
              Selecione a Categoria *
            </label>
            <select
              id="categorySelect"
              value={selectedName}
              onChange={(e) => setSelectedName(e.target.value)}
              required
              className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
            >
              <option value="">-- Escolha uma categoria --</option>
              {categories.map((cat) => (
                <option key={cat.name} value={cat.name}>
                  {cat.name} (atual: {cat.description})
                </option>
              ))}
            </select>
          </div>

          {/* Apenas exibe o campo de edição se uma categoria estiver selecionada */}
          {selectedName && (
            <>
              <div className="mb-4">
                <label
                  htmlFor="newDescription"
                  className="block text-gray-700 text-sm font-bold mb-2"
                >
                  Nova Descrição *
                </label>
                <textarea
                  id="newDescription"
                  rows={4}
                  placeholder="Digite a nova descrição"
                  value={newDescription}
                  onChange={(e) => setNewDescription(e.target.value)}
                  className="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
                />
              </div>

              <div className="flex items-center justify-between">
                <button
                  type="submit"
                  disabled={submitting}
                  className={`bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline ${
                    submitting ? 'opacity-50 cursor-not-allowed' : ''
                  }`}
                >
                  {submitting ? 'Atualizando...' : 'Atualizar Descrição'}
                </button>
              </div>
            </>
          )}
        </form>
      )}
    </div>
      </DashboardLayout>
  );
};

export default EditFigureCategory;
