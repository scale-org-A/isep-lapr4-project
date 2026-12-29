package bootstrappers.demo;

import java.time.LocalDate;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import eapli.framework.actions.Action;
import shodrone.base.dronemaintenance.application.AddDroneMaintenanceRecordController;

/**
 * Bootstraps maintenance records for existing drones.
 * Assumes that MaintenanceTypeBootstrapper and DroneBootstrapper have already run.
 */
public class MaintenanceRecordBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(MaintenanceRecordBootstrapper.class);

    @Override
    public boolean execute() {
        // Add records for drone SN12345
        addMaintenance("SN12345", "Battery Replacement",   LocalDate.of(2025, 5, 5),  "Replaced battery cells");
        addMaintenance("SN12345", "Firmware Upgrade",       LocalDate.of(2025, 6, 1),  "Upgraded to v2.3.1");
        
        // Add records for drone SN67890
        addMaintenance("SN67890", "Battery Replacement",   LocalDate.of(2025, 5, 10), "Installed fresh battery");
        addMaintenance("SN67890", "Firmware Upgrade",      LocalDate.of(2025, 5, 15), "Updated firmware to v2.3.1");
        
        return true;
    }

    private void addMaintenance(final String serial,
                                final String maintenanceType,
                                final LocalDate date,
                                final String description) {
        try {
            AddDroneMaintenanceRecordController maintCtrl = new AddDroneMaintenanceRecordController();
            maintCtrl.addMaintenance(serial, maintenanceType, date, description);
            LOGGER.info("Bootstrapped maintenance '{}' on {} for drone {}", maintenanceType, date, serial);
        } catch (Exception e) {
            LOGGER.error("Error bootstrapping maintenance for drone {}: {}", serial, e.getMessage());
        }
    }
}
