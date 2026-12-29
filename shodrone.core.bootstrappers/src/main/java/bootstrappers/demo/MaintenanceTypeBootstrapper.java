package bootstrappers.demo;

import eapli.framework.actions.Action;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import shodrone.base.maintenancetype.application.AddMaintenanceTypeController;

public class MaintenanceTypeBootstrapper implements Action {
    private static final Logger LOGGER = LogManager.getLogger(MaintenanceTypeBootstrapper.class);

    @Override
    public boolean execute() {
        String batteryMaintName="Battery Replacement";
        String batteryMaintDesc = "Replace the drone battery with a fully charged one.";
        boolean resetAfterBatteryMaint=true;

        String firmwareMaintName="Firmware Upgrade";
        String firmwareMaintDesc = "Update the drone firmware.";
        boolean resetAfterFirmwareMaint=false;

        registerMaintenanceType(batteryMaintName, batteryMaintDesc, resetAfterBatteryMaint);
        registerMaintenanceType(firmwareMaintName, firmwareMaintDesc, resetAfterFirmwareMaint);

        return true;
    }

    private void registerMaintenanceType(String name, String description, boolean reset){
        try{
            AddMaintenanceTypeController ctrl=new AddMaintenanceTypeController();
            ctrl.createMaintenanceType(name,description,reset);
            LOGGER.info("Bootstrapped maintenance type with name {}", name);

        } catch (Exception e) {
            LOGGER.error("Error bootstrapping maintenance type {}: {}", name, e.getMessage());
        }
    }
}
