package shodrone.base.drone.application;

import java.time.LocalDate;

import eapli.framework.application.ApplicationService;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.drone.domain.UsageTime;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

/**
 * Application service for registering drone usage time.
 */
@ApplicationService
public class RegisterUsageService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final TransactionalContext txCtx =
        PersistenceContext.repositories().newTransactionalContext();
    private final DroneRepository droneRepo =
        PersistenceContext.repositories().drones(txCtx);

    public void registerUsage(final String droneSerial, final String usageHHMM) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH);

        final DroneSerialNumber serialVO;
        try {
            serialVO = new DroneSerialNumber(droneSerial);
        } catch (IllegalArgumentException e) {
            throw new DroneUsageException("Invalid serial: " + e.getMessage(), e);
        }

        final Drone drone = droneRepo.findDroneBySerialNumber(serialVO);
        if (drone == null) {
            throw new DroneUsageException("Drone not found for serial: " + droneSerial);
        }

        final UsageTime usage;
        try {
            usage = new UsageTime(usageHHMM);
        } catch (IllegalArgumentException e) {
            throw new DroneUsageException("Invalid usage time: " + e.getMessage(), e);
        }

        drone.registerUsage(LocalDate.now(), usage);
        
        txCtx.beginTransaction();
        try {
            droneRepo.save(drone);
            txCtx.commit();
        } catch (Exception e) {
            txCtx.rollback();
            throw new DroneUsageException("Error persisting usage time: " + e.getMessage(), e);
        }
    }
}
