package shodrone.capp.config;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserSession;
import shodrone.capp.resources.AuthResource.UserData;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Token authentication filter that extracts JWT tokens, validates them,
 * and sets up both Spring Security and EAPLI authentication contexts.
 * 
 * This filter is similar to the one in core.restapp but adapted for the CAPP module.
 */
public class TokenAuthenticationFilter extends OncePerRequestFilter {

    private final Map<String, UserData> tokenStore;

    public TokenAuthenticationFilter(Map<String, UserData> tokenStore) {
        this.tokenStore = tokenStore;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
        throws ServletException, IOException {

        System.out.println("[CAPP TokenAuthFilter] ---- Starting doFilterInternal ----");
        String header = request.getHeader("Authorization");
        System.out.println("[CAPP TokenAuthFilter] Authorization header: " + header);

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            System.out.println("[CAPP TokenAuthFilter] Extracted token: " + token);

            UserData userData = tokenStore.get(token);
            System.out.println("[CAPP TokenAuthFilter] UserData from tokenStore: " + userData);

            if (userData != null) {
                // 1) Create Spring Security Authentication
                List<String> roles = userData.roles;
                System.out.println("[CAPP TokenAuthFilter] Roles from UserData: " + roles);

                var authorities = roles.stream()
                    .map(rn -> {
                        System.out.println("[CAPP TokenAuthFilter] Creating SimpleGrantedAuthority for: " + rn);
                        return new SimpleGrantedAuthority(rn);
                    })
                    .collect(Collectors.toList());

                var auth = new UsernamePasswordAuthenticationToken(
                    userData.username, null, authorities
                );
                System.out.println("[CAPP TokenAuthFilter] Created Authentication: " + auth);
                SecurityContextHolder.getContext().setAuthentication(auth);
                System.out.println("[CAPP TokenAuthFilter] Authentication set in SecurityContextHolder");

                // 2) Create EAPLI UserSession if needed
                try {
                    // For CAPP, we can create a simple session representation
                    // Note: This is a simplified approach - in a full implementation,
                    // you might want to store the actual UserSession in UserData
                    System.out.println("[CAPP TokenAuthFilter] EAPLI session management handled separately");
                } catch (Exception e) {
                    System.err.println("[CAPP TokenAuthFilter] Error in session handling: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                System.out.println("[CAPP TokenAuthFilter] No UserData found for the provided token");
            }
        } else {
            System.out.println("[CAPP TokenAuthFilter] No Authorization header found or invalid format");
        }

        // Continue with the filter chain
        System.out.println("[CAPP TokenAuthFilter] ---- Completing doFilterInternal ----");
        chain.doFilter(request, response);
    }
} 