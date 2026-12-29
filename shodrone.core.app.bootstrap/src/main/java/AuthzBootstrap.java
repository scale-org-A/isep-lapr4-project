import bootstrappers.AuthzBootstrapper;
import lombok.extern.slf4j.Slf4j;

/**
 * Bootstrap application specifically for setting up authentication test users.
 */
public final class AuthzBootstrap {

    private AuthzBootstrap() {
        // Private constructor to avoid instantiation
    }

    public static void main(final String[] args) {
        System.out.println("\n\n------- CREATING AUTHENTICATION TEST USERS -------");
        
        try {
            boolean result = new AuthzBootstrapper().execute();
            if (result) {
                System.out.println("\nTest users created successfully!");
                System.out.println("You can now log in with the following credentials:");
                System.out.println("- Admin: username=admin, password=Admin123");
                System.out.println("- CRM Collaborator: username=crm.collab, password=Collab123");
                System.out.println("- CRM Manager: username=crm.manager, password=Manager123");
                System.out.println("- Drone Technician: username=drone.tech, password=Drone123");
                System.out.println("- Show Designer: username=designer, password=Design123");
            } else {
                System.out.println("\nFailed to create all test users. Check logs for details.");
            }
        } catch (Exception e) {
            //log.error("Error during bootstrap process", e);
            System.err.println("Failed to bootstrap users: " + e.getMessage());
            e.printStackTrace();
        }
    }
} 