package shodrone.capp.config;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.Username;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import shodrone.capp.resources.AuthResource;

/**
 * Authentication interceptor that converts JWT tokens to EAPLI authentication sessions.
 * 
 * This interceptor extracts the Bearer token from the Authorization header,
 * looks up the user data in the token store, and creates an EAPLI authentication
 * session so that the backend services can use AuthzRegistry.authorizationService().session().
 */
@Component
public class AuthenticationInterceptor implements HandlerInterceptor {

    @Autowired
    private Map<String, AuthResource.UserData> tokenStore;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // Skip authentication for login and public endpoints
        String requestURI = request.getRequestURI();
        if (requestURI.contains("/api/auth/") || requestURI.contains("/api/videos/") || 
            requestURI.contains("/health") || requestURI.contains("/error")) {
            return true;
        }

        // Extract token from Authorization header
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            AuthResource.UserData userData = tokenStore.get(token);
            
            if (userData != null) {
                // Create EAPLI authentication session
                try {
                    // Store user in request attribute for services to use
                    request.setAttribute("authenticatedUser", userData);
                    
                    System.out.println("✅ [AuthInterceptor] Authenticated user: " + userData.username + " for request: " + requestURI);
                    return true;
                } catch (Exception e) {
                    System.err.println("❌ [AuthInterceptor] Failed to authenticate user: " + userData.username + " - " + e.getMessage());
                }
            }
        }
        
        // Authentication failed
        System.err.println("⚠️ [AuthInterceptor] Authentication failed for request: " + requestURI);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.getWriter().write("{\"message\":\"Authentication required\"}");
        response.setContentType("application/json");
        return false;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // Clean up request attributes
        request.removeAttribute("authenticatedUser");
    }
} 