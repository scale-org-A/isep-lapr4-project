'use client'

import { useState, useEffect, useRef } from 'react'
import Link from 'next/link'
import { useRouter } from 'next/navigation'
import { useAuth } from '@/lib/hooks/useAuth'
import MainLayout from '@/components/layout/MainLayout'
import ScheduledCalendar, {
  ScheduledShow,
} from '@/components/ScheduledCalendar'
import { getShowProposals, getScheduledShows } from '@/lib/api/proposals'
import type { ShowProposal } from '@/lib/api/proposals'

export default function ProposalsPage() {
  const [proposals, setProposals] = useState<ShowProposal[]>([])
  const [scheduled, setScheduled] = useState<ScheduledShow[]>([])
  const [isLoading, setIsLoading] = useState(true)
  const [isLoadingScheduled, setIsLoadingScheduled] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const [errorScheduled, setErrorScheduled] = useState<string | null>(null)
  const [fetchedProps, setFetchedProps] = useState(false)
  const [fetchedSched, setFetchedSched] = useState(false)
  const [activeTab, setActiveTab] = useState<'proposals' | 'scheduled'>('proposals')

  // Reset fetch flags when switching tabs to ensure fresh data
  const handleTabChange = (tab: 'proposals' | 'scheduled') => {
    console.log(`🔄 Switching to ${tab} tab`)
    setActiveTab(tab)
    if (tab === 'proposals' && !fetchedProps) {
      console.log('📋 Will fetch Show Proposals (WAITING status)')
    } else if (tab === 'scheduled' && !fetchedSched) {
      console.log('📅 Will fetch Scheduled Shows')
    } else {
      console.log(`✅ ${tab} data already loaded`)
    }
  }
  const { token } = useAuth()
  const router = useRouter()
  const timerRef = useRef<NodeJS.Timeout | null>(null)

  // redirect if not authenticated
  useEffect(() => {
    if (!isLoading && !token) {
      router.replace('/auth/login')
    }
  }, [isLoading, token, router])

  // fetch show proposals only when proposals tab is active
  useEffect(() => {
    if (token && activeTab === 'proposals' && !fetchedProps) {
      setFetchedProps(true)
      fetchProposals()
    }
  }, [token, activeTab, fetchedProps])

  // fetch scheduled shows only when scheduled tab is active
  useEffect(() => {
    if (token && activeTab === 'scheduled' && !fetchedSched) {
      setFetchedSched(true)
      fetchScheduled()
    }
  }, [token, activeTab, fetchedSched])

  const fetchProposals = async () => {
    if (!token) return
    if (timerRef.current) {
      clearTimeout(timerRef.current)
    }
    setIsLoading(true)
    const start = Date.now()
    console.log('🔄 Fetching Show Proposals (WAITING status) from /api/showproposal/waiting')
    try {
      const data = await getShowProposals(token)
      console.log('✅ Show Proposals fetched successfully:', data.length, 'proposals')
      const delay = 300 - (Date.now() - start)
      if (delay > 0) {
        timerRef.current = setTimeout(() => {
          setProposals(data)
          setError(null)
          setIsLoading(false)
        }, delay)
      } else {
        setProposals(data)
        setError(null)
        setIsLoading(false)
      }
    } catch (err) {
      console.error('❌ Failed to fetch Show Proposals:', err)
      setError('Failed to load proposals.')
      setIsLoading(false)
    }
  }

  const fetchScheduled = async () => {
    if (!token) return
    setIsLoadingScheduled(true)
    console.log('🔄 Fetching Scheduled Shows from /api/showproposal/scheduled')
    try {
      const data = await getScheduledShows(token)
      console.log('✅ Scheduled Shows fetched successfully:', data.length, 'shows')
      setScheduled(data)
      setErrorScheduled(null)
    } catch (err) {
      console.error('❌ Failed to fetch Scheduled Shows:', err)
      setErrorScheduled('Failed to load scheduled shows.')
    } finally {
      setIsLoadingScheduled(false)
    }
  }

  const formatDate = (d: string) =>
    new Date(d).toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'short',
      day: 'numeric',
    })

  const formatDateTime = (d: string) =>
    new Date(d).toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'long',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit',
    })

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
                <h2 className="text-2xl font-bold text-gray-800 mb-3">Loading Your Dashboard</h2>
                <p className="text-gray-600">Fetching your drone show proposals...</p>
                <div className="mt-6 w-64 bg-gray-200 rounded-full h-2 mx-auto">
                  <div className="bg-indigo-600 h-2 rounded-full animate-pulse" style={{ width: '60%' }}></div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </MainLayout>
    )
  }

  return (
    <MainLayout>
      <div className="min-h-screen bg-gradient-to-br from-slate-50 via-blue-50 to-indigo-100">
        <div className="container mx-auto px-4 py-8">
          {/* Enhanced Header Section */}
          <div className="text-center mb-12">
            <div className="flex items-center justify-center mb-6">
              <div className="w-16 h-16 bg-white rounded-2xl shadow-lg flex items-center justify-center mr-4">
                <img
                  src="/images/logo-compact.svg"
                  alt="ShoDrone"
                  className="w-10 h-10"
                />
              </div>
              <div className="text-left">
                <h1 className="text-4xl font-bold text-gray-900 mb-2">
                  Drone Show Management
                </h1>
                <p className="text-lg text-gray-600">
                  Your complete dashboard for proposals and scheduled shows
                </p>
              </div>
            </div>
          </div>

          {/* Enhanced Stats Cards */}
          <div className="grid grid-cols-1 md:grid-cols-4 gap-6 mb-8">
            <div className="bg-white rounded-2xl shadow-sm border border-gray-200 p-6 transform hover:scale-105 transition-all duration-200">
              <div className="flex items-center">
                <div className="w-12 h-12 bg-gradient-to-br from-blue-500 to-blue-600 rounded-xl flex items-center justify-center">
                  <svg className="w-6 h-6 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                  </svg>
                </div>
                <div className="ml-4">
                  <p className="text-sm font-medium text-gray-600">Total Proposals</p>
                  <p className="text-3xl font-bold text-gray-900">{proposals.length + scheduled.length}</p>
                </div>
              </div>
            </div>

            <div className="bg-white rounded-2xl shadow-sm border border-gray-200 p-6 transform hover:scale-105 transition-all duration-200">
              <div className="flex items-center">
                <div className="w-12 h-12 bg-gradient-to-br from-yellow-500 to-yellow-600 rounded-xl flex items-center justify-center">
                  <svg className="w-6 h-6 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                  </svg>
                </div>
                <div className="ml-4">
                  <p className="text-sm font-medium text-gray-600">Pending</p>
                  <p className="text-3xl font-bold text-gray-900">
                    {proposals.filter(p => p.status === 'WAITING' || p.status === 'PENDING').length}
                  </p>
                </div>
              </div>
            </div>

            <div className="bg-white rounded-2xl shadow-sm border border-gray-200 p-6 transform hover:scale-105 transition-all duration-200">
              <div className="flex items-center">
                <div className="w-12 h-12 bg-gradient-to-br from-purple-500 to-purple-600 rounded-xl flex items-center justify-center">
                  <svg className="w-6 h-6 text-white" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
                  </svg>
                </div>
                <div className="ml-4">
                  <p className="text-sm font-medium text-gray-600">Scheduled Shows</p>
                  <p className="text-3xl font-bold text-gray-900">{scheduled.length}</p>
                </div>
              </div>
            </div>
          </div>

          {/* Enhanced View Toggle */}
          <div className="flex justify-center mb-8">
            <div className="bg-white p-1.5 rounded-2xl shadow-lg border border-gray-200">
              <button
                onClick={() => handleTabChange('proposals')}
                className={`flex items-center px-8 py-3 rounded-xl font-semibold transition-all duration-300 ${
                  activeTab === 'proposals'
                    ? 'bg-gradient-to-r from-indigo-600 to-purple-600 text-white shadow-lg transform scale-105'
                    : 'text-gray-600 hover:text-gray-900 hover:bg-gray-50'
                }`}
              >
                <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" />
                </svg>
                Show Proposals
              </button>
              <button
                onClick={() => handleTabChange('scheduled')}
                className={`flex items-center px-8 py-3 rounded-xl font-semibold transition-all duration-300 ${
                  activeTab === 'scheduled'
                    ? 'bg-gradient-to-r from-indigo-600 to-purple-600 text-white shadow-lg transform scale-105'
                    : 'text-gray-600 hover:text-gray-900 hover:bg-gray-50'
                }`}
              >
                <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
                </svg>
                Show Scheduled
              </button>
            </div>
          </div>

          {/* Content based on active tab */}
          {activeTab === 'proposals' ? (
            <section>
              {error ? (
                <div className="bg-white rounded-2xl shadow-lg border border-red-200 p-8 text-center">
                  <div className="w-16 h-16 bg-red-100 rounded-full flex items-center justify-center mx-auto mb-6">
                    <svg className="w-8 h-8 text-red-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                      <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4m0 4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" />
                    </svg>
                  </div>
                  <h3 className="text-2xl font-bold text-red-900 mb-3">Error Loading Proposals</h3>
                  <p className="text-red-700 mb-6">{error}</p>
                  <button 
                    onClick={fetchProposals}
                    className="bg-gradient-to-r from-red-600 to-red-700 hover:from-red-700 hover:to-red-800 text-white px-8 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105"
                  >
                    Try Again
                  </button>
                </div>
              ) : proposals.length === 0 ? (
                <div className="bg-white rounded-2xl shadow-lg border border-gray-200 p-12 text-center">
                  <div className="w-20 h-20 bg-gray-100 rounded-full flex items-center justify-center mx-auto mb-8">
                    <img
                      src="/images/logo-compact.svg"
                      alt="ShoDrone"
                      className="w-12 h-12 opacity-50"
                    />
                  </div>
                  <h3 className="text-2xl font-bold text-gray-900 mb-4">No Proposals Yet</h3>
                  <p className="text-gray-600 mb-8 max-w-md mx-auto text-lg">
                    You don't have any drone show proposals at the moment. Contact your representative to create your first spectacular show.
                  </p>
                  <div className="flex justify-center space-x-4">
                    <button className="bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-700 hover:to-purple-700 text-white px-8 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105">
                      Contact CRM Collaborator
                    </button>
                    <button className="border-2 border-gray-300 hover:border-gray-400 text-gray-700 px-8 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105">
                      Learn More
                    </button>
                  </div>
                </div>
              ) : (
                <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
                  {proposals.map((proposal) => {
                    const statusConfig = getStatusConfig(proposal.status)
                    return (
                      <div
                        key={proposal.id}
                        className="bg-white rounded-2xl shadow-lg border border-gray-200 overflow-hidden hover:shadow-2xl transition-all duration-300 transform hover:-translate-y-2 group"
                      >
                        <div className="p-8">
                          <div className="flex items-start justify-between mb-6">
                            <div className="flex-1">
                              <h3 className="font-bold text-gray-900 mb-3 text-lg leading-tight group-hover:text-indigo-600 transition-colors duration-200">
                                {proposal.description}
                              </h3>
                              <p className="text-sm text-gray-500 flex items-center">
                                <svg className="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                  <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z" />
                                </svg>
                                {formatDateTime(proposal.showRequest?.showDate || proposal.creationDate)}
                              </p>
                            </div>
                            <span className={`inline-flex items-center px-3 py-1.5 rounded-full text-xs font-bold border ${statusConfig.class} shadow-sm`}>
                              <span className="mr-1.5 text-sm">{statusConfig.icon}</span>
                              {statusConfig.label}
                            </span>
                          </div>

                          <div className="flex items-center justify-between">
                            <div className="text-sm text-gray-500 bg-gray-50 px-3 py-1 rounded-lg">
                              ID: {proposal.id?.slice(0, 8)}...
                            </div>
                            <Link
                              href={`/proposals/${proposal.id}`}
                              className="inline-flex items-center px-6 py-3 bg-gradient-to-r from-indigo-600 to-purple-600 hover:from-indigo-700 hover:to-purple-700 text-white text-sm font-semibold rounded-xl transition-all duration-200 transform hover:scale-105 shadow-lg"
                            >
                              View Details
                              <svg className="ml-2 w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M9 5l7 7-7 7" />
                              </svg>
                            </Link>
                          </div>
                        </div>
                      </div>
                    )
                  })}
                </div>
              )}
            </section>
          ) : (
            <section>
              <ScheduledCalendar 
                events={scheduled} 
                isLoading={isLoadingScheduled}
              />
              {errorScheduled && (
                <div className="mt-6 bg-white rounded-2xl shadow-lg border border-red-200 p-6 text-center">
                  <h4 className="text-lg font-semibold text-red-900 mb-2">Error Loading Scheduled Shows</h4>
                  <p className="text-red-700 mb-4">{errorScheduled}</p>
                  <button 
                    onClick={fetchScheduled}
                    className="bg-gradient-to-r from-red-600 to-red-700 hover:from-red-700 hover:to-red-800 text-white px-6 py-3 rounded-xl font-semibold transition-all duration-200 transform hover:scale-105"
                  >
                    Retry Loading
                  </button>
                </div>
              )}
            </section>
          )}
        </div>
      </div>
    </MainLayout>
  )
}
