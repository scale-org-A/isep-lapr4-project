'use client';

import { useState, useEffect } from 'react';
import Link from 'next/link';
import { useRouter } from 'next/navigation';
import { useAuth } from '@/lib/hooks/useAuth';
import MainLayout from '@/components/layout/MainLayout';
import { getShows } from '@/lib/api/shows';
import type { ShowProposal } from '@/lib/api/proposals';

function ShowsPage() {
  const [shows, setShows] = useState<ShowProposal[]>([]);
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

    async function fetchShows() {
      if (!token) return;
      
      try {
        setIsLoading(true);
        // Get shows from API
        const data = await getShows(token);
        console.log('API response for shows:', data); // Debug log to see what's coming from the API
        
        // Always set shows to an empty array if data is falsy
        if (!data || !Array.isArray(data) || data.length === 0) {
          console.log('No shows found or empty array returned');
          setShows([]);
        } else {
          // Filter to only show proposals with ACCEPTED status
          const acceptedShows = data.filter(show => show.status === 'ACCEPTED');
          console.log('Accepted shows:', acceptedShows);
          setShows(acceptedShows);
        }
        setError(null);
      } catch (err) {
        setError('Failed to load shows. Please try again later.');
        console.error('Error fetching shows:', err);
      } finally {
        setIsLoading(false);
      }
    }

    fetchShows();
  }, [token, router, isLoading]);

  function formatDate(dateString: string) {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'long',
      day: 'numeric',
    });
  }

  function getStatusBadgeClass(status: string) {
    switch (status) {
      case 'SCHEDULED':
        return 'badge-info';
      case 'COMPLETED':
        return 'badge-success';
      case 'CANCELLED':
        return 'badge-error';
      case 'ACCEPTED':
        return 'badge-success';
      default:
        return 'badge-warning';
    }
  }
  
  function getStatusLabel(status: string) {
    switch (status) {
      case 'SCHEDULED':
        return 'Scheduled';
      case 'COMPLETED':
        return 'Completed';
      case 'CANCELLED':
        return 'Cancelled';
      case 'ACCEPTED':
        return 'Accepted';
      default:
        return status;
    }
  }

  // Filter shows into upcoming and past
  const upcomingShows = shows.filter(show => 
    new Date(show.showDate) > new Date()
  );
  
  const pastShows = shows.filter(show => 
    new Date(show.showDate) <= new Date()
  );

  return (
    <MainLayout>
      <div className="container mx-auto px-4 py-8">
        <h1 className="text-3xl font-bold mb-8">My Shows</h1>
        
        {isLoading ? (
          <div className="flex justify-center items-center h-64">
            <span className="loading loading-spinner loading-lg text-primary"></span>
          </div>
        ) : error ? (
          <div className="alert alert-error">
            <svg xmlns="http://www.w3.org/2000/svg" className="stroke-current shrink-0 h-6 w-6" fill="none" viewBox="0 0 24 24">
              <path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" />
            </svg>
            <span>{error}</span>
          </div>
        ) : !shows || shows.length === 0 ? (
          <div className="text-center py-12">
            <div className="flex flex-col items-center justify-center">
              <svg xmlns="http://www.w3.org/2000/svg" className="h-16 w-16 text-gray-400 mb-4" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M9.172 16.172a4 4 0 015.656 0M9 10h.01M15 10h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              <h3 className="text-xl font-semibold mb-4">No Shows Found</h3>
              <p className="text-gray-500 mb-6">You don't have any accepted show proposals at the moment. Check your pending proposals section for any shows waiting for your response.</p>
              <div className="flex gap-4">
                <Link href="/proposals" className="btn btn-primary">
                  View Pending Proposals
                </Link>
                <Link href="/dashboard" className="btn btn-outline">
                  Back to Dashboard
                </Link>
              </div>
            </div>
          </div>
        ) : (
          <div className="space-y-12">
            {/* Upcoming Shows */}
            <section>
              <h2 className="text-2xl font-semibold mb-4">Upcoming Shows</h2>
              {upcomingShows.length === 0 ? (
                <div className="text-center py-6 bg-base-200 rounded-lg">
                  <p className="text-gray-500">No upcoming shows scheduled.</p>
                </div>
              ) : (
                <div className="overflow-x-auto">
                  <table className="table w-full">
                    <thead>
                      <tr>
                        <th>Show Title</th>
                        <th>Date</th>
                        <th>Location</th>
                        <th>Status</th>
                        <th>Action</th>
                      </tr>
                    </thead>
                    <tbody>
                      {upcomingShows.map(show => (
                        <tr key={show.id}>
                          <td>{show.title}</td>
                          <td>{formatDate(show.showDate)}</td>
                          <td>{show.location}</td>
                          <td>
                            <div className={`badge ${getStatusBadgeClass(show.status)}`}>
                              {getStatusLabel(show.status)}
                            </div>
                          </td>
                          <td>
                            <Link 
                              href={`/shows/${show.id}`}
                              className="btn btn-sm btn-primary"
                            >
                              View Details
                            </Link>
                          </td>
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
              )}
            </section>
            
            {/* Past Shows */}
            <section>
              <h2 className="text-2xl font-semibold mb-4">Past Shows</h2>
              {pastShows.length === 0 ? (
                <div className="text-center py-6 bg-base-200 rounded-lg">
                  <p className="text-gray-500">No past shows found.</p>
                </div>
              ) : (
                <div className="overflow-x-auto">
                  <table className="table w-full">
                    <thead>
                      <tr>
                        <th>Show Title</th>
                        <th>Date</th>
                        <th>Location</th>
                        <th>Status</th>
                        <th>Action</th>
                      </tr>
                    </thead>
                    <tbody>
                      {pastShows.map(show => (
                        <tr key={show.id}>
                          <td>{show.title}</td>
                          <td>{formatDate(show.showDate)}</td>
                          <td>{show.location}</td>
                          <td>
                            <div className={`badge ${getStatusBadgeClass(show.status)}`}>
                              {getStatusLabel(show.status)}
                            </div>
                          </td>
                          <td>
                            <Link 
                              href={`/shows/${show.id}`}
                              className="btn btn-sm btn-outline"
                            >
                              View Details
                            </Link>
                          </td>
                        </tr>
                      ))}
                    </tbody>
                  </table>
                </div>
              )}
            </section>
          </div>
        )}
      </div>
    </MainLayout>
  );
}

export default ShowsPage;
