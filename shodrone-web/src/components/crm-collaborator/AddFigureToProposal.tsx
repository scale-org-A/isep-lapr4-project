import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import figureProposalService from '../../services/figureProposalService';
import { ShowProposal, Figure } from '../../types';

const AddFigureToProposal: React.FC = () => {
  const navigate = useNavigate();

  /* ─────────────── Remote data ─────────────── */
  const [proposals, setProposals] = useState<ShowProposal[]>([]);
  const [figures, setFigures] = useState<Figure[]>([]);
  const [loadingData, setLoadingData] = useState(true);
  const [fetchError, setFetchError] = useState<string | null>(null);

  useEffect(() => {
    async function load() {
      try {
        const draftProps = await figureProposalService.getDraftProposals();
        const figs = await figureProposalService.getActiveFigures();
        setProposals(draftProps);
        setFigures(figs);
        if (draftProps.length) setSelectedProposalId(draftProps[0].id);
        if (figs.length) setSelectedFigureId(figs[0].id);
      } catch {
        setFetchError('Failed to load proposals or figures.');
      } finally {
        setLoadingData(false);
      }
    }
    load();
  }, []);

  /* ─────────────── Form state ─────────────── */
  const [selectedProposalId, setSelectedProposalId] = useState('');
  const [selectedFigureId, setSelectedFigureId] = useState('');
  const [position, setPosition] = useState<number>(1);

  /* ─────────────── Submit State ─────────────── */
  const [submitting, setSubmitting] = useState(false);
  const [submitError, setSubmitError] = useState<string | null>(null);
  const [success, setSuccess] = useState(false);

  /* ─────────────── Handlers ─────────────── */
  const handleSubmit: React.FormEventHandler = async e => {
    e.preventDefault();
    if (!selectedProposalId || !selectedFigureId || position < 1) {
      setSubmitError('All fields are required.');
      return;
    }
    try {
      setSubmitting(true);
      await figureProposalService.addFigureToProposal(selectedProposalId, {
        figureId: selectedFigureId,
        position,
      });
      setSuccess(true);
      setTimeout(() => navigate('/proposals'), 1500);
    } catch {
      setSubmitError('Failed to add figure to proposal.');
    } finally {
      setSubmitting(false);
    }
  };

  /* ─────────────── UI ─────────────── */
  if (loadingData) {
    return (
      <DashboardLayout>
        <div className="flex justify-center items-center h-64">
          <span className="loading loading-spinner loading-lg" />
        </div>
      </DashboardLayout>
    );
  }

  return (
      <div className="p-6">
        <div className="bg-white p-6 rounded-lg shadow-md">
        <h1 className="text-2xl font-bold mb-6">Add Figure to Proposal</h1>

{fetchError && <div className="alert alert-error mb-4">{fetchError}</div>}
{submitError && <div className="alert alert-error mb-4">{submitError}</div>}
{success && <div className="alert alert-success mb-4">Figure added successfully!</div>}

<form className="space-y-6" onSubmit={handleSubmit}>
  {/* Proposal */}
  <div>
    <label className="block font-medium mb-1">Show Proposal *</label>
    <select
      className="select select-bordered w-full"
      value={selectedProposalId}
      onChange={e => setSelectedProposalId(e.target.value)}
      required
    >
      <option value="">Select proposal</option>
      {proposals.map(p => (
        <option key={p.id} value={p.id}>
          {p.id} — {p.status}
        </option>
      ))}
    </select>
  </div>

  {/* Figure */}
  <div>
    <label className="block font-medium mb-1">Figure *</label>
    <select
      className="select select-bordered w-full"
      value={selectedFigureId}
      onChange={e => setSelectedFigureId(e.target.value)}
      required
    >
      {figures.map(f => (
        <option key={f.id} value={f.id}>
          {f.name ?? f.description}
        </option>
      ))}
    </select>
  </div>

  {/* Position */}
  <div>
    <label className="block text-sm font-medium text-gray-700 mb-1">Position *</label>
    <input
      type="number"
      min={1}
      className="input input-bordered w-full"
      value={position}
      onChange={e => setPosition(Number(e.target.value))}
      required
    />
  </div>

  <div className="flex justify-end gap-4 pt-4">
    <button type="button" className="btn" onClick={() => navigate(-1)} disabled={submitting}>
      Cancel
    </button>
    <button
      type="submit"
      className={`btn btn-primary ${submitting ? 'loading' : ''}`}
      disabled={submitting}
    >
      {submitting ? 'Adding…' : 'Add Figure'}
    </button>
  </div>
</form>
        </div>
        
  
    </div>
  );
};

export default AddFigureToProposal;
