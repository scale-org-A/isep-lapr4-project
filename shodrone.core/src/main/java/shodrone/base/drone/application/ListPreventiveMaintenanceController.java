package shodrone.base.drone.application;

import java.time.LocalDate;
import java.util.List;

import eapli.framework.application.UseCaseController;
import shodrone.base.drone.dto.PreventiveMaintenanceDTO;

/**
 * Controller for the "List Drones Needing Preventive Maintenance" use case.
 */
@UseCaseController
public class ListPreventiveMaintenanceController {

    private final ListPreventiveMaintenanceService service =
        new ListPreventiveMaintenanceService();

    public List<PreventiveMaintenanceDTO> listPreventiveMaintenance(final LocalDate date) {
        return service.listPreventiveMaintenance(date);
    }
}
