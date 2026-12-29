package presentation.maintenancetype.ui;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.maintenancetype.application.ListMaintenanceTypeController;
import shodrone.base.maintenancetype.domain.MaintenanceType;
import shodrone.base.maintenancetype.dto.MaintenanceTypeDTO;

import java.util.List;

import static presentation.utils.Utils.*;
import static presentation.utils.Utils.RESET;

public class ListMaintenanceTypeUI extends AbstractUI {

    private final ListMaintenanceTypeController ctrl;

    public ListMaintenanceTypeUI(){ctrl=new ListMaintenanceTypeController();}

    @Override
    public boolean doShow(){
        System.out.println(BLUE + "─────── List of Maintenance Types ───────" + RESET);

        try {
            displayListMaintenanceTypes(ctrl.listMaintenanceTypes());
            Console.readLine( "\nPress Enter to continue" );
            return true;

        } catch (Exception e) {
            System.out.println(RED + "\n❌ ERROR: " + e.getMessage() + RESET);
            return false;
        }
    }

    private void displayListMaintenanceTypes(List<MaintenanceTypeDTO> list){
        System.out.println();

        System.out.println(BLUE + "═══════════ Maintenance Types ═══════════" + RESET);
        System.out.printf("\n%-20s │ %-15s │ %-20s\n", "Name", "Description", "Needs to reset the usage time?");

        System.out.println("──────────────────────┼─────────────────┼───────────────────────");

        for (MaintenanceTypeDTO maintenanceType : list) {
            System.out.printf("%-20s │ %-15s │ %-20s\n",
                    maintenanceType.maintenanceTypeName(),
                    maintenanceType.maintenanceTypeDescription(),
                    maintenanceType.resetUsageTime());
        }

        System.out.println("════════════════════════════════════════════════════════════════════════════");
        System.out.println();
    }

    @Override
    public String headline() {
        return "List Maintenance Types";
    }
}
