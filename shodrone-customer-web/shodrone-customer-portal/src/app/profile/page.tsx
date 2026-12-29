'use client';

import { useState, useEffect } from 'react';
import { useRouter } from 'next/navigation';
import Image from 'next/image';
import MainLayout from '@/components/layout/MainLayout';
import { useAuth } from '@/lib/hooks/useAuth';

function ProfilePage() {
  // helper to derive display name
  const formatDisplayName = (u: any) => {
    if (!u) return '';
    if (u.firstName && u.lastName) {
      return `${u.firstName} ${u.lastName}`;
    }
    if (u.username) {
      return u.username
        .split(/[._]/)
        .map((part: string) => part.charAt(0).toUpperCase() + part.slice(1))
        .join(' ');
    }
    return '';
  }
  const { user, token, isLoading } = useAuth();
  const [isClient, setIsClient] = useState(false);
  const router = useRouter();

  useEffect(() => {
    setIsClient(true);
    
    // Redirect to login if not authenticated
    if (!token && !isLoading) {
      router.push('/auth/login');
    }
  }, [token, router, isLoading]);

  if (!isClient || isLoading) {
    return (
      <MainLayout>
        {/* Stars covering the entire page */}
        <div className="fixed inset-0 overflow-hidden opacity-30 pointer-events-none z-0">
          <div className="stars-container">
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
            <div className="star"></div>
          </div>
        </div>
        <div style={{ background: 'white', minHeight: '100vh' }}>
          <div className="container mx-auto px-4 py-8">
            <div className="flex justify-center items-center h-64">
              <span className="loading loading-spinner loading-lg text-primary"></span>
            </div>
          </div>
        </div>
      </MainLayout>
    );
  }

  if (!user) {
    return (
      <MainLayout>
        {/* Stars covering the entire page */}
        <div className="fixed inset-0 overflow-hidden opacity-30 pointer-events-none z-0">
        </div>
        <div style={{ background: 'white', minHeight: '100vh' }}>
          <div className="container mx-auto px-4 py-8">
            <div className="alert alert-error">
              <svg xmlns="http://www.w3.org/2000/svg" className="stroke-current shrink-0 h-6 w-6" fill="none" viewBox="0 0 24 24">
                <path strokeLinecap="round" strokeLinejoin="round" strokeWidth="2" d="M10 14l2-2m0 0l2-2m-2 2l-2-2m2 2l2 2m7-2a9 9 0 11-18 0 9 9 0 0118 0z" />
              </svg>
              <span>You must be logged in to view this page.</span>
            </div>
          </div>
        </div>
      </MainLayout>
    );
  }

  return (
    <MainLayout>
      {/* Stars covering the entire page */}
      <div className="fixed inset-0 overflow-hidden opacity-30 pointer-events-none z-0">
        <div className="stars-container">
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
          <div className="star"></div>
        </div>
      </div>
      <div style={{ background: 'white', minHeight: '100vh' }}>
        <div className="container mx-auto px-4 py-6 max-w-5xl" style={{ background: 'white', position: 'relative' }}>
          <h1 className="text-2xl font-bold mb-6 text-black">My Profile</h1>
          <div className="grid grid-cols-1 lg:grid-cols-4 gap-6">
            {/* Sidebar */}
            <div className="lg:col-span-1">
              <div className="rounded-2xl bg-white border border-gray-300 shadow-lg overflow-hidden hover:border-[#007bff] transition-all duration-300">
                <div className="p-6 items-center text-center">
                  <div className="bg-gradient-to-r from-[#007bff]/20 to-[#39FF14]/10 p-4 rounded-xl mb-4">
                    <h2 className="text-xl font-bold text-black mb-1">{formatDisplayName(user)}</h2>
                    <p className="text-sm text-gray-600">Customer Representative</p>
                  </div>
                  <div className="flex justify-center space-x-2 mt-3">
                    <div className="w-2 h-2 rounded-full bg-[#007bff] animate-pulse"></div>
                    <div className="w-2 h-2 rounded-full bg-[#39FF14] animate-pulse delay-100"></div>
                    <div className="w-2 h-2 rounded-full bg-[#FF5500] animate-pulse delay-200"></div>
                  </div>
                </div>
              </div>
            </div>
            
            {/* Main Content */}
            <div className="lg:col-span-3">
              <div className="rounded-2xl bg-white border border-gray-300 shadow-lg overflow-hidden hover:border-[#007bff] transition-all duration-300">
                <div className="p-6">
                  <div className="flex items-center mb-6">
                    <div className="h-6 w-1 bg-gradient-to-b from-[#007bff] to-[#39FF14] rounded-full mr-3"></div>
                    <h2 className="text-xl font-bold text-black">Account Information</h2>
                  </div>
                  
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-6">
                    <div className="form-control bg-gray-50 rounded-xl p-4 border border-gray-300">
                      <label className="label py-1">
                        <span className="label-text text-sm font-medium text-gray-700">Username: </span>
                      </label>
                      <div className="flex items-center">
                        <span className="text-black font-medium">{user.username || ''}</span>
                      </div>
                    </div>
                    
                    <div className="form-control bg-gray-50 rounded-xl p-4 border border-gray-300">
                      <label className="label py-1">
                        <span className="label-text text-sm font-medium text-gray-700">Email: </span>
                      </label>
                      <div className="flex items-center">
                        <span className="text-black font-medium">{user.email || ''}</span>
                      </div>
                    </div>
                  </div>
                  
                  <div className="form-control bg-gray-50 rounded-xl p-4 border border-gray-300 mb-6">
                    <label className="label py-1">
                      <span className="label-text text-sm font-medium text-gray-700">Role: </span>
                    </label>
                    <div className="flex gap-2">
                      {user.roles && user.roles.map((role, index) => (
                        <span key={index} className="px-3 py-1 rounded-full bg-gradient-to-r from-[#007bff]/30 to-[#39FF14]/20 text-black text-sm border border-[#007bff]/30">{role}</span>
                      ))}
                    </div>
                  </div>
                  
                  <div className="h-px bg-gradient-to-r from-transparent via-gray-400 to-transparent my-6"></div>

                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </MainLayout>
  );
}

export default ProfilePage;
