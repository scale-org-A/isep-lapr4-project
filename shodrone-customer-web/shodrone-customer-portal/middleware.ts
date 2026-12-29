import { NextResponse } from 'next/server';
import type { NextRequest } from 'next/server';

// Define protected routes that require authentication
const protectedRoutes = ['/proposals', '/profile', '/shows'];

// Define public routes that don't require authentication
const publicRoutes = ['/auth/login', '/auth/forgot-password'];

// Define API routes that should be bypassed
const apiRoutes = ['/api'];

// Token validation function
async function validateTokenWithAPI(token: string): Promise<boolean> {
  try {
    const response = await fetch(`${process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080'}/api/auth/validate`, {
      method: 'GET',
      headers: {
        'Authorization': `Bearer ${token}`,
        'Content-Type': 'application/json',
      },
    });
    
    return response.ok;
  } catch (error) {
    console.error('Token validation error:', error);
    return false;
  }
}

export async function middleware(request: NextRequest) {
  const { pathname } = request.nextUrl;
  
  // Skip middleware for API routes, static files, and Next.js internals
  if (
    pathname.startsWith('/api') ||
    pathname.startsWith('/_next') ||
    pathname.startsWith('/favicon.ico') ||
    pathname.startsWith('/images') ||
    pathname.includes('.')
  ) {
    return NextResponse.next();
  }
  
  // Get token from cookies (preferred) or headers
  const token = request.cookies.get('token')?.value || 
                request.headers.get('authorization')?.replace('Bearer ', '');
  
  // Check if the current path is a protected route
  const isProtectedRoute = protectedRoutes.some(route => 
    pathname.startsWith(route)
  );
  
  // Check if the current path is a public route
  const isPublicRoute = publicRoutes.some(route => 
    pathname.startsWith(route)
  );
  
  // For protected routes, ensure we have a valid token
  if (isProtectedRoute) {
    if (!token) {
      // No token, redirect to login
    const loginUrl = new URL('/auth/login', request.url);
    loginUrl.searchParams.set('redirect', pathname);
    return NextResponse.redirect(loginUrl);
  }
  
    // We have a token, but we should validate it periodically
    // For performance, we can add a simple cache or rate limiting here
    // For now, we'll trust the token if it exists (client-side validation handles expiry)
    
    // Set the token in the response headers for the app to use
    const response = NextResponse.next();
    response.headers.set('x-auth-token', token);
    return response;
  }
  
  // For public routes, redirect to dashboard if already authenticated
  if (isPublicRoute && token) {
    // User is authenticated but trying to access login page
    // Redirect to proposals page
    return NextResponse.redirect(new URL('/proposals', request.url));
  }
  
  // Handle root path
  if (pathname === '/') {
    if (token) {
      // Authenticated user accessing root, redirect to proposals
      return NextResponse.redirect(new URL('/proposals', request.url));
    } else {
      // Unauthenticated user accessing root, redirect to login
    return NextResponse.redirect(new URL('/auth/login', request.url));
    }
  }
  
  // For all other routes, allow access
  return NextResponse.next();
}

// Configure which paths the middleware should run on
export const config = {
  matcher: [
    /*
     * Match all request paths except for the ones starting with:
     * - api (API routes)
     * - _next/static (static files)
     * - _next/image (image optimization files)
     * - favicon.ico (favicon file)
     * - images (public images)
     * - any file extension
     */
    '/((?!api|_next/static|_next/image|favicon.ico|images|.*\\.).*)',
  ],
}; 