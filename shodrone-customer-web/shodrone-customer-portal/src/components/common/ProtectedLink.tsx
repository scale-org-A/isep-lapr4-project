'use client';

import { ReactNode } from 'react';
import { useRouter } from 'next/navigation';
import { useAuth } from '@/lib/hooks/useAuth';

interface ProtectedLinkProps {
  href: string;
  children: ReactNode;
  className?: string;
  onClick?: () => void;
}

/**
 * A component that redirects to the login page if the user is not authenticated
 * Otherwise, it navigates to the specified href
 */
export default function ProtectedLink({ href, children, className, onClick }: ProtectedLinkProps) {
  const { token } = useAuth();
  const router = useRouter();

  const handleClick = (e: React.MouseEvent) => {
    e.preventDefault();
    
    if (onClick) {
      onClick();
    }
    
    if (token) {
      // User is authenticated, navigate to the requested page
      router.push(href);
    } else {
      // User is not authenticated, redirect to login
      console.log('User not authenticated, redirecting to login');
      router.push('/auth/login');
    }
  };

  return (
    <a 
      href={href} 
      onClick={handleClick}
      className={className}
    >
      {children}
    </a>
  );
}
