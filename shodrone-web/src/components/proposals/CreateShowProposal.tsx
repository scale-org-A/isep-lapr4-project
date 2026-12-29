import React, { useState, useEffect, Suspense } from 'react';
import { useNavigate } from 'react-router-dom';            // ✅
import proposalService, {
  ShowRequest,
  ProposalTemplate,
  DroneModel,
  ShowProposal,
} from '../../services/proposalService';

const CreateShowProposal: React.FC = () => {
  const navigate = useNavigate();                           // ✅

  const [isLoading, setIsLoading] = useState<boolean>(true);
  const [hasError, setHasError] = useState<boolean>(false);
  const [errorMessage, setErrorMessage] = useState<string>('');

  const [showRequests, setShowRequests] = useState<ShowRequest[]>([]);
  const [templates, setTemplates] = useState<ProposalTemplate[]>([]);
  const [droneModels, setDroneModels] = useState<DroneModel[]>([]);

  const [selectedRequestId, setSelectedRequestId] = useState<string>('');
  const [selectedTemplateId, setSelectedTemplateId] = useState<string>('');
  const [selectedDroneModelId, setSelectedDroneModelId] = useState<string>('');
  const [totalDrones, setTotalDrones] = useState<number>(0);
  const [description, setDescription] = useState<string>('');

  const [isSubmitting, setIsSubmitting] = useState<boolean>(false);
  const [isSuccess, setIsSuccess] = useState<boolean>(false);

  useEffect(() => {
    async function fetchData() {
      try {
        setIsLoading(true);
        setHasError(false);

        const [requestsData, templatesData, droneModelsData] = await Promise.all([
          proposalService.getAvailableShowRequests(),
          proposalService.getAvailableTemplates(),
          proposalService.getAvailableDroneModels(),
        ]);

        setShowRequests(requestsData);
        setTemplates(templatesData);
        setDroneModels(droneModelsData);
      } catch (error) {
        setHasError(true);
        setErrorMessage('Failed to load required data. Please try again later.');
        console.error('Error loading data:', error);
      } finally {
        setIsLoading(false);
      }
    }

    fetchData();
  }, []);

  async function handleSubmit(e: React.FormEvent) {
    e.preventDefault();

    if (
      !selectedRequestId ||
      !selectedTemplateId ||
      !selectedDroneModelId ||
      totalDrones <= 0 ||
      !description.trim()
    ) {
      setHasError(true);
      setErrorMessage('Please fill in all required fields.');
      return;
    }

    try {
      setIsSubmitting(true);
      setHasError(false);

      const proposalData: ShowProposal = {
        requestId: selectedRequestId,
        templateId: selectedTemplateId,
        droneModelId: selectedDroneModelId,
        totalDrones,
        description,
      };

      await proposalService.createShowProposal(proposalData);

      setIsSuccess(true);
      setSelectedRequestId('');
      setSelectedTemplateId('');
      setSelectedDroneModelId('');
      setTotalDrones(0);
      setDescription('');

      setTimeout(() => {
        navigate('/proposals');                             // para a lista de propostas
      }, 2000);
    } catch (error) {
      setHasError(true);
      setErrorMessage('Failed to create proposal. Please try again.');
      console.error('Error creating proposal:', error);
    } finally {
      setIsSubmitting(false);
    }
  }

  if (isLoading) {
    return (
      <div className="flex justify-center items-center h-64">
        <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-primary"></div>
      </div>
    );
  }

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-2xl font-bold mb-6">Create Show Proposal</h1>

      {hasError && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
          <p>{errorMessage}</p>
        </div>
      )}

      {isSuccess && (
        <div className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4" role="alert">
          <p>Show proposal created successfully! Redirecting…</p>
        </div>
      )}

      <form onSubmit={handleSubmit} className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="showRequest">
            Show Request *
          </label>
          <select
            id="showRequest"
            className="select select-bordered w-full"
            value={selectedRequestId}
            onChange={(e) => setSelectedRequestId(e.target.value)}
            disabled={isSubmitting}
            required
          >
            <option value="">Select a show request</option>
            {showRequests.map((request) => (
              <option key={request.id} value={request.id}>
                {request.customerName} – {request.eventDate} – {request.location}
              </option>
            ))}
          </select>
        </div>

        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="template">
            Template *
          </label>
          <select
            id="template"
            className="select select-bordered w-full"
            value={selectedTemplateId}
            onChange={(e) => setSelectedTemplateId(e.target.value)}
            disabled={isSubmitting}
            required
          >
            <option value="">Select a template</option>
            {templates.map((template) => (
              <option key={template.id} value={template.id}>
                {template.name}
              </option>
            ))}
          </select>
          {selectedTemplateId &&
            templates.find((t) => t.id === selectedTemplateId) && (
              <p className="text-sm text-gray-600 mt-1">
                {templates.find((t) => t.id === selectedTemplateId)?.description}
              </p>
            )}
        </div>

        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="droneModel">
            Drone Model *
          </label>
          <select
            id="droneModel"
            className="select select-bordered w-full"
            value={selectedDroneModelId}
            onChange={(e) => setSelectedDroneModelId(e.target.value)}
            disabled={isSubmitting}
            required
          >
            <option value="">Select a drone model</option>
            {droneModels.map((model) => (
              <option key={model.id} value={model.id}>
                {model.name}
              </option>
            ))}
          </select>
          {selectedDroneModelId &&
            droneModels.find((m) => m.id === selectedDroneModelId) && (
              <p className="text-sm text-gray-600 mt-1">
                {droneModels.find((m) => m.id === selectedDroneModelId)?.description}
              </p>
            )}
        </div>

        <div className="mb-4">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="totalDrones">
            Total Drones *
          </label>
          <input
            id="totalDrones"
            type="number"
            min="1"
            className="input input-bordered w-full"
            value={totalDrones || ''}
            onChange={(e) => setTotalDrones(parseInt(e.target.value) || 0)}
            disabled={isSubmitting}
            required
          />
        </div>

        <div className="mb-6">
          <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="description">
            Description *
          </label>
          <textarea
            id="description"
            className="textarea textarea-bordered w-full h-32"
            value={description}
            onChange={(e) => setDescription(e.target.value)}
            disabled={isSubmitting}
            required
          />
        </div>

        <div className="flex items-center justify-between">
          <button
            type="submit"
            className={`btn btn-primary ${isSubmitting ? 'loading' : ''}`}
            disabled={isSubmitting}
          >
            {isSubmitting ? 'Creating…' : 'Create Proposal'}
          </button>
          <button
            type="button"
            className="btn btn-outline"
            onClick={() => navigate(-1)}             // volta à página anterior
            disabled={isSubmitting}
          >
            Cancel
          </button>
        </div>
      </form>
    </div>
  );
};

export default function CreateShowProposalPage() {
  return (
    <Suspense
      fallback={
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-primary"></div>
        </div>
      }
    >
      <CreateShowProposal />
    </Suspense>
  );
}
