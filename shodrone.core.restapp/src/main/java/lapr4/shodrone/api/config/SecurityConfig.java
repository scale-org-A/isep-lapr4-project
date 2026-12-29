package lapr4.shodrone.api.config;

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
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import shodrone.base.infrastructure.persistence.RepositoryFactory;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;

import java.util.List;
import java.util.Map;

/**
 * Configuração de segurança (CORS, filtros, regras de acesso).
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    @Primary
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration cfg = new CorsConfiguration();
        cfg.setAllowedOrigins(List.of("http://localhost:3000"));
        cfg.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        cfg.setAllowedHeaders(List.of("*"));
        cfg.setExposedHeaders(List.of("Authorization"));
        cfg.setAllowCredentials(true);
        cfg.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", cfg);
        return source;
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            CorsConfigurationSource corsSource,
            CredentialHandler credHandler,
            RepositoryFactory rf,
            Map<String, lapr4.shodrone.api.controller.AuthResource.AuthInfo> tokenStore
    ) throws Exception {

        // 1) Configura EAPLI: repositório de utilizadores, política de passwords, encoder
        AuthzRegistry.configure(
            rf.users(),
            new NonCustomersPasswordPolicy(),
            new PlainTextEncoder()
        );

        http
            // 2) habilita CORS
            .cors(cors -> cors.configurationSource(corsSource))
            // 3) desabilita CSRF
            .csrf(csrf -> csrf.disable())
            // 4) define sessão stateless (JWT)
            .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            // 5) injeta o nosso filtro ANTES do AnonymousAuthenticationFilter
            .addFilterBefore(
                new TokenAuthenticationFilter(tokenStore),
                AnonymousAuthenticationFilter.class
            )

            // 6) regras de autorização:
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .requestMatchers("/error").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/auth/logout").permitAll()
                .requestMatchers(HttpMethod.GET,  "/api/auth/validate").permitAll()

                // Figure categories (SHOW_DESIGNER + ADMIN)
                .requestMatchers(HttpMethod.POST, "/api/figures/**")
                    .hasAnyAuthority("SHOW_DESIGNER", "ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/figurecategories/**")
                    .hasAnyAuthority("SHOW_DESIGNER", "ADMIN")
                .requestMatchers(HttpMethod.GET,  "/api/figurecategories/**")
                    .hasAnyAuthority("SHOW_DESIGNER", "ADMIN")
                .requestMatchers(HttpMethod.PUT,  "/api/figurecategories/**")
                    .hasAnyAuthority("SHOW_DESIGNER", "ADMIN")

                // Drone tech endpoints
                .requestMatchers("/api/drone-models/**")
                    .hasAnyAuthority("DRONE_TECH", "ADMIN")
                .requestMatchers("/api/drones/**")
                    .hasAnyAuthority("DRONE_TECH", "ADMIN")

                // CRM collaborator endpoints
                .requestMatchers("/api/customers/**")
                    .hasAnyAuthority("CRM_COLLABORATOR", "ADMIN")

                // CRM manager endpoints
                .requestMatchers("/api/show-requests/**")
                    .hasAnyAuthority("CRM_MANAGER", "ADMIN")
                .requestMatchers("/api/show-proposals/templates/**")
                    .hasAnyAuthority("CRM_MANAGER", "ADMIN")

                // todos os outros requerem autenticação
                .anyRequest().authenticated()
            )
            // 7) desabilita formLogin
            .formLogin(form -> form.disable())
            // 8) desabilita httpBasic
            .httpBasic(basic -> basic.disable());

        return http.build();
    }

    @Bean
    @Primary
    public CredentialHandler credentialHandler(RepositoryFactory repositoryFactory) {
        return new AuthenticationCredentialHandler();
    }
}
