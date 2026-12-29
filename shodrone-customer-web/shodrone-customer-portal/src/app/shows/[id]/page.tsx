'use client';

import { useState, useEffect } from 'react';
import { useRouter } from 'next/navigation';
import Link from 'next/link';
import { useAuth } from '@/lib/hooks/useAuth';
import MainLayout from '@/components/layout/MainLayout';
import { getShowById } from '@/lib/api/shows';
import type { Show } from '@/lib/api/shows';

function ShowDetailPage({ params }: { params: { id: string } }) {
  const [show, setShow] = useState<Show | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const { token } = useAuth();
  const router = useRouter();

  useEffect(() => {
    // Redirect to login if not authenticated
    if (!token && !isLoading) {
      router.push('/auth/login');
      return;
    }

    async function fetchShow() {
      if (!token) return;
      
      try {
        setIsLoading(true);
        const data = await getShowById(token, params.id);
        setShow(data);
        setError(null);
      } catch (err) {
        setError('Failed to load show details. Please try again later.');
        console.error('Error fetching show:', err);
      } finally {
        setIsLoading(false);
      }
    }

    fetchShow();
  }, [token, params.id, router, isLoading]);

  function formatDate(dateString: string) {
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

  function getStatusBadgeClass(status: string) {
    switch (status) {
      case 'SCHEDULED':
        return 'badge-info';
      case 'COMPLETED':
        return 'badge-success';
      case 'CANCELLED':
        return 'badge-error';
      default:
        return 'badge-warning';
    }
  }

  if (isLoading) {
    return (
      <MainLayout>
        <div className="container mx-auto px-4 py-8">
          <div className="flex justify-center items-center h-64">
            <span className="loading loading-spinner loading-lg text-primary"></span>
          </div>
        </div>
      </MainLayout>
    );
  }

  if (error || !show) {
    return (
      <MainLayout>
        <div className="container mx-auto px-4 py-8">
          <div className="alert alert-error">
            <svg xmlns="http://www.w3.org/2000/svg" className="stroke-current shrink-0 h-6 w-6" fill="none" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
            <span>{error || 'Show not found'}</span>
          </div>
          <div className="text-center mt-8">
            <Link href="/shows" className="btn btn-primary">
              Back to Shows
            </Link>
          </div>
        </div>
      </MainLayout>
    );
  }

  return (
    <MainLayout>
      <div className="container mx-auto px-4 py-8">
        <div className="mb-6">
          <Link href="/shows" className="btn btn-ghost btn-sm">
            ← Back to Shows
          </Link>
        </div>
        
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
          {/* Main Content */}
          <div className="lg:col-span-2">
            <div className="card bg-base-100 shadow-xl">
              <div className="card-body">
                <div className="flex flex-col md:flex-row md:justify-between md:items-start gap-4">
                  <h1 className="text-3xl font-bold">{show.title}</h1>
                  <div className={`badge ${getStatusBadgeClass(show.status)} p-3 text-sm`}>
                    {show.status}
                  </div>
                </div>
                
                <div className="divider"></div>
                
                <div className="mb-6">
                  <h2 className="text-xl font-semibold mb-2">Description</h2>
                  <p>{show.description}</p>
                </div>
                
                <div className="mb-6">
                  <h2 className="text-xl font-semibold mb-2">Show Figures</h2>
                  {show.figures && show.figures.length > 0 ? (
                    <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                      {show.figures.map((figure) => (
                        <div key={figure.id} className="card bg-base-200">
                          <div className="card-body p-4">
                            <h3 className="card-title text-lg">{figure.name}</h3>
                            <p className="text-sm">{figure.description}</p>
                            <p className="text-sm text-gray-500">
                              Duration: {formatDuration(figure.duration)}
                            </p>
                          </div>
                        </div>
                      ))}
                    </div>
                  ) : (
                    <p className="text-gray-500">No figures available for this show.</p>
                  )}
                </div>
                
                <div className="mb-6">
                  <h2 className="text-xl font-semibold mb-2">Drone Models Used</h2>
                  {show.droneModels && show.droneModels.length > 0 ? (
                    <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                      {show.droneModels.map((model) => (
                        <div key={model.id} className="card bg-base-200">
                          <div className="card-body p-4">
                            <h3 className="card-title text-lg">{model.name}</h3>
                            <p className="text-sm">{model.description}</p>
                            <div className="collapse collapse-arrow">
                              <input type="checkbox" /> 
                              <div className="collapse-title text-sm font-medium">
                                View Specifications
                              </div>
                              <div className="collapse-content"> 
                                <p className="text-sm">{model.specifications}</p>
                              </div>
                            </div>
                          </div>
                        </div>
                      ))}
                    </div>
                  ) : (
                    <p className="text-gray-500">No drone models available for this show.</p>
                  )}
                </div>
              </div>
            </div>
          </div>
          
          {/* Sidebar */}
          <div>
            <div className="card bg-base-100 shadow-xl mb-6">
              <div className="card-body">
                <h2 className="card-title">Show Details</h2>
                
                <div className="mt-4 space-y-4">
                  <div>
                    <p className="text-sm text-gray-500">Date & Time</p>
                    <p className="font-semibold">{formatDate(show.showDate)}</p>
                  </div>
                  
                  <div>
                    <p className="text-sm text-gray-500">Location</p>
                    <p className="font-semibold">{show.location}</p>
                  </div>
                  
                  <div>
                    <p className="text-sm text-gray-500">Duration</p>
                    <p className="font-semibold">{formatDuration(show.duration)}</p>
                  </div>
                  
                  <div>
                    <p className="text-sm text-gray-500">Status</p>
                    <div className={`badge ${getStatusBadgeClass(show.status)}`}>
                      {show.status}
                    </div>
                  </div>
                </div>
                
                {show.status === 'SCHEDULED' && (
                  <div className="card-actions mt-6">
                    <button className="btn btn-outline btn-primary w-full">
                      Contact Support
                    </button>
                  </div>
                )}
              </div>
            </div>
            
            {/* Weather Information Card - This would be integrated with a weather API in a real implementation */}
            {show.status === 'SCHEDULED' && new Date(show.showDate) > new Date() && (
              <div className="card bg-base-100 shadow-xl">
                <div className="card-body">
                  <h2 className="card-title">Weather Forecast</h2>
                  <p className="text-sm text-gray-500">
                    Weather data would be displayed here in a real implementation.
                  </p>
                </div>
              </div>
            )}
          </div>
        </div>
      </div>
    </MainLayout>
  );
}

export default ShowDetailPage;
