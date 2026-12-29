import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import DashboardLayout from '../layouts/DashboardLayout';
import videoProposalService, {
  VideoUploadResponse,
} from '../../services/videoProposalService';
import { ShowProposal } from '../../services/proposalService';

const AddVideoToProposal: React.FC = () => {
  const nav = useNavigate();

  /* ───────────────────────────── REMOTE DATA ───────────────────────────── */
  const [proposals, setProposals] = useState<ShowProposal[]>([]);
  const [fetchError, setFetchError] = useState<string | null>(null);
  const [loadingProposals, setLoadingProposals] = useState(true);

  useEffect(() => {
    async function load() {
      try {
        const data = await videoProposalService.getAvailableProposals();
        setProposals(data);
      } catch {
        setFetchError('Failed to load available proposals.');
      } finally {
        setLoadingProposals(false);
      }
    }
    load();
  }, []);

  /* ────────────────────────────── FORM STATE ───────────────────────────── */
  const [selectedProposalId, setSelectedProposalId] = useState('');
  const [videoFile, setVideoFile] = useState<File | null>(null);
  const [description, setDescription] = useState('');

  const [submitError, setSubmitError] = useState<string | null>(null);
  const [submitting, setSubmitting] = useState(false);
  const [success, setSuccess] = useState<VideoUploadResponse | null>(null);

  /* ──────────────────────────────  SUBMIT  ─────────────────────────────── */
  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!selectedProposalId || !videoFile || !description.trim()) {
      setSubmitError('All fields are required.');
      return;
    }

    try {
      setSubmitting(true);
      const response = await videoProposalService.uploadVideo(
        selectedProposalId,
        videoFile,
        description,
      );
      setSuccess(response);
      setSelectedProposalId('');
      setVideoFile(null);
      setDescription('');
      setTimeout(() => nav('/proposals'), 1500);
    } catch {
      setSubmitError('Video upload failed.');
    } finally {
      setSubmitting(false);
    }
  };

  /* ──────────────────────────────── UI ─────────────────────────────────── */
  if (loadingProposals) {
    return (
      <DashboardLayout>
        <div className="flex justify-center items-center h-64">
          <span className="loading loading-spinner loading-lg" />
        </div>
      </DashboardLayout>
    );
  }

  return (
      <div className="p-6 max-w-3xl mx-auto">
        <h1 className="text-2xl font-bold mb-6">Add Video to Proposal</h1>

        {fetchError && <div className="alert alert-error mb-4">{fetchError}</div>}
        {submitError && <div className="alert alert-error mb-4">{submitError}</div>}
        {success && (
          <div className="alert alert-success mb-4">
            Video uploaded successfully!
          </div>
        )}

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
                  {p.id} — {p?.status ?? 'DRAFT'}
                </option>
              ))}
            </select>
          </div>

          {/* Video file */}
          <div>
            <label className="block font-medium mb-1">Video File *</label>
            <input
              type="file"
              accept="video/*"
              onChange={e => setVideoFile(e.target.files ? e.target.files[0] : null)}
              required
            />
          </div>

          {/* Description */}
          <div>
            <label className="block font-medium mb-1">Video Description *</label>
            <textarea
              className="textarea textarea-bordered w-full"
              rows={3}
              value={description}
              onChange={e => setDescription(e.target.value)}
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
              {submitting ? 'Uploading…' : 'Upload Video'}
            </button>
          </div>
        </form>
      </div>
  );
};

export default AddVideoToProposal;
