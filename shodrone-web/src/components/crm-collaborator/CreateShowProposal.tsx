import React, { useEffect, useMemo, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import proposalService, {
  ShowRequest,
  ProposalTemplate,
  DroneModel,
} from '../../services/proposalService';

// DTO sent to backend – extends the existing ShowProposal shape with richer payload
interface DroneSelection {
  modelId: string;
  quantity: number;
}

interface CreateProposalPayload {
  requestId: string;
  templateId: string;
  droneSelections: DroneSelection[]; // modelId + quantity pairs
  totalDrones: number;
  description: string;
  insuranceAmount: number;
}

const CreateShowProposal: React.FC = () => {
  const nav = useNavigate();

  /* ────────────────────────────────  REMOTE DATA  ───────────────────────── */
  const [requests, setRequests] = useState<ShowRequest[]>([]);
  const [templates, setTemplates] = useState<ProposalTemplate[]>([]);
  const [droneModels, setDroneModels] = useState<DroneModel[]>([]);
  const [loadingRemote, setLoadingRemote] = useState(true);
  const [remoteError, setRemoteError] = useState<string | null>(null);

  useEffect(() => {
    async function load() {
      try {
        const [req, temp, models] = await Promise.all([
          proposalService.getAvailableShowRequests(),
          proposalService.getAvailableTemplates(),
          proposalService.getAvailableDroneModels(),
        ]);
        setRequests(req);
        setTemplates(temp);
        setDroneModels(models);
      } catch {
        setRemoteError('Failed to load required data.');
      } finally {
        setLoadingRemote(false);
      }
    }
    load();
  }, []);

  /* ────────────────────────────────  FORM STATE  ────────────────────────── */
  const [selectedRequestId, setSelectedRequestId] = useState('');
  const [selectedTemplateId, setSelectedTemplateId] = useState('');
  const [description, setDescription] = useState('');
  const [insuranceAmount, setInsuranceAmount] = useState<number>(0);

  const [currentModelId, setCurrentModelId] = useState('');
  const [currentQuantity, setCurrentQuantity] = useState<number>(0);
  const [selections, setSelections] = useState<DroneSelection[]>([]);

  const totalDrones = useMemo(
    () => selections.reduce((sum, s) => sum + s.quantity, 0),
    [selections]
  );

  /* ──────────────────────────────  HANDLERS  ────────────────────────────── */
  const addModel = () => {
    if (!currentModelId || currentQuantity <= 0) return;
    setSelections(prev => {
      const existing = prev.find(s => s.modelId === currentModelId);
      if (existing) {
        return prev.map(s =>
          s.modelId === currentModelId ? { ...s, quantity: s.quantity + currentQuantity } : s
        );
      }
      return [...prev, { modelId: currentModelId, quantity: currentQuantity }];
    });
    setCurrentModelId('');
    setCurrentQuantity(0);
  };

  const removeModel = (modelId: string) => {
    setSelections(prev => prev.filter(s => s.modelId !== modelId));
  };

  /* ────────────────────────────────  SUBMIT  ────────────────────────────── */
  const [submitting, setSubmitting] = useState(false);
  const [submitError, setSubmitError] = useState<string | null>(null);
  const [submitSuccess, setSubmitSuccess] = useState(false);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (
      !selectedRequestId ||
      !selectedTemplateId ||
      selections.length === 0 ||
      !description.trim() ||
      insuranceAmount <= 0
    ) {
      setSubmitError('Please complete all required fields.');
      return;
    }

    const payload: CreateProposalPayload = {
      requestId: selectedRequestId,
      templateId: selectedTemplateId,
      droneSelections: selections,
      totalDrones,
      description,
      insuranceAmount,
    };

    try {
      setSubmitting(true);
      await proposalService.createShowProposal(payload as any); // backend accepts richer payload
      setSubmitSuccess(true);
      setTimeout(() => nav('/proposals'), 1500);
    } catch {
      setSubmitError('Failed to create proposal.');
    } finally {
      setSubmitting(false);
    }
  };

  /* ────────────────────────────────  UI  ────────────────────────────────── */
  if (loadingRemote) {
    return (
      <DashboardLayout>
        <div className="flex justify-center items-center h-64">
          <span className="loading loading-spinner loading-lg" />
        </div>
      </DashboardLayout>
    );
  }

  return (
      <div className="p-6 max-w-4xl mx-auto">
        <h1 className="text-2xl font-bold mb-6">Create Show Proposal</h1>

        {remoteError && (
          <div className="alert alert-error mb-4">{remoteError}</div>
        )}
        {submitError && (
          <div className="alert alert-error mb-4">{submitError}</div>
        )}
        {submitSuccess && (
          <div className="alert alert-success mb-4">
            Proposal created successfully!
          </div>
        )}

        <form className="space-y-6" onSubmit={handleSubmit}>
          {/* Step 1: Request */}
          <div>
            <label className="block font-medium mb-1">Show Request *</label>
            <select
              className="select select-bordered w-full"
              value={selectedRequestId}
              onChange={e => setSelectedRequestId(e.target.value)}
              required
            >
              <option value="">Select request</option>
              {requests.map(r => (
                <option key={r.id} value={r.id}>
                  {r.customerName} – {r.eventDate} – {r.location}
                </option>
              ))}
            </select>
          </div>

          {/* Step 2: Template */}
          <div>
            <label className="block font-medium mb-1">Template *</label>
            <select
              className="select select-bordered w-full"
              value={selectedTemplateId}
              onChange={e => setSelectedTemplateId(e.target.value)}
              required
            >
              <option value="">Select template</option>
              {templates.map(t => (
                <option key={t.id} value={t.id}>
                  {t.name}
                </option>
              ))}
            </select>
            {selectedTemplateId && (
              <p className="text-sm text-gray-500 mt-1">
                {templates.find(t => t.id === selectedTemplateId)?.description}
              </p>
            )}
          </div>

          {/* Step 3: Description */}
          <div>
            <label className="block font-medium mb-1">Description *</label>
            <textarea
              className="textarea textarea-bordered w-full"
              rows={3}
              value={description}
              onChange={e => setDescription(e.target.value)}
              required
            />
          </div>

          {/* Step 4: Drone Fleet Builder */}
          <fieldset className="border rounded p-4">
            <legend className="font-medium">Drone Fleet *</legend>
            <div className="flex gap-2 mb-3">
              <select
                className="select select-bordered flex-1"
                value={currentModelId}
                onChange={e => setCurrentModelId(e.target.value)}
              >
                <option value="">Select drone model</option>
                {droneModels.map(m => (
                  <option key={m.id} value={m.id}>
                    {m.name}
                  </option>
                ))}
              </select>
              <input
                type="number"
                min={1}
                className="input input-bordered w-28"
                value={currentQuantity || ''}
                onChange={e => setCurrentQuantity(parseInt(e.target.value) || 0)}
                placeholder="Qty"
              />
              <button
                type="button"
                className="btn btn-primary"
                onClick={addModel}
                disabled={!currentModelId || currentQuantity <= 0}
              >
                Add
              </button>
            </div>
            {selections.length > 0 && (
              <table className="table w-full">
                <thead>
                  <tr>
                    <th>Model</th>
                    <th className="text-center">Quantity</th>
                    <th />
                  </tr>
                </thead>
                <tbody>
                  {selections.map(sel => {
                    const model = droneModels.find(m => m.id === sel.modelId);
                    return (
                      <tr key={sel.modelId}>
                        <td>{model?.name || sel.modelId}</td>
                        <td className="text-center">{sel.quantity}</td>
                        <td>
                          <button
                            type="button"
                            className="btn btn-sm btn-outline"
                            onClick={() => removeModel(sel.modelId)}
                          >
                            Remove
                          </button>
                        </td>
                      </tr>
                    );
                  })}
                </tbody>
                <tfoot>
                  <tr>
                    <td className="font-semibold">Total Drones</td>
                    <td className="text-center font-semibold" colSpan={2}>
                      {totalDrones}
                    </td>
                  </tr>
                </tfoot>
              </table>
            )}
          </fieldset>

          {/* Step 5: Insurance */}
          <div>
            <label className="block font-medium mb-1">Insurance Amount (USD) *</label>
            <input
              type="number"
              min={0.01}
              step={0.01}
              className="input input-bordered w-full max-w-xs"
              value={insuranceAmount || ''}
              onChange={e => setInsuranceAmount(parseFloat(e.target.value) || 0)}
              required
            />
          </div>

          <div className="flex justify-end gap-4 pt-4">
            <button
              type="button"
              className="btn"
              onClick={() => nav(-1)}
              disabled={submitting}
            >
              Cancel
            </button>
            <button
              type="submit"
              className={`btn btn-primary ${submitting ? 'loading' : ''}`}
              disabled={submitting}
            >
              {submitting ? 'Submitting…' : 'Create Proposal'}
            </button>
          </div>
        </form>
      </div>
  );
};

export default CreateShowProposal;
