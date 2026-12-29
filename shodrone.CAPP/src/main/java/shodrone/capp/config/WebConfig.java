package shodrone.capp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web configuration for the Customer Application.
 * 
 * This configuration provides web-related settings including CORS configuration.
 * Authentication is now handled by Spring Security instead of custom interceptors.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Configure CORS for all API endpoints.
     * This allows the frontend application to make requests to the backend API.
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // CORS for authenticated endpoints that need credentials
        registry.addMapping("/api/auth/**")
            .allowedOrigins(
                "http://localhost:3000", 
                "http://localhost:3001", 
                "http://localhost:3002", 
                "http://localhost:3003"
            )
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
            .allowedHeaders("*")
            .exposedHeaders("Authorization")
            .allowCredentials(true)
            .maxAge(3600);
            
        // CORS for show/proposal endpoints that need credentials
        registry.addMapping("/api/showinfo/**")
            .allowedOrigins(
                "http://localhost:3000", 
                "http://localhost:3001", 
                "http://localhost:3002", 
                "http://localhost:3003"
            )
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
            .allowedHeaders("*")
            .exposedHeaders("Authorization")
            .allowCredentials(true)
            .maxAge(3600);
            
        // CORS for proposal endpoints that need credentials
        registry.addMapping("/api/proposals/**")
            .allowedOrigins(
                "http://localhost:3000", 
                "http://localhost:3001", 
                "http://localhost:3002", 
                "http://localhost:3003"
            )
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
            .allowedHeaders("*")
            .exposedHeaders("Authorization")
            .allowCredentials(true)
            .maxAge(3600);
            
        // CORS for showproposal endpoints that need credentials (frontend uses these)
        registry.addMapping("/api/showproposal/**")
            .allowedOrigins(
                "http://localhost:3000", 
                "http://localhost:3001", 
                "http://localhost:3002", 
                "http://localhost:3003"
            )
            .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
            .allowedHeaders("*")
            .exposedHeaders("Authorization")
            .allowCredentials(true)
            .maxAge(3600);
            
        // CORS for video streaming without credentials
        registry.addMapping("/api/videos/**")
            .allowedOrigins("*")
            .allowedMethods("GET", "OPTIONS")
            .allowedHeaders("*")
            .allowCredentials(false)
            .maxAge(3600);
    }
} 