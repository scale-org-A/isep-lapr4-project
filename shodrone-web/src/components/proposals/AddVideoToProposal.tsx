import React, { useState, useEffect, useRef, Suspense } from 'react';
import { useNavigate } from 'react-router-dom';                   // ✅ useNavigate
import videoProposalService, { VideoUploadResponse } from '../../services/videoProposalService';
import { ShowProposal } from '../../services/proposalService';

interface AddVideoToProposalProps {}
const AddVideoToProposal: React.FC<AddVideoToProposalProps> = () => {
  const navigate = useNavigate();                                  // ✅

  const [isLoading, setIsLoading] = useState<boolean>(true);
  const [hasError, setHasError] = useState<boolean>(false);
  const [errorMessage, setErrorMessage] = useState<string>('');

  const [proposals, setProposals] = useState<ShowProposal[]>([]);
  const [selectedProposalId, setSelectedProposalId] = useState<string>('');
  const [description, setDescription] = useState<string>('');
  const [videoFile, setVideoFile] = useState<File | null>(null);
  const [videoPreview, setVideoPreview] = useState<string | null>(null);

  const [isSubmitting, setIsSubmitting] = useState<boolean>(false);
  const [isSuccess, setIsSuccess] = useState<boolean>(false);
  const [uploadResponse, setUploadResponse] = useState<VideoUploadResponse | null>(null);

  const fileInputRef = useRef<HTMLInputElement>(null);

  useEffect(() => {
    async function fetchProposals() {
      try {
        setIsLoading(true);
        setHasError(false);

        const proposalsData = await videoProposalService.getAvailableProposals();
        setProposals(proposalsData);
      } catch (error) {
        setHasError(true);
        setErrorMessage('Failed to load available proposals. Please try again later.');
        console.error('Error loading proposals:', error);
      } finally {
        setIsLoading(false);
      }
    }

    fetchProposals();
  }, []);

  function handleFileChange(e: React.ChangeEvent<HTMLInputElement>) {
    const files = e.target.files;
    if (!files || files.length === 0) {
      setVideoFile(null);
      setVideoPreview(null);
      return;
    }

    const file = files[0];
    setVideoFile(file);

    const previewUrl = URL.createObjectURL(file);
    setVideoPreview(previewUrl);

    return () => {
      URL.revokeObjectURL(previewUrl);
    };
  }

  async function handleSubmit(e: React.FormEvent) {
    e.preventDefault();

    if (!selectedProposalId || !videoFile || !description.trim()) {
      setHasError(true);
      setErrorMessage('Please fill in all required fields and select a video file.');
      return;
    }

    try {
      setIsSubmitting(true);
      setHasError(false);

      const response = await videoProposalService.uploadVideo(
        selectedProposalId,
        videoFile,
        description
      );

      setIsSuccess(true);
      setUploadResponse(response);

      // Limpar o formulário
      setSelectedProposalId('');
      setDescription('');
      setVideoFile(null);
      if (fileInputRef.current) {
        fileInputRef.current.value = '';
      }
    } catch (error) {
      setHasError(true);
      setErrorMessage('Failed to upload video. Please try again.');
      console.error('Error uploading video:', error);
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
      <h1 className="text-2xl font-bold mb-6">Add Video to Show Proposal</h1>

      {hasError && (
        <div className="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4" role="alert">
          <p>{errorMessage}</p>
        </div>
      )}

      {isSuccess && uploadResponse && (
        <div className="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4" role="alert">
          <p className="font-bold">Video uploaded successfully!</p>
          <div className="mt-2">
            <p>Proposal ID: {uploadResponse.proposalId}</p>
            <p>Video Description: {uploadResponse.videoDescription}</p>
            <p>Upload Date: {uploadResponse.uploadDate}</p>
          </div>
          {videoPreview && (
            <div className="mt-4">
              <h3 className="font-semibold mb-2">Video Preview:</h3>
              <video controls className="w-full max-w-md rounded shadow-md" src={videoPreview}>
                Your browser does not support the video tag.
              </video>
            </div>
          )}
        </div>
      )}

      {!isSuccess && (
        <form onSubmit={handleSubmit} className="bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="proposal">
              Show Proposal *
            </label>
            <select
              id="proposal"
              className="select select-bordered w-full"
              value={selectedProposalId}
              onChange={(e) => setSelectedProposalId(e.target.value)}
              disabled={isSubmitting}
              required
            >
              <option value="">Select a proposal</option>
              {proposals.map((proposal) => (
                <option key={proposal.id} value={proposal.id}>
                  {proposal.id} - {proposal.description.substring(0, 50)}…
                </option>
              ))}
            </select>
          </div>

          <div className="mb-4">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="videoFile">
              Video File *
            </label>
            <input
              id="videoFile"
              type="file"
              accept="video/*"
              className="file-input file-input-bordered w-full"
              onChange={handleFileChange}
              disabled={isSubmitting}
              ref={fileInputRef}
              required
            />
            <p className="text-xs text-gray-500 mt-1">
              Accepted formats: MP4, AVI, MOV, WMV, FLV. Maximum size: 100MB.
            </p>
          </div>

          {videoPreview && (
            <div className="mb-4">
              <label className="block text-gray-700 text-sm font-bold mb-2">Video Preview</label>
              <video controls className="w-full rounded shadow-sm" src={videoPreview}>
                Your browser does not support the video tag.
              </video>
            </div>
          )}

          <div className="mb-6">
            <label className="block text-gray-700 text-sm font-bold mb-2" htmlFor="description">
              Video Description *
            </label>
            <textarea
              id="description"
              className="textarea textarea-bordered w-full h-32"
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              disabled={isSubmitting}
              placeholder="Provide a description of the video content"
              required
            />
          </div>

          <div className="flex items-center justify-between">
            <button
              type="submit"
              className={`btn btn-primary ${isSubmitting ? 'loading' : ''}`}
              disabled={isSubmitting}
            >
              {isSubmitting ? 'Uploading…' : 'Upload Video'}
            </button>
            <button
              type="button"
              className="btn btn-outline"
              onClick={() => navigate(-1)}               // volta para a página anterior
              disabled={isSubmitting}
            >
              Cancel
            </button>
          </div>
        </form>
      )}
    </div>
  );
};

export default function AddVideoToProposalPage() {
  return (
    <Suspense
      fallback={
        <div className="flex justify-center items-center h-64">
          <div className="animate-spin rounded-full h-12 w-12 border-t-2 border-b-2 border-primary"></div>
        </div>
      }
    >
      <AddVideoToProposal />
    </Suspense>
  );
}
