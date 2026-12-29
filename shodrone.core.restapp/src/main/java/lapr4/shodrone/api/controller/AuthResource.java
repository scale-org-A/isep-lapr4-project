package lapr4.shodrone.api.controller;

import infrastructure.authz.CredentialHandler;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserSession;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.infrastructure.authz.domain.model.Username;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import shodrone.base.infrastructure.persistence.RepositoryFactory;

import java.util.*;
import java.util.stream.Collectors;

/**
 * REST Controller para autenticação usando o CredentialHandler + EAPLI
 */
@RestController
@RequestMapping("/api/auth")
public class AuthResource {

    private final CredentialHandler credentialHandler;
    private final RepositoryFactory repositoryFactory;
    private final Map<String, AuthInfo> tokenStore;

    @Autowired
    public AuthResource(CredentialHandler credentialHandler,
                        RepositoryFactory repositoryFactory,
                        Map<String, AuthInfo> tokenStore) {
        this.credentialHandler = credentialHandler;
        this.repositoryFactory = repositoryFactory;
        this.tokenStore = tokenStore;
    }

    /**
     * DTO para o corpo JSON de login
     */
    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    /**
     * Informação que guardamos no tokenStore:
     * – username, lista de roles, UserSession e id
     */
    public static class AuthInfo {
        public final String username;
        public final List<String> roles;
        public final UserSession session;
        public final String email;
        public final int id;

        public AuthInfo(String username, List<String> roles, UserSession session, int id) {
            this.username = username;
            this.roles = roles;
            this.session = session;
            this.id = id;
            this.email = username + "@shodrone.com";
        }

        public Map<String, Object> toMap() {
            Map<String, Object> m = new HashMap<>();
            m.put("id", id);
            m.put("username", username);
            m.put("roles", roles);
            m.put("email", email);
            return m;
        }
    }

    /**
     * POST /api/auth/login
     * 1) Autentica no CredentialHandler (frontend)
     * 2) Autentica no EAPLI (UserSession)
     * 3) Gera token UUID e guarda no tokenStore
     * 4) Retorna JSON { token, user:{id,username,roles,email} }
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        String username = req.getUsername();
        String password = req.getPassword();

        System.out.println("▶️ [AuthResource] Iniciando login para user='" + username + "'");

        // 1) Autentica no CredentialHandler
        boolean frontendOk = credentialHandler.authenticated(username, password, new eapli.framework.infrastructure.authz.domain.model.Role[]{});
        System.out.println("   ↳ [AuthResource] credentialHandler.authenticated → " + frontendOk);
        if (!frontendOk) {
            System.out.println("❌ [AuthResource] Falha no CredentialHandler para user='" + username + "'");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body(Map.of("message", "Invalid username or password"));
        }
        System.out.println("🔐 [AuthResource] Autenticado no frontend: " + username);

        // 2) Autenticação no EAPLI (UserSession)
        Optional<UserSession> maybeSession = AuthzRegistry.authenticationService()
                                           .authenticate(username, password);
        if (maybeSession.isEmpty()) {
            System.out.println("❌ [AuthResource] Falha na autenticação EAPLI para user='" + username + "'");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body(Map.of("message", "EAPLI authentication failed"));
        }
        UserSession session = maybeSession.get();
        System.out.println("🔐 [AuthResource] Autenticação EAPLI sucedida. UserSession obtido → " + session);

        // 3) Gera token e armazena
        String token = UUID.randomUUID().toString();
        System.out.println("🔑 [AuthResource] Generated token → " + token);

        // 4) Vai buscar o SystemUser no repositório EAPLI
        var maybeUser = repositoryFactory
                            .users()
                            .ofIdentity(Username.valueOf(username));
        if (maybeUser.isEmpty()) {
            System.out.println("⚠️ [AuthResource] User '" + username + "' não encontrado no repositório");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body(Map.of("message", "User not found in repository"));
        }
        SystemUser sysUser = maybeUser.get();
        System.out.println("   ↳ [AuthResource] SystemUser carregado do repositório → " + sysUser.username());

        // 5) Extrai as roles (removendo possível prefixo "ROLE_")
        List<String> cleanRoles = sysUser.roleTypes().stream()
            .map(r -> {
                String n = r.toString();
                return n.startsWith("ROLE_") ? n.substring(5) : n;
            })
            .collect(Collectors.toList());
        System.out.println("🛡️ [AuthResource] Roles para '" + username + "' → " + cleanRoles);

        // 6) Armazena no tokenStore
        AuthInfo ai = new AuthInfo(
            sysUser.username().toString(),
            cleanRoles,
            session,
            sysUser.hashCode()  // ou outro identificador único que quiser usar
        );
        tokenStore.put(token, ai);
        System.out.println("💾 [AuthResource] Token armazenado → " + token + " => " + ai.username + " " + ai.roles);

        // 7) Monta o payload de resposta
        Map<String, Object> payload = new HashMap<>();
        payload.put("token", token);
        payload.put("user", ai.toMap());
        System.out.println("✅ [AuthResource] Login concluído, retornando payload ao cliente");
        return ResponseEntity.ok(payload);
    }

    /**
     * POST /api/auth/logout
     * Remove o token do tokenStore.
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout(
        @RequestHeader(value = "Authorization", required = false) String authHeader) {

        System.out.println("▶️ [AuthResource] Logout chamado");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            System.out.println("   ↳ [AuthResource] Removendo token → " + token);
            tokenStore.remove(token);
        }
        System.out.println("✅ [AuthResource] Logout concluído");
        return ResponseEntity.ok(Map.of("message", "Successfully logged out"));
    }

    /**
     * GET /api/auth/validate
     * Verifica se o token existe no tokenStore e devolve user info.
     */
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(
        @RequestHeader(value = "Authorization", required = false) String authHeader) {

        System.out.println("▶️ [AuthResource] Validate token chamado");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("❌ [AuthResource] Header inválido ou em falta para /validate");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body(Map.of("message", "Invalid or missing token"));
        }
        String token = authHeader.substring(7);
        AuthInfo authInfo = tokenStore.get(token);
        System.out.println("   ↳ [AuthResource] Buscando AuthInfo para token → " + token + " → " + authInfo);

        if (authInfo == null) {
            System.out.println("❌ [AuthResource] Token não encontrado ou expirado");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                 .body(Map.of("message", "Token expired or invalid"));
        }
        System.out.println("✅ [AuthResource] Token válido, devolvendo user info");
        return ResponseEntity.ok(authInfo.toMap());
    }
}
