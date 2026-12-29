package shodrone.capp.resources;

import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.Username;
import infrastructure.authz.CredentialHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import shodrone.base.infrastructure.persistence.RepositoryFactory;
import shodrone.base.user_management.domain.Roles;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * REST Controller for authentication operations in the ShoDrone Customer Application.
 * <p>
 * This controller handles user authentication, token validation, and logout operations.
 * It uses the CredentialHandler for authentication and maintains a token store for
 * managing user sessions. Only users with the CustomerRepresentative role are allowed
 * to authenticate through this controller.
 * </p>
 */
@RestController
@RequestMapping("/api/auth")
public class AuthResource {

    private final CredentialHandler credentialHandler;
    private final RepositoryFactory repositoryFactory;
    private final Map<String, UserData> tokenStore;

    // Only allow the CustomerRepresentative to Authenticate
    private final Role roleAllowed = Roles.CUSTOMER_REPRESENTATIVE;

    @Autowired
    public AuthResource(CredentialHandler credentialHandler,
                        RepositoryFactory repositoryFactory,
                        Map<String, UserData> tokenStore) {
        this.credentialHandler = credentialHandler;
        this.repositoryFactory = repositoryFactory;
        this.tokenStore = tokenStore;
    }
    /**
     * Data class for login requests
     */
    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
public static class UserData {
    public final String username;
    public final List<String> roles;
    public final String email;
    public final int id;

    public UserData(String username, List<String> roles, int id) {
        this.username = username;
        this.roles = roles;
        this.id = id;
        this.email = username + "@shodrone.com";
    }

    public Map<String,Object> toMap() {
        Map<String,Object> m = new HashMap<>();
        m.put("id", id);
        m.put("username", username);
        m.put("roles", roles);
        m.put("email", email);
        return m;
    }
}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        String username = req.getUsername();
        String password = req.getPassword();

        // 1) Tenta autenticar no CredentialHandler
        if (!credentialHandler.authenticated(username, password, new Role[]{roleAllowed})) {
            System.out.println("❌ [AuthResource] Authentication failed for user " + username);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                                .body(Map.of("message","Invalid username or password"));
        }
        System.out.println("🔐 [AuthResource] Authenticated " + username);

        // 2) Gera token aleatório
        String token = UUID.randomUUID().toString();
        System.out.println("🔑 [AuthResource] Generated token → " + token);

        // 3) Busca o SystemUser no repositório
        var maybeUser = repositoryFactory
                        .users()
                        .ofIdentity(Username.valueOf(username));
        if (maybeUser.isEmpty()) {
            System.out.println("⚠️ [AuthResource] User " + username + " not found in repository");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(Map.of("message","User not found"));
        }
        var sysUser = maybeUser.get();

        // 4) Extrai TODAS as roles atribuídas e remove o prefixo "ROLE_" se existir
        List<String> cleanRoles = sysUser.roleTypes().stream()
            .map(r -> {
                String n = r.toString();
                return n.startsWith("ROLE_") ? n.substring(5) : n;
            })
            .collect(Collectors.toList());
        System.out.println("🛡️ [AuthResource] Roles for " + username + " → " + cleanRoles);

        // 5) Cria o UserData, passando as roles “limpas”
        UserData ud = new UserData(
            sysUser.username().toString(),
            cleanRoles,
            sysUser.hashCode()  // ou outro ID que deseje usar
        );
        tokenStore.put(token, ud);
        System.out.println("💾 [AuthResource] Stored token → " + token +
                        " => " + ud.username + " " + ud.roles);

        // 6) Retorna JSON com o token e o mapa de user info (incluindo roles)
        return ResponseEntity.ok(Map.of(
            "token", token,
            "user", ud.toMap()
        ));
    }


    /**
     * Logout endpoint to invalidate the token
     * @param authHeader The Authorization header containing the token
     * @return Success message
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            tokenStore.remove(token);
        }

        Map<String, String> response = new HashMap<>();
        response.put("message", "Successfully logged out");
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Validate token endpoint
     * @param authHeader The Authorization header containing the token
     * @return User information if token is valid
     */
    
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(
        @RequestHeader(value = "Authorization", required = false) String authHeader
    ) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("message","Invalid or missing token"));
        }
        String token = authHeader.substring(7);
        UserData userData = tokenStore.get(token);
        if (userData == null) {
            return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("message","Token expired or invalid"));
        }
        return ResponseEntity.ok(userData.toMap());
    }

    /**
     * Helper method to determine user role based on username
     * In a real application, this would come from your user service
     */
    private String determineUserRole(String username) {
        switch (username.toLowerCase()) {
            case "admin":
                return "ADMIN";
            case "dronetech":
            case "drone-tech":          // adiciona este case
            case "drone.tech":
                return "DRONE_TECH";
            case "designer":
                return "SHOW_DESIGNER";
            case "crm":
                return "CRM_MANAGER";
            default:
                return "USER";
        }
    }
    
    /**
     * Helper method to determine user ID based on username
     * In a real application, this would come from your user service
     */
    private int determineUserId(String username) {
        switch (username.toLowerCase()) {
            case "admin":
                return 1;
            case "dronetech":
                return 2;
            case "designer":
                return 3;
            case "crm":
                return 4;
            default:
                return 5;
        }
    }
} 