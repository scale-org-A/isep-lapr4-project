package shodrone.base.drone.application;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import eapli.framework.application.ApplicationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.drone.domain.Drone;
import shodrone.base.drone.domain.UsageTime;
import shodrone.base.drone.dto.PreventiveMaintenanceDTO;
import shodrone.base.drone.repositories.DroneRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;

/**
 * Service to list drones whose usage exceeds their model’s maintenance threshold by a given date.
 */
@ApplicationService
public class ListPreventiveMaintenanceService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final DroneRepository repo = PersistenceContext.repositories().drones();

    public List<PreventiveMaintenanceDTO> listPreventiveMaintenance(final LocalDate date) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.DRONE_TECH);

        List<PreventiveMaintenanceDTO> result = new ArrayList<>();
        for (Drone drone : repo.findAllActiveDrones()) {
            UsageTime totalUsage = drone.getUsageTimeUntil(date);
            int usedMinutes      = totalUsage.totalMinutes();
            int thresholdMinutes = drone.getDroneModel()
                                        .getMaintenanceThreshold()
                                        .toValue() * 60;

            if (usedMinutes > thresholdMinutes) {
                result.add(new PreventiveMaintenanceDTO(
                    drone.getDroneSerialNumber().toString(),
                    drone.getDroneModel().toString(),
                    totalUsage.toString(),
                    thresholdMinutes / 60
                ));
            }
        }
        return result;
    }

}
