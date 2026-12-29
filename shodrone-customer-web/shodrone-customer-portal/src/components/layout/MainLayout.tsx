'use client';

import { useEffect, useState } from 'react';
import Navbar from './Navbar';
import Footer from './Footer';
import { useAuth } from '@/lib/hooks/useAuth';

function MainLayout({ children }: { children: React.ReactNode }) {
  const { token } = useAuth();
  const [isClient, setIsClient] = useState(false);

  useEffect(() => {
    setIsClient(true);
  }, []);

  return (
    <div className="flex flex-col min-h-screen">
      <Navbar />
      <main className="flex-grow">
        {children}
      </main>
      {/* Only show footer for non-authenticated users */}
      {isClient && !token && <Footer />}
    </div>
  );
}

export default MainLayout;
