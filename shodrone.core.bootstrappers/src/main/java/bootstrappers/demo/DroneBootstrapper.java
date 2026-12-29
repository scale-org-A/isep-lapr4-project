package bootstrappers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.base.drone.application.AddDroneToInventoryController;
import shodrone.base.dronemodel.dto.DroneModelDTO;

import java.time.LocalDate;
import java.util.List;


public class DroneBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(DroneBootstrapper.class);

    @Override
    public boolean execute() {
        String droneModelName = "PX4-MkII";
        String serialNumber = "SN12345";
        LocalDate acquisitionDate = LocalDate.of(2025, 4, 29);

        registerDrone(serialNumber, acquisitionDate, droneModelName);

        registerDrone("SN67890", LocalDate.of(2025, 5, 1), droneModelName);

        return true;
    }

    private void registerDrone(String serialNumber, LocalDate acquisitionDate, String droneModelName) {
        try {
            AddDroneToInventoryController ctrl = new AddDroneToInventoryController();

            List<DroneModelDTO> droneModels = ctrl.listDroneModels();
            int modelIndex = -1;
            for (DroneModelDTO model : droneModels) {
                if (model.droneModelName().equals(droneModelName)) {
                    modelIndex=droneModels.indexOf(model); 
                    break;
                }
            }
            
            if (modelIndex==-1) {
                LOGGER.error("Cannot add drone: Model '{}' not found. Ensure DroneModelBootstrapper runs first.", droneModelName);
                return;
            }

            ctrl.addDroneToInventory(serialNumber, acquisitionDate, droneModels.get(modelIndex));
            
            LOGGER.info("Bootstrapped drone with serial number {} using model {}", serialNumber, droneModelName);
        } catch (Exception e) {
            LOGGER.error("Error bootstrapping drone {}: {}", serialNumber, e.getMessage());
        }
    }
}
