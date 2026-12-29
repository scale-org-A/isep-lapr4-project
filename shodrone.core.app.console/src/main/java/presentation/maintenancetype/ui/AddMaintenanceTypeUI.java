package presentation.maintenancetype.ui;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.maintenancetype.application.AddMaintenanceTypeController;
import shodrone.base.maintenancetype.domain.MaintenanceType;

import static presentation.utils.Utils.*;
import static presentation.utils.Utils.RESET;

public class AddMaintenanceTypeUI extends AbstractUI {
    private final AddMaintenanceTypeController ctrl;

    public AddMaintenanceTypeUI(){ctrl=new AddMaintenanceTypeController();}

    @Override
    public boolean doShow(){
        System.out.println(BLUE + "─────── Add Maintenance Type ───────" + RESET);

        try {
            String maintenanceName=Console.readLine("Enter maintenance name: ");
            String maintenanceDescription=Console.readLine("Enter maintenance description: ");
            boolean usage=Console.readBoolean("Do you need to reset the usage time of the drone when this maintenance is applied? (Y/N) ");

            MaintenanceType maintenanceType=ctrl.createMaintenanceType(maintenanceName,maintenanceDescription,usage);
            System.out.println(GREEN + "\n✅ SUCCESS: Maintenance type added!" + RESET);
            System.out.println(GREEN + "Maintenance type details:" + RESET);
            System.out.println("  - Name: " + maintenanceType.getMaintenanceTypeName());
            System.out.println("  - Description: " + maintenanceType.getMaintenanceTypeDescription());
            System.out.println("  - Needs to reset: " + maintenanceType.getResetUsageTime());

            return true;
        } catch (Exception e) {
            System.out.println(RED + "\n❌ ERROR: " + e.getMessage() + RESET);
            return false;
        }
    }

    @Override
    public String headline() {
        return "Add Maintenance Types";
    }
}
