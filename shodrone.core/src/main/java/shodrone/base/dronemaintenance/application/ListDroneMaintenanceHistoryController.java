package shodrone.base.dronemaintenance.application;

import eapli.framework.application.UseCaseController;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.dronemaintenance.application.viadto.ListDroneMaintenanceHistoryDTOService;
import shodrone.base.dronemaintenance.dto.DroneMaintenanceRecordDTO;
import shodrone.base.dronemaintenance.dto.MaintenanceHistoryCriteriaDTO;

@UseCaseController

public class ListDroneMaintenanceHistoryController {

    private final shodrone.base.drone.viadto.ListDronesDTOService listDronesService =
        new shodrone.base.drone.viadto.ListDronesDTOService();
    private final ListDroneMaintenanceHistoryDTOService maintService =
        new ListDroneMaintenanceHistoryDTOService();


    public Iterable<DroneDTO> listAllDrones() {
        return listDronesService.getAllDroneDTOs();
    }

    public Iterable<DroneMaintenanceRecordDTO> listMaintenanceHistory(
        final MaintenanceHistoryCriteriaDTO criteria) {
        return maintService.getMaintenanceHistoryDTOs(
            criteria.serialNumber(),
            criteria.startDate(),
            criteria.endDate()
        );
    }
}

