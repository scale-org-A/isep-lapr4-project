'use client';

import { useState, useEffect } from 'react';
import { useRouter, useParams } from 'next/navigation';
import Link from 'next/link';
import { useAuth } from '@/lib/hooks/useAuth';
import MainLayout from '@/components/layout/MainLayout';
import { getShowProposalById } from '@/lib/api/proposals';
import type { ShowProposal } from '@/lib/api/proposals';

const API_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080';

function ProposalVideoPage() {
  const [proposal, setProposal] = useState<ShowProposal | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [videoError, setVideoError] = useState(false);
  const [isVideoLoading, setIsVideoLoading] = useState(true);
  const { token } = useAuth();
  const router = useRouter();
  const params = useParams<{ id: string }>();
  const proposalId = params?.id;

  useEffect(() => {
    // Redirect to login if not authenticated
    if (!token && !isLoading) {
      router.push('/auth/login');
      return;
    }

    async function fetchProposal() {
      if (!token || !proposalId) return;
      
      try {
        setIsLoading(true);
        const data = await getShowProposalById(token, proposalId);
        setProposal(data);
        setError(null);
      } catch (err) {
        setError('Failed to load proposal details. Please try again later.');
        console.error('Error fetching proposal:', err);
      } finally {
        setIsLoading(false);
      }
    }

    fetchProposal();
  }, [token, proposalId, router, isLoading]);

  const handleVideoError = () => {
    setVideoError(true);
    setIsVideoLoading(false);
  };

  const handleVideoLoad = () => {
    setIsVideoLoading(false);
    setVideoError(false);
  };

  // Generate video URL using the VideoResource endpoint
  const getVideoUrl = (proposal: ShowProposal) => {
    if (!proposal.videoPath) {
      return null;
    }
    
    // Extract filename from videoPath
    const pathParts = proposal.videoPath.split('/');
    const filename = pathParts[pathParts.length - 1];
    
    return `${API_URL}/api/videos/${filename}`;
  };

  // Loading state
  if (isLoading) {
    return (
      <MainLayout>
        <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-100">
          <div className="container mx-auto px-4 py-8">
            <div className="flex items-center justify-center h-96">
              <div className="text-center">
                <div className="w-20 h-20 mx-auto mb-6 relative">
                  <div className="absolute inset-0 bg-indigo-200 rounded-full animate-ping opacity-75"></div>
                  <div className="relative bg-white rounded-full w-20 h-20 flex items-center justify-center shadow-lg">
                    <svg className="w-12 h-12 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
                    </svg>
                  </div>
                </div>
                <h2 className="text-2xl font-bold text-gray-800 mb-3">Loading Video</h2>
                <p className="text-gray-600">Preparing simulation video...</p>
                <div className="mt-6 w-64 bg-gray-200 rounded-full h-2 mx-auto">
                  <div className="bg-indigo-600 h-2 rounded-full animate-pulse" style={{ width: '60%' }}></div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </MainLayout>
    );
  }

  // Error state
  if (error || !proposal) {
    return (
      <MainLayout>
        <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-100">
          <div className="container mx-auto px-4 py-8">
            <div className="flex items-center justify-center h-96">
              <div className="bg-white rounded-2xl shadow-lg border border-red-200 p-12 text-center max-w-md">
                <div className="w-16 h-16 bg-red-100 rounded-full flex items-center justify-center mx-auto mb-6">
                  <svg className="w-8 h-8 text-red-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                  </svg>
                </div>
                <h3 className="text-2xl font-bold text-red-900 mb-3">Error Loading Video</h3>
                <p className="text-red-700 mb-6">{error || 'Proposal not found'}</p>
                <div className="flex flex-col sm:flex-row gap-3 justify-center">
                  <Link 
                    href={`/proposals/${proposalId}`}
                    className="bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-700 hover:to-purple-700 text-white px-6 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105"
                  >
                    Back to Proposal
                  </Link>
                  <button 
                    onClick={() => window.location.reload()}
                    className="border-2 border-gray-300 hover:border-gray-400 text-gray-700 px-6 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105"
                  >
                    Try Again
                  </button>
                </div>
              </div>
            </div>
          </div>
        </div>
      </MainLayout>
    );
  }

  const videoUrl = getVideoUrl(proposal);

  // Check if no video path is available
  if (!proposal.videoPath) {
    return (
      <MainLayout>
        <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-100">
          <div className="container mx-auto px-4 py-8">
            <div className="flex items-center justify-center h-96">
              <div className="bg-white rounded-2xl shadow-lg border border-orange-200 p-12 text-center max-w-md">
                <div className="w-16 h-16 bg-orange-100 rounded-full flex items-center justify-center mx-auto mb-6">
                  <svg className="w-8 h-8 text-orange-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
                  </svg>
                </div>
                <h3 className="text-2xl font-bold text-orange-900 mb-3">No Simulation Video Available</h3>
                <p className="text-orange-700 mb-6">This proposal doesn't have a simulation video attached yet.</p>
                <div className="flex flex-col sm:flex-row gap-3 justify-center">
                  <Link 
                    href={`/proposals/${proposalId}`}
                    className="bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-700 hover:to-purple-700 text-white px-6 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105"
                  >
                    Back to Proposal
                  </Link>
                </div>
              </div>
            </div>
          </div>
        </div>
      </MainLayout>
    );
  }

  return (
    <MainLayout>
      <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-100">
        <div className="container mx-auto px-4 py-8">
          {/* Header with Breadcrumb */}
          <div className="mb-8">
            <Link 
              href={`/proposals/${proposalId}`}
              className="inline-flex items-center text-indigo-600 hover:text-indigo-800 font-medium transition-colors duration-200 mb-6"
            >
              <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
              </svg>
              Back to Proposal
            </Link>

            <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
              <div className="flex items-center justify-between mb-6">
                <div className="flex items-center space-x-4">
                  <div className="w-12 h-12 bg-gradient-to-br from-indigo-500 to-purple-500 rounded-xl flex items-center justify-center">
                    <svg className="w-7 h-7 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
                    </svg>
                  </div>
                  <div>
                    <h1 className="text-3xl font-bold text-gray-900">Simulation Video</h1>
                    <p className="text-gray-600">Proposal: {proposal.id.slice(0, 8)}...</p>
                  </div>
                </div>
              </div>

              <div className="mb-6">
                <h2 className="text-lg font-semibold text-gray-900 mb-2">Show Description</h2>
                <p className="text-gray-700 bg-gray-50 p-4 rounded-lg">{proposal.description}</p>
                {proposal.videoDescription && (
                  <div className="mt-4">
                    <h3 className="text-md font-medium text-gray-900 mb-2">Video Description</h3>
                    <p className="text-gray-600 bg-blue-50 p-3 rounded-lg border border-blue-200">{proposal.videoDescription}</p>
                  </div>
                )}
              </div>
            </div>
          </div>

          {/* Video Section */}
          <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
            <h2 className="text-2xl font-bold text-gray-900 mb-6 flex items-center">
              <svg className="w-6 h-6 mr-3 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M14.828 14.828a4 4 0 01-5.656 0M9 10h1.586a1 1 0 00.707-.293l2.414-2.414a1 1 0 00.293-.707V6.586a1 1 0 00-.293-.707l-2.414-2.414A1 1 0 0010.586 3H9a1 1 0 00-1 1v6a1 1 0 001 1z" />
              </svg>
              Drone Show Simulation
            </h2>
            
            <div className="relative">
              {isVideoLoading && (
                <div className="absolute inset-0 bg-gradient-to-br from-gray-50 to-gray-100 rounded-2xl flex items-center justify-center z-10">
                  <div className="text-center">
                    <div className="w-16 h-16 border-4 border-indigo-200 border-t-indigo-600 rounded-full animate-spin mx-auto mb-4"></div>
                    <p className="text-gray-600 font-medium">Loading simulation video...</p>
                    <p className="text-gray-500 text-sm mt-2">This may take a moment</p>
                  </div>
                </div>
              )}
              
              {videoError ? (
                <div className="bg-gradient-to-br from-gray-50 to-gray-100 rounded-2xl p-16 text-center border border-gray-200">
                  <div className="w-20 h-20 bg-gray-200 rounded-full flex items-center justify-center mx-auto mb-6">
                    <svg className="w-10 h-10 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
                    </svg>
                  </div>
                  <h3 className="text-2xl font-bold text-gray-900 mb-4">Video Not Available</h3>
                  <p className="text-gray-600 mb-6">The simulation video could not be loaded at this time.</p>
                  <p className="text-gray-500 text-sm mb-8">This could be because:</p>
                  <div className="text-left max-w-md mx-auto">
                    <ul className="text-gray-500 text-sm space-y-2">
                      <li className="flex items-center">
                        <span className="w-2 h-2 bg-gray-300 rounded-full mr-3"></span>
                        The video file is still being processed
                      </li>
                      <li className="flex items-center">
                        <span className="w-2 h-2 bg-gray-300 rounded-full mr-3"></span>
                        The video has not been uploaded yet
                      </li>
                      <li className="flex items-center">
                        <span className="w-2 h-2 bg-gray-300 rounded-full mr-3"></span>
                        There's a temporary server issue
                      </li>
                    </ul>
                  </div>
                  <button 
                    onClick={() => {
                      setVideoError(false);
                      setIsVideoLoading(true);
                    }}
                    className="mt-8 bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-700 hover:to-purple-700 text-white px-6 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105"
                  >
                    Try Again
                  </button>
                </div>
              ) : (
                <video
                  className="w-full rounded-2xl shadow-lg border border-gray-200"
                  controls
                  preload="metadata"
                  onError={handleVideoError}
                  onLoadedData={handleVideoLoad}
                  onCanPlay={handleVideoLoad}
                  style={{ maxHeight: '70vh' }}
                >
                  <source src={videoUrl!} type="video/mp4" />
                  Your browser does not support the video tag.
                </video>
              )}
            </div>

            {/* Video Info */}
            <div className="mt-6 grid grid-cols-1 md:grid-cols-3 gap-4">
              <div className="bg-blue-50 rounded-xl p-4 border border-blue-200">
                <p className="text-sm font-medium text-blue-800 mb-1">Total Drones</p>
                <p className="text-blue-900 font-semibold text-lg">{proposal.totalDrones || 0}</p>
              </div>
              <div className="bg-green-50 rounded-xl p-4 border border-green-200">
                <p className="text-sm font-medium text-green-800 mb-1">Figures</p>
                <p className="text-green-900 font-semibold text-lg">{proposal.figures?.length || 0}</p>
              </div>
              <div className="bg-purple-50 rounded-xl p-4 border border-purple-200">
                <p className="text-sm font-medium text-purple-800 mb-1">Status</p>
                <p className="text-purple-900 font-semibold text-lg">{proposal.status}</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </MainLayout>
  );
}

export default ProposalVideoPage; 