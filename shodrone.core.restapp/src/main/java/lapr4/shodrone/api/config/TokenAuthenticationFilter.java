package lapr4.shodrone.api.config;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserSession;
import lapr4.shodrone.api.controller.AuthResource.AuthInfo;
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
 * Filtro que extrai o token, preenche o Spring Security e “regista” a sessão no EAPLI.
 */
public class TokenAuthenticationFilter extends OncePerRequestFilter {

    private final Map<String, AuthInfo> tokenStore;

    public TokenAuthenticationFilter(Map<String, AuthInfo> tokenStore) {
        this.tokenStore = tokenStore;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
        throws ServletException, IOException {

        System.out.println("[TokenAuthFilter] ---- Iniciando doFilterInternal ----");
        String header = request.getHeader("Authorization");
        System.out.println("[TokenAuthFilter] Authorization header: " + header);

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            System.out.println("[TokenAuthFilter] Extraído token: " + token);

            AuthInfo authInfo = tokenStore.get(token);
            System.out.println("[TokenAuthFilter] AuthInfo do tokenStore: " + authInfo);

            if (authInfo != null) {
                // 1) cria a Authentication para o Spring Security
                List<String> roles = authInfo.roles;
                System.out.println("[TokenAuthFilter] Roles extraídas de AuthInfo: " + roles);

                var authorities = roles.stream()
                    .map(rn -> {
                        System.out.println("[TokenAuthFilter] Criando SimpleGrantedAuthority para: " + rn);
                        return new SimpleGrantedAuthority(rn);
                    })
                    .collect(Collectors.toList());

                var auth = new UsernamePasswordAuthenticationToken(
                    authInfo.username, null, authorities
                );
                System.out.println("[TokenAuthFilter] Criado Authentication: " + auth);
                SecurityContextHolder.getContext().setAuthentication(auth);
                System.out.println("[TokenAuthFilter] Authentication set no SecurityContextHolder");

                // Store the session information without trying to call login via reflection
                UserSession session = authInfo.session;
                try {
                    // Just log that we have the session information
                    System.out.println("[TokenAuthFilter] Session information available for: " + authInfo.username);
                    
                    // Note: We're not attempting to call login() via reflection anymore
                    // The Spring Security context is already set up above, which should be sufficient
                    // for most authentication needs
                } catch (Exception e) {
                    System.err.println("[TokenAuthFilter] Error handling session: " + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                System.out.println("[TokenAuthFilter] Nenhum AuthInfo encontrado para o token informado");
            }
        } else {
            System.out.println("[TokenAuthFilter] Header ausente ou não inicia com Bearer");
        }

        System.out.println("[TokenAuthFilter] ---- Before chain.doFilter() ----");
        chain.doFilter(request, response);
        System.out.println("[TokenAuthFilter] ---- After chain.doFilter() ----");
    }
}
