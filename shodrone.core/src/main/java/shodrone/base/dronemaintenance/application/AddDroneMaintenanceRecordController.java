package shodrone.base.dronemaintenance.application;

import eapli.framework.application.UseCaseController;

/**
 * Controller do caso de uso "Add Drone Maintenance Record".
 */
@UseCaseController
public class AddDroneMaintenanceRecordController {

    private final AddDroneMaintenanceRecordService service = new AddDroneMaintenanceRecordService();

    /**
     * Adiciona um registro de manutenção ao drone identificado pelo serialNumber.
     *
     * @param droneSerial           número de série do drone
     * @param maintenanceTypeName   nome de um MaintenanceType existente
     * @param date                  data da manutenção
     * @param description           descrição textual da manutenção
     * @throws DroneMaintenanceException se ocorrer qualquer erro de validação ou persistência
     */
    public void addMaintenance(String droneSerial,
                               String maintenanceTypeName,   
                               java.time.LocalDate date,
                               String description) {
        service.addMaintenance(droneSerial, maintenanceTypeName, date, description);
    }
}
