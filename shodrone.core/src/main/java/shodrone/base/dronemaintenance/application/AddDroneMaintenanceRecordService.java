package shodrone.base.dronemaintenance.application;

import java.time.LocalDate;

import eapli.framework.application.ApplicationService;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.dronemaintenance.domain.DroneMaintenanceDate;
import shodrone.base.dronemaintenance.domain.DroneMaintenanceDescription;
import shodrone.base.dronemaintenance.domain.DroneMaintenanceRecord;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.maintenancetype.domain.MaintenanceType;
import shodrone.base.maintenancetype.repositories.MaintenanceTypeRepository;
import shodrone.base.user_management.domain.Roles;

/**
 * Application service for adding a maintenance record to a Drone.
 */
@ApplicationService
public class AddDroneMaintenanceRecordService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();

    private final TransactionalContext txCtx =
        PersistenceContext.repositories().newTransactionalContext();

    private final DroneRepository droneRepo =
        PersistenceContext.repositories().drones(txCtx);
    private final MaintenanceTypeRepository mtRepo =
        PersistenceContext.repositories().maintenanceTypes(txCtx);

    /**
     * Adds a maintenance record to the drone identified by its serial number.
     *
     * @param droneSerial            the drone's serial number
     * @param maintenanceTypeName    the name of an existing MaintenanceType
     * @param date                   the date of the maintenance
     * @param description            textual description of the maintenance
     * @throws DroneMaintenanceException if any validation or persistence error occurs
     */
    public void addMaintenance(final String droneSerial,
                               final String maintenanceTypeName,
                               final LocalDate date,
                               final String description) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH, Roles.POWER_USER);

        final DroneSerialNumber serialVO;
        try {
            serialVO = new DroneSerialNumber(droneSerial);
        } catch (IllegalArgumentException e) {
            throw new DroneMaintenanceException(
                "Invalid serial number: " + e.getMessage(), e);
        }

        final Drone drone = droneRepo.findDroneBySerialNumber(serialVO);
        if (drone == null) {
            throw new DroneMaintenanceException(
                "No drone found with serial: " + droneSerial);
        }

        final MaintenanceType mt;
        try {
            mt = mtRepo.findMaintenanceTypeByName(maintenanceTypeName);
        } catch (Exception e) {
            throw new DroneMaintenanceException(
                "MaintenanceType not found for name: " + maintenanceTypeName, e);
        }

        final DroneMaintenanceDate dateVO;
        try {
            dateVO = new DroneMaintenanceDate(date);
        } catch (IllegalArgumentException e) {
            throw new DroneMaintenanceException(
                "Invalid maintenance date: " + e.getMessage(), e);
        }

        final DroneMaintenanceDescription descVO;
        try {
            descVO = new DroneMaintenanceDescription(description);
        } catch (IllegalArgumentException e) {
            throw new DroneMaintenanceException(
                "Invalid maintenance description: " + e.getMessage(), e);
        }

        final DroneMaintenanceRecord record =
            new DroneMaintenanceRecord(dateVO, descVO, mt);

        drone.addMaintenanceRecord(record);

        if (mt.getResetUsageTime().isResetUsageTime()) {
            drone.resetUsageTimeCounter();
        }

        txCtx.beginTransaction();
        try {
            droneRepo.save(drone);
            txCtx.commit();
        } catch (Exception e) {
            txCtx.rollback();
            throw new DroneMaintenanceException(
                "Error persisting maintenance record: " + e.getMessage(), e);
        }
    }
}
