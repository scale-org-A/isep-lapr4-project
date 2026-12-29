package bootstrappers;

import eapli.framework.actions.Action;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserManagementService;
import eapli.framework.infrastructure.authz.domain.model.PlainTextEncoder;
import eapli.framework.infrastructure.authz.domain.model.Role;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.NonCustomersPasswordPolicy;
import shodrone.base.user_management.domain.Roles;

import java.util.HashSet;
import java.util.Set;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/**
 * Bootstrap class for creating test users with different roles.
 */
public class AuthzBootstrapper implements Action {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthzBootstrapper.class);
    private final UserManagementService userService;
    private final PlainTextEncoder passwordEncoder;
    
    /**
     * Constructor for AuthzBootstrapper
     */
    public AuthzBootstrapper() {
        this.passwordEncoder = new PlainTextEncoder();

        try {
            // Ensure schema and sequences exist
            ensureDatabaseSetup();
            
            AuthzRegistry.configure(
                PersistenceContext.repositories().users(),
                new NonCustomersPasswordPolicy(),
                this.passwordEncoder
            );
            
            // Now get the user service
            this.userService = AuthzRegistry.userService();
            
            LOGGER.info("AuthzBootstrapper initialized with PlainTextEncoder");
        } catch (Exception e) {
            LOGGER.error("Error initializing AuthzBootstrapper: {}", e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize services", e);
        }
    }

    /**
     * Ensures the database schema and sequences exist
     */
    private void ensureDatabaseSetup() {
        try {
            // Get database connection details from persistence.xml
            String url = "jdbc:postgresql://localhost:5432/database";
            String user = "user";
            String password = "password";
            
            try (Connection conn = DriverManager.getConnection(url, user, password);
                 Statement stmt = conn.createStatement()) {
                
                // Create schema if not exists
                stmt.execute("CREATE SCHEMA IF NOT EXISTS shodrone");
                
                // Create necessary sequences
                stmt.execute("CREATE SEQUENCE IF NOT EXISTS shodrone.T_ROLESET_SEQ INCREMENT BY 1 START WITH 1 NO MINVALUE NO MAXVALUE CACHE 1");
                
                LOGGER.info("Database schema and sequences setup complete");
            }
        } catch (Exception e) {
            LOGGER.error("Error setting up database schema and sequences: {}", e.getMessage());
            throw new RuntimeException("Failed to initialize database", e);
        }
    }

    @Override
    public boolean execute() {
        // Create users with different roles
        registerAdmin();
        registerCRMCollaborator();
        registerCRMManager();
        registerDroneTech();
        registerShowDesigner();
        
        System.out.println("\nTest users created successfully!");
        System.out.println("You can now log in with the following credentials:");
        System.out.println("- Admin: username=admin, password=Admin123");
        System.out.println("- CRM Collaborator: username=crm.collab, password=Collab123");
        System.out.println("- CRM Manager: username=crm.manager, password=Manager123");
        System.out.println("- Drone Technician: username=drone.tech, password=Drone123");
        System.out.println("- Show Designer: username=designer, password=Design123");
        
        return true;
    }

    private boolean registerAdmin() {
        Set<Role> roles = new HashSet<>();
        roles.add(Roles.ADMIN);
        
        return registerUser("admin", "Admin123", "Admin", "User", 
                "admin@showdrone.com", roles);
    }

    private boolean registerCRMCollaborator() {
        Set<Role> roles = new HashSet<>();
        roles.add(Roles.CRM_COLLABORATOR);
        
        return registerUser("crm.collab", "Collab123", "CRM", "Collaborator", 
                "crm.collab@showdrone.com", roles);
    }

    private boolean registerCRMManager() {
        Set<Role> roles = new HashSet<>();
        roles.add(Roles.CRM_MANAGER);
        
        return registerUser("crm.manager", "Manager123", "CRM", "Manager", 
                "crm.manager@showdrone.com", roles);
    }

    private boolean registerDroneTech() {
        Set<Role> roles = new HashSet<>();
        roles.add(Roles.DRONE_TECH);
        
        return registerUser("drone.tech", "Drone123", "Drone", "Technician", 
                "drone.tech@showdrone.com", roles);
    }

    private boolean registerShowDesigner() {
        Set<Role> roles = new HashSet<>();
        roles.add(Roles.SHOW_DESIGNER);
        
        return registerUser("designer", "Design123", "Show", "Designer", 
                "designer@showdrone.com", roles);
    }

    private boolean registerUser(String username, String password, String firstName, 
                               String lastName, String email, Set<Role> roles) {
        try {
            // Use the userService to correctly create the user with proper encoding
            SystemUser newUser = userService.registerNewUser(username, password, firstName, lastName, 
                                                         email, roles);
            
            LOGGER.info("Created user {} with roles {}", username, roles);
            return true;
        } catch (Exception e) {
            LOGGER.error("Error creating user {}: {}", username, e.getMessage());
            return false;
        }
    }
} 