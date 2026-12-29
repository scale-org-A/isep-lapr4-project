'use client';

import { useState, useEffect } from 'react';
import { useRouter, useParams } from 'next/navigation';
import Link from 'next/link';
import Image from 'next/image';
import { useAuth } from '@/lib/hooks/useAuth';
import MainLayout from '@/components/layout/MainLayout';
import { getShowProposalById, acceptProposal, rejectProposal } from '@/lib/api/proposals';
import type { ShowProposal } from '@/lib/api/proposals';
import { showProposalStatuses } from '@/lib/constants';
import LoadingSpinner from '@/components/LoadingSpinner';

// Using the standard ShowProposal interface from the API

// Video Player Component
interface VideoPlayerProps {
  videoUrl: string;
  description?: string;
}

function VideoPlayer({ videoUrl, description }: VideoPlayerProps) {
  const [videoError, setVideoError] = useState(false);
  const [isLoading, setIsLoading] = useState(true);

  const handleVideoError = () => {
    setVideoError(true);
    setIsLoading(false);
  };

  const handleVideoLoad = () => {
    setIsLoading(false);
    setVideoError(false);
  };

  if (videoError) {
    return (
      <div className="bg-gradient-to-br from-gray-50 to-gray-100 rounded-2xl p-12 text-center border border-gray-200">
        <div className="w-16 h-16 bg-gray-200 rounded-full flex items-center justify-center mx-auto mb-4">
          <svg className="w-8 h-8 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
          </svg>
        </div>
        <h4 className="text-lg font-semibold text-gray-900 mb-2">Video Preview Unavailable</h4>
        <p className="text-gray-600">The video file could not be loaded at this time</p>
      </div>
    );
  }

  return (
    <div className="relative">
      {isLoading && (
        <div className="absolute inset-0 bg-gradient-to-br from-gray-50 to-gray-100 rounded-2xl flex items-center justify-center z-10">
          <div className="text-center">
            <div className="w-12 h-12 border-4 border-indigo-200 border-t-indigo-600 rounded-full animate-spin mx-auto mb-4"></div>
            <p className="text-gray-600">Loading video...</p>
          </div>
        </div>
      )}
      <video
        className="w-full rounded-2xl shadow-lg border border-gray-200"
        controls
        preload="metadata"
        onError={handleVideoError}
        onLoadedData={handleVideoLoad}
        onCanPlay={handleVideoLoad}
        style={{ maxHeight: '400px' }}
      >
        <source src={videoUrl} type="video/mp4" />
        Your browser does not support the video tag.
      </video>
      {description && (
        <p className="text-sm text-gray-600 mt-4 text-center bg-gray-50 p-3 rounded-lg">{description}</p>
      )}
    </div>
  );
}

function ProposalDetailPage() {
  const [proposal, setProposal] = useState<ShowProposal | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [feedback, setFeedback] = useState('');
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [showFeedbackModal, setShowFeedbackModal] = useState(false);
  const [actionType, setActionType] = useState<'accept' | 'reject' | null>(null);
  const [successMessage, setSuccessMessage] = useState<string | null>(null);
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

  function formatDate(dateString: string) {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'long',
      day: 'numeric',
    });
  }

  function formatDateTime(dateString: string) {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'long',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    });
  }

  function formatDuration(minutes: number) {
    const hours = Math.floor(minutes / 60);
    const mins = minutes % 60;
    
    if (hours > 0) {
      return `${hours} hour${hours > 1 ? 's' : ''} ${mins > 0 ? `${mins} minute${mins > 1 ? 's' : ''}` : ''}`;
    }
    
    return `${mins} minute${mins > 1 ? 's' : ''}`;
  }

  function getStatusConfig(status: string) {
    switch (status) {
      case 'ACCEPTEDBYCUSTOMER':
      case 'ACCEPTED':
        return { 
          class: 'bg-green-100 text-green-800 border-green-200', 
          label: 'Accepted',
          icon: '✓'
        }
      case 'WAITING':
      case 'PENDING':
        return { 
          class: 'bg-yellow-100 text-yellow-800 border-yellow-200', 
          label: 'Pending',
          icon: '⏳'
        }
      case 'REJECTED':
        return { 
          class: 'bg-red-100 text-red-800 border-red-200', 
          label: 'Rejected',
          icon: '✗'
        }
      default:
        return { 
          class: 'bg-blue-100 text-blue-800 border-blue-200', 
          label: status,
          icon: 'ℹ'
        }
    }
  }

  const handleOpenModal = (type: 'accept' | 'reject') => {
    setActionType(type);
    setShowFeedbackModal(true);
  };

  const handleCloseModal = () => {
    setShowFeedbackModal(false);
    setActionType(null);
    setFeedback('');
  };

  const handleSubmitAction = async () => {
    if (!token || !proposal || !actionType) return;
    
    setIsSubmitting(true);
    setError(null); // Clear any existing errors
    
    try {
      if (actionType === 'accept') {
        await acceptProposal(token, proposal.id, feedback);
      } else {
        await rejectProposal(token, proposal.id, feedback);
      }
      
      // Refresh the proposal data
      const updatedProposal = await getShowProposalById(token, proposal.id);
      setProposal(updatedProposal);
      
      handleCloseModal();
      
      // Show success message
      const successMsg = actionType === 'accept' 
        ? 'Proposal accepted successfully! Redirecting to proposals page...' 
        : 'Proposal rejected successfully! Redirecting to proposals page...';
      setSuccessMessage(successMsg);
      
      // Redirect to proposals page after successful action
      setTimeout(() => {
        router.push('/proposals');
      }, 2000); // Increased delay to allow user to see the success message
      
    } catch (err) {
      setError(`Failed to ${actionType} proposal. Please try again later.`);
      console.error(`Error ${actionType}ing proposal:`, err);
    } finally {
      setIsSubmitting(false);
    }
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
                    <img
                      src="/images/logo-compact.svg"
                      alt="ShoDrone"
                      className="w-12 h-12"
                    />
                  </div>
                </div>
                <h2 className="text-2xl font-bold text-gray-800 mb-3">Loading Proposal Details</h2>
                <p className="text-gray-600">Fetching your drone show proposal...</p>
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
                <h3 className="text-2xl font-bold text-red-900 mb-3">Error Loading Proposal</h3>
                <p className="text-red-700 mb-6">{error || 'Proposal not found'}</p>
                <div className="flex flex-col sm:flex-row gap-3 justify-center">
                  <Link 
                    href="/proposals" 
                    className="bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-700 hover:to-purple-700 text-white px-6 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105"
                  >
                    Back to Proposals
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

  const statusConfig = getStatusConfig(proposal.status);

  return (
    <MainLayout>
      <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-100">
        <div className="container mx-auto px-4 py-8">
          {/* Header with Breadcrumb */}
          <div className="mb-8">
            <Link 
              href="/proposals" 
              className="inline-flex items-center text-indigo-600 hover:text-indigo-800 font-medium transition-colors duration-200 mb-6"
            >
              <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
              </svg>
              Back to Proposals
            </Link>

            <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
              <div className="flex items-center justify-between mb-6">
                <div className="flex items-center space-x-4">
                  <div className="w-12 h-12 bg-gradient-to-br from-indigo-500 to-purple-500 rounded-xl flex items-center justify-center">
                    <img
                      src="/images/logo-compact.svg"
                      alt="ShoDrone"
                      className="w-7 h-7"
                    />
                  </div>
                  <div>
                    <h1 className="text-3xl font-bold text-gray-900">Proposal Details</h1>
                    <p className="text-gray-600">ID: {proposal.id.slice(0, 8)}...</p>
                  </div>
                </div>
                <span className={`inline-flex items-center px-4 py-2 rounded-full text-sm font-bold border ${statusConfig.class} shadow-sm`}>
                  <span className="mr-2">{statusConfig.icon}</span>
                  {statusConfig.label}
                </span>
              </div>

                             <div className="grid grid-cols-1 md:grid-cols-4 gap-6">
                 <div className="bg-blue-50 rounded-xl p-4 border border-blue-200">
                   <p className="text-sm font-medium text-blue-800 mb-1">Created</p>
                   <p className="text-blue-900 font-semibold">{formatDate(proposal.creationDate)}</p>
                 </div>
                 <div className="bg-green-50 rounded-xl p-4 border border-green-200">
                   <p className="text-sm font-medium text-green-800 mb-1">Show Date</p>
                   <p className="text-green-900 font-semibold">{formatDate(proposal.showRequest?.showDate || '')}</p>
                 </div>
                 <div className="bg-purple-50 rounded-xl p-4 border border-purple-200">
                   <p className="text-sm font-medium text-purple-800 mb-1">Total Drones</p>
                   <p className="text-purple-900 font-semibold">{proposal.totalDrones || 0}</p>
                 </div>
                 <div className="bg-orange-50 rounded-xl p-4 border border-orange-200">
                   <p className="text-sm font-medium text-orange-800 mb-1">Figures</p>
                   <p className="text-orange-900 font-semibold">{proposal.figures?.length || 0}</p>
                 </div>
               </div>
            </div>
          </div>
          
          {/* Success and Error Messages */}
          {successMessage && (
            <div className="mb-6">
              <div className="bg-green-50 border border-green-200 rounded-xl p-4 flex items-center">
                <div className="w-10 h-10 bg-green-100 rounded-full flex items-center justify-center mr-4">
                  <svg className="w-5 h-5 text-green-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M5 13l4 4L19 7" />
                  </svg>
                </div>
                <div className="flex-1">
                  <p className="text-green-800 font-medium">{successMessage}</p>
                </div>
              </div>
            </div>
          )}
          
          {error && (
            <div className="mb-6">
              <div className="bg-red-50 border border-red-200 rounded-xl p-4 flex items-center">
                <div className="w-10 h-10 bg-red-100 rounded-full flex items-center justify-center mr-4">
                  <svg className="w-5 h-5 text-red-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                  </svg>
                </div>
                <div className="flex-1">
                  <p className="text-red-800 font-medium">{error}</p>
                </div>
                <button 
                  onClick={() => setError(null)}
                  className="text-red-400 hover:text-red-600 transition-colors"
                >
                  <svg className="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 18L18 6M6 6l12 12" />
                  </svg>
                </button>
              </div>
            </div>
          )}
          
          <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
            {/* Main Content */}
            <div className="lg:col-span-2 space-y-8">
              {/* Description Section */}
              <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
                <h2 className="text-2xl font-bold text-gray-900 mb-6 flex items-center">
                  <svg className="w-6 h-6 mr-3 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M4 6h16M4 12h16M4 18h7" />
                  </svg>
                  Show Description
                </h2>
                <div className="bg-gray-50 rounded-xl p-6 border border-gray-200">
                  <p className="text-gray-800 leading-relaxed">{proposal.description}</p>
                </div>
              </div>

              {/* Figures Section */}
              <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
                <h2 className="text-2xl font-bold text-gray-900 mb-6 flex items-center">
                  <svg className="w-6 h-6 mr-3 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z" />
                  </svg>
                  Show Figures ({proposal.figures?.length || 0})
                </h2>
                {proposal.figures && proposal.figures.length > 0 ? (
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                    {proposal.figures.map((figure, index) => (
                      <div key={figure.id} className="bg-gradient-to-br from-indigo-50 to-purple-50 rounded-xl p-6 border border-indigo-200 hover:shadow-lg transition-all duration-200">
                        <div className="flex items-center justify-between mb-4">
                          <h3 className="text-lg font-bold text-indigo-900">{figure.name}</h3>
                          <span className="bg-indigo-600 text-white px-3 py-1 rounded-full text-sm font-medium">
                            #{index + 1}
                          </span>
                        </div>
                        <p className="text-gray-700 mb-4 leading-relaxed">{figure.description}</p>
                                                 <div className="flex items-center justify-between text-sm">
                           <span className="bg-white px-3 py-1 rounded-lg text-gray-600 border border-gray-200">
                             Code: {figure.code}
                           </span>
                           <span className="bg-white px-3 py-1 rounded-lg text-gray-600 border border-gray-200">
                             Duration: {formatDuration(figure.duration)}
                           </span>
                         </div>
                      </div>
                    ))}
                  </div>
                ) : (
                  <div className="bg-gray-50 rounded-xl p-12 text-center border border-gray-200">
                    <div className="w-16 h-16 bg-gray-200 rounded-full flex items-center justify-center mx-auto mb-4">
                      <svg className="w-8 h-8 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z" />
                      </svg>
                    </div>
                    <h4 className="text-lg font-semibold text-gray-900 mb-2">No Figures Available</h4>
                    <p className="text-gray-600">No performance figures have been defined for this show yet.</p>
                  </div>
                )}
              </div>


            </div>
            
            {/* Sidebar */}
            <div className="space-y-8">
              {/* Show Details */}
              <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
                <h2 className="text-xl font-bold text-gray-900 mb-6 flex items-center">
                  <svg className="w-5 h-5 mr-3 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                  </svg>
                  Show Information
                </h2>
                
                                 <div className="space-y-4">
                   <div className="bg-gray-50 rounded-lg p-4 border border-gray-200">
                     <p className="text-sm font-medium text-gray-600 mb-1">Show Date</p>
                     <p className="font-semibold text-gray-900">{formatDate(proposal.showRequest?.showDate || '')}</p>
                   </div>
                   
                   <div className="bg-gray-50 rounded-lg p-4 border border-gray-200">
                     <p className="text-sm font-medium text-gray-600 mb-1">Location</p>
                     <p className="font-semibold text-gray-900">{proposal.showRequest?.location || 'Not specified'}</p>
                   </div>
                   
                   <div className="bg-gray-50 rounded-lg p-4 border border-gray-200">
                     <p className="text-sm font-medium text-gray-600 mb-1">Duration</p>
                     <p className="font-semibold text-gray-900">{proposal.showRequest?.duration || 'Not specified'}</p>
                   </div>
                   
                   <div className="bg-gray-50 rounded-lg p-4 border border-gray-200">
                     <p className="text-sm font-medium text-gray-600 mb-1">Customer</p>
                     <p className="font-semibold text-gray-900">{proposal.showRequest?.customerName || 'Not specified'}</p>
                   </div>
                 </div>
              </div>

              {/* Video Section */}
              <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
                <h2 className="text-xl font-bold text-gray-900 mb-6 flex items-center">
                  <svg className="w-5 h-5 mr-3 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
                  </svg>
                  Simulation
                </h2>
                
                <div className="space-y-4">
                  <Link 
                    href={`/proposals/${proposal.id}/video`}
                    className="w-full bg-gradient-to-r from-purple-600 to-indigo-600 hover:from-purple-700 hover:to-indigo-700 text-white px-6 py-4 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105 shadow-lg flex items-center justify-center"
                  >
                    <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M14.828 14.828a4 4 0 01-5.656 0M15 10l4.553-2.276A1 1 0 0121 8.618v6.764a1 1 0 01-1.447.894L15 14M5 18h8a2 2 0 002-2V8a2 2 0 00-2-2H5a2 2 0 00-2 2v8a2 2 0 002 2z" />
                    </svg>
                    Simulation Video
                  </Link>
                </div>
              </div>

              {/* Actions */}
              {proposal.status === 'WAITING' && (
                <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-8">
                  <h2 className="text-xl font-bold text-gray-900 mb-6 flex items-center">
                    <svg className="w-5 h-5 mr-3 text-indigo-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 6V4m0 2a2 2 0 100 4m0-4a2 2 0 110 4m-6 8a2 2 0 100-4m0 4a2 2 0 100 4m0-4v2m0-6V4m6 6v10m6-2a2 2 0 100-4m0 4a2 2 0 100 4m0-4v2m0-6V4" />
                    </svg>
                    Actions
                  </h2>
                  
                  <div className="space-y-4">
                    <button 
                      className="w-full bg-gradient-to-r from-green-600 to-green-700 hover:from-green-700 hover:to-green-800 text-white px-6 py-4 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105 shadow-lg flex items-center justify-center"
                      onClick={() => handleOpenModal('accept')}
                    >
                      <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M5 13l4 4L19 7" />
                      </svg>
                      Accept Proposal
                    </button>
                    <button 
                      className="w-full bg-gradient-to-r from-red-600 to-red-700 hover:from-red-700 hover:to-red-800 text-white px-6 py-4 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105 shadow-lg flex items-center justify-center"
                      onClick={() => handleOpenModal('reject')}
                    >
                      <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M6 18L18 6M6 6l12 12" />
                      </svg>
                      Reject Proposal
                    </button>
                  </div>
                </div>
              )}
            </div>
          </div>
        </div>

        {/* Feedback Modal */}
        {showFeedbackModal && (
          <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center p-4 z-50">
            <div className="bg-white rounded-2xl shadow-2xl max-w-md w-full p-8">
              <h3 className="text-2xl font-bold text-gray-900 mb-4">
                {actionType === 'accept' ? 'Accept Proposal' : 'Reject Proposal'}
              </h3>
              <p className="text-gray-600 mb-6">
                {actionType === 'accept' 
                  ? 'Please provide any additional comments or feedback (optional):'
                  : 'Please provide a reason for rejecting this proposal:'}
              </p>
              <textarea 
                className="w-full border border-gray-300 rounded-xl p-4 focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 resize-none"
                placeholder="Your feedback..."
                value={feedback}
                onChange={(e) => setFeedback(e.target.value)}
                rows={4}
                required={actionType === 'reject'}
              />
              <div className="flex gap-4 mt-6">
                <button 
                  className="flex-1 border-2 border-gray-300 hover:border-gray-400 text-gray-700 px-6 py-3 rounded-xl font-semibold transition-all duration-200"
                  onClick={handleCloseModal}
                  disabled={isSubmitting}
                >
                  Cancel
                </button>
                <button 
                  className={`flex-1 text-white px-6 py-3 rounded-xl font-semibold transition-all duration-200 ${
                    actionType === 'accept' 
                      ? 'bg-gradient-to-r from-green-600 to-green-700 hover:from-green-700 hover:to-green-800' 
                      : 'bg-gradient-to-r from-red-600 to-red-700 hover:from-red-700 hover:to-red-800'
                  } ${isSubmitting ? 'opacity-50 cursor-not-allowed' : ''}`}
                  onClick={handleSubmitAction}
                  disabled={isSubmitting || (actionType === 'reject' && !feedback.trim())}
                >
                  {isSubmitting 
                    ? 'Submitting...' 
                    : actionType === 'accept' 
                      ? 'Confirm Acceptance' 
                      : 'Confirm Rejection'}
                </button>
              </div>
            </div>
          </div>
        )}
      </div>
    </MainLayout>
  );
}

export default ProposalDetailPage;
