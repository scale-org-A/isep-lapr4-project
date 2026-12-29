package shodrone.capp.config;

import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import infrastructure.authz.AuthenticationCredentialHandler;
import infrastructure.authz.CredentialHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AnonymousAuthenticationFilter;
import shodrone.base.infrastructure.persistence.RepositoryFactory;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.capp.resources.AuthResource;
import shodrone.capp.utils.CustomersPasswordPolicy;

import java.util.Map;

/**
 * Security configuration for the Customer Application.
 * 
 * This configuration provides comprehensive security setup similar to the core.restapp
 * including JWT token authentication and proper access control.
 * CORS is handled separately in WebConfig.java to avoid conflicts.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Main security filter chain configuration
     */
    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            CredentialHandler credHandler,
            RepositoryFactory rf,
            Map<String, AuthResource.UserData> tokenStore
    ) throws Exception {

        // 1) Configure EAPLI: user repository, password policy, encoder
        AuthzRegistry.configure(
            rf.users(),
            new CustomersPasswordPolicy(),
            new PlainTextEncoder()
        );

        http
            // 2) Enable CORS (uses global CORS configuration from WebConfig)
            .cors(cors -> cors.and())
            // 3) Disable CSRF for API usage
            .csrf(csrf -> csrf.disable())
            // 4) Configure session management for stateless JWT
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // 5) Add our custom token authentication filter
            .addFilterBefore(
                new TokenAuthenticationFilter(tokenStore),
                AnonymousAuthenticationFilter.class
            )

            // 6) Configure authorization rules
            .authorizeHttpRequests(authz -> authz
                // Allow OPTIONS requests for CORS
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                // Allow error handling
                .requestMatchers("/error").permitAll()
                // Allow authentication endpoints
                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/auth/logout").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/auth/validate").permitAll()
                // Allow health check endpoints
                .requestMatchers("/api/*/health").permitAll()
                // Allow video streaming
                .requestMatchers(HttpMethod.GET, "/api/videos/**").permitAll()
                
                // Customer-specific endpoints - require CUSTOMER_REPRESENTATIVE role
                .requestMatchers("/api/proposals/**")
                    .hasAnyAuthority("CUSTOMER_REPRESENTATIVE", "ADMIN")
                .requestMatchers("/api/showinfo/**")
                    .hasAnyAuthority("CUSTOMER_REPRESENTATIVE", "ADMIN")
                .requestMatchers("/api/shows/**")
                    .hasAnyAuthority("CUSTOMER_REPRESENTATIVE", "ADMIN")

                // All other requests require authentication
                .anyRequest().authenticated()
            )
            // 7) Disable form login
            .formLogin(form -> form.disable())
            // 8) Disable HTTP basic authentication
            .httpBasic(basic -> basic.disable());

        return http.build();
    }

    /**
     * Creates a CredentialHandler bean for authentication.
     */
    @Bean
    @Primary
    public CredentialHandler credentialHandler() {
        return new AuthenticationCredentialHandler();
    }

    /**
     * Creates a RepositoryFactory bean.
     */
    @Bean
    public RepositoryFactory repositoryFactory() {
        return PersistenceContext.repositories();
    }

    /**
     * Creates a token store for managing user sessions.
     */
    @Bean
    public Map<String, AuthResource.UserData> tokenStore() {
        return new java.util.concurrent.ConcurrentHashMap<>();
    }
}
