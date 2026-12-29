package shodrone.base.dronemaintenance.application.viadto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import eapli.framework.application.ApplicationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.DroneSerialNumber;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.dronemaintenance.domain.DroneMaintenanceRecord;
import shodrone.base.dronemaintenance.dto.DroneMaintenanceRecordDTO;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;


@ApplicationService
public class ListDroneMaintenanceHistoryDTOService {

     private final AuthorizationService authz;
    private final DroneRepository droneRepo;

    // production constructor
    public ListDroneMaintenanceHistoryDTOService() {
        this(AuthzRegistry.authorizationService(),
             PersistenceContext.repositories().drones());
    }

    // test‐friendly constructor
    public ListDroneMaintenanceHistoryDTOService(final AuthorizationService authz,
                                                 final DroneRepository droneRepo) {
        this.authz = authz;
        this.droneRepo = droneRepo;
    }

    public Iterable<DroneMaintenanceRecordDTO> getMaintenanceHistoryDTOs(
        final String serialNumber, final LocalDate startDate, final LocalDate endDate) {

        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH);

        // Convert String to DroneSerialNumber
        DroneSerialNumber dtoSerial = new DroneSerialNumber(serialNumber);
        Drone drone = droneRepo.findDroneBySerialNumber(dtoSerial);
        if (drone == null) {
            throw new IllegalArgumentException("Drone not found.");
        }

        List<DroneMaintenanceRecordDTO> result = new ArrayList<>();

        for (DroneMaintenanceRecord record : drone.getDroneMaintenanceRecords()) {
            // Use getDroneMaintenanceDate().getDroneMaintenanceDate() to retrieve LocalDate
            LocalDate recordDate = record.getDroneMaintenanceDate().getDroneMaintenanceDate();
            if (!recordDate.isBefore(startDate) && !recordDate.isAfter(endDate)) {
                result.add(new DroneMaintenanceRecordDTO(
                    recordDate,
                    record.getDroneMaintenanceDescription().toString(),
                    record.getMaintenanceType().getMaintenanceTypeName().toString()
                ));
            }
        }

        return result;
    }
}
