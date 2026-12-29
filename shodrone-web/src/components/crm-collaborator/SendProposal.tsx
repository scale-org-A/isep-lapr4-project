import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import { showProposalService } from '../../services/showProposalService';
import { ShowProposal } from '../../types';

const SendProposal: React.FC = () => {
  const navigate = useNavigate();

  /* ─────────────── Remote data ─────────────── */
  const [proposals, setProposals] = useState<ShowProposal[]>([]);
  const [loadingData, setLoadingData] = useState(true);
  const [fetchError, setFetchError] = useState<string | null>(null);

  useEffect(() => {
    async function load() {
      try {
        const availableProposals = await showProposalService.getAllShowProposals();
        setProposals(availableProposals);
        if (availableProposals.length && !selectedProposalId) {
          setSelectedProposalId(availableProposals[0].id);
        }
      } catch {
        setFetchError('Failed to load proposals.');
      } finally {
        setLoadingData(false);
      }
    }
    load();
  }, []);

  /* ─────────────── Form state ─────────────── */
  const [selectedProposalId, setSelectedProposalId] = useState('');
  const [selectedProposal, setSelectedProposal] = useState<ShowProposal | null>(null);
  const [showConfirmation, setShowConfirmation] = useState(false);

  /* ─────────────── Submit State ─────────────── */
  const [submitting, setSubmitting] = useState(false);
  const [submitError, setSubmitError] = useState<string | null>(null);
  const [success, setSuccess] = useState(false);

  // Update selected proposal details when selection changes
  useEffect(() => {
    if (selectedProposalId) {
      const proposal = proposals.find(p => p.id === selectedProposalId);
      setSelectedProposal(proposal || null);
    } else {
      setSelectedProposal(null);
    }
  }, [selectedProposalId, proposals]);

  /* ─────────────── Handlers ─────────────── */
  const handleSelectProposal = async () => {
    if (!selectedProposalId || !selectedProposal) {
      setSubmitError('Please select a proposal.');
      return;
    }

    // Check if proposal has a document
    if (!selectedProposal.document) {
      setSubmitError('No document has been generated for this proposal.');
      return;
    }

    try {
      setSubmitting(true);
      setSubmitError(null);

      // Check if proposal has been tested successfully
      const isTested = await showProposalService.checkIfTested(selectedProposalId);
      if (!isTested) {
        setSubmitError('Show Proposal has not been tested successfully yet!');
        return;
      }

      // Show confirmation dialog
      setShowConfirmation(true);
    } catch {
      setSubmitError('Failed to verify proposal status.');
    } finally {
      setSubmitting(false);
    }
  };

  const handleConfirmSend = async () => {
    if (!selectedProposalId) return;

    try {
      setSubmitting(true);
      setSubmitError(null);

      await showProposalService.sendProposalToCustomer(selectedProposalId);
      
      setSuccess(true);
      setShowConfirmation(false);
      
      setTimeout(() => navigate('/proposals'), 2000);
    } catch {
      setSubmitError('Failed to send proposal to customer.');
      setShowConfirmation(false);
    } finally {
      setSubmitting(false);
    }
  };

  const handleCancelConfirmation = () => {
    setShowConfirmation(false);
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

  if (proposals.length === 0) {
    return (
        <div className="p-6 max-w-3xl mx-auto">
          <h1 className="text-2xl font-bold mb-6">Send Proposal to Customer</h1>
          <div className="alert alert-warning">
            There are no available proposals in DRAFT status.
          </div>
          <button 
            className="btn mt-4" 
            onClick={() => navigate('/proposals')}
          >
            Back to Proposals
          </button>
        </div>

    );
  }

  return (
      <div className="p-6 max-w-3xl mx-auto">
        <h1 className="text-2xl font-bold mb-6">Send Proposal to Customer</h1>

        {fetchError && <div className="alert alert-error mb-4">{fetchError}</div>}
        {submitError && <div className="alert alert-error mb-4">{submitError}</div>}
        {success && <div className="alert alert-success mb-4">Document successfully sent to customer!</div>}

        {!showConfirmation ? (
          <div className="space-y-6">
            {/* Proposal Selection */}
            <div>
              <label className="block font-medium mb-1">Select Proposal *</label>
              <select
                className="select select-bordered w-full"
                value={selectedProposalId}
                onChange={e => setSelectedProposalId(e.target.value)}
                required
              >
                <option value="">Select a proposal</option>
                {proposals.map(p => (
                  <option key={p.id} value={p.id}>
                    {p.id} — {p.status}
                  </option>
                ))}
              </select>
            </div>

            {/* Proposal Details */}
            {selectedProposal && (
              <div className="bg-gray-50 p-4 rounded-md">
                <h3 className="font-medium text-gray-800 mb-2">Proposal Details</h3>
                <div className="grid grid-cols-2 gap-4 text-sm">
                  <div>
                    <span className="text-gray-500">Customer ID:</span> {selectedProposal.customerId || 'N/A'}
                  </div>
                  <div>
                    <span className="text-gray-500">Status:</span> {selectedProposal.status}
                  </div>
                  <div>
                    <span className="text-gray-500">Creation Date:</span> {selectedProposal.createdAt}
                  </div>
                  <div>
                    <span className="text-gray-500">Document:</span> {selectedProposal.document ? 'Available' : 'Not Generated'}
                  </div>
                </div>
              </div>
            )}

            <div className="flex justify-end gap-4 pt-4">
              <button 
                type="button" 
                className="btn" 
                onClick={() => navigate(-1)} 
                disabled={submitting}
              >
                Cancel
              </button>
              <button
                type="button"
                className={`btn btn-primary ${submitting ? 'loading' : ''}`}
                onClick={handleSelectProposal}
                disabled={submitting || !selectedProposalId}
              >
                {submitting ? 'Checking…' : 'Send Proposal'}
              </button>
            </div>
          </div>
        ) : (
          /* Confirmation Dialog */
          <div className="space-y-6">
            <div className="bg-blue-50 p-4 rounded-md">
              <h3 className="font-medium text-blue-800 mb-2">Document to be sent:</h3>
              <div className="text-sm text-blue-700 bg-white p-3 rounded border max-h-40 overflow-y-auto">
                {selectedProposal?.document?.document || 'Document content preview...'}
              </div>
            </div>

            <div className="bg-yellow-50 p-4 rounded-md">
              <p className="text-yellow-800 font-medium">
                Are you sure you want to send this document to the customer?
              </p>
              <p className="text-yellow-700 text-sm mt-1">
                This action will send the proposal document to all customer representatives.
              </p>
            </div>

            <div className="flex justify-end gap-4 pt-4">
              <button 
                type="button" 
                className="btn" 
                onClick={handleCancelConfirmation}
                disabled={submitting}
              >
                No, Cancel
              </button>
              <button
                type="button"
                className={`btn btn-primary ${submitting ? 'loading' : ''}`}
                onClick={handleConfirmSend}
                disabled={submitting}
              >
                {submitting ? 'Sending…' : 'Yes, Send Document'}
              </button>
            </div>
          </div>
        )}
      </div>
  );
};

export default SendProposal;