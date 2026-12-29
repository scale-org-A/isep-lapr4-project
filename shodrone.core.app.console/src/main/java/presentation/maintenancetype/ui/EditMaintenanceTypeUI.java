package presentation.maintenancetype.ui;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.maintenancetype.application.EditMaintenanceTypeController;
import shodrone.base.maintenancetype.domain.MaintenanceType;
import shodrone.base.maintenancetype.dto.MaintenanceTypeDTO;

import java.util.List;

import static presentation.utils.Utils.*;
import static presentation.utils.Utils.RESET;


public class EditMaintenanceTypeUI extends AbstractUI {

    private final EditMaintenanceTypeController ctrl;

    public EditMaintenanceTypeUI(){ctrl=new EditMaintenanceTypeController();}

    @Override
    public boolean doShow(){
        System.out.println(BLUE + "─────── Edit Maintenance Type ───────" + RESET);

        try {
            List<MaintenanceTypeDTO> availableTypes = ctrl.listMaintenanceType();
            
            if (availableTypes.isEmpty()) {
                System.out.println(YELLOW + "\n⚠️ WARNING: No maintenance types available for editing. Only maintenance types without associated maintenance records can be edited." + RESET);
                return false;
            }
            
            SelectWidget<MaintenanceTypeDTO> maintenanceTypeSelector = new SelectWidget<>("Select a maintenance type:", availableTypes);
            maintenanceTypeSelector.show();
            
            if (maintenanceTypeSelector.selectedOption() == 0) {
                return false;
            }
            
            MaintenanceTypeDTO maintenanceTypeToBeEdited = maintenanceTypeSelector.selectedElement();
            
            int option = -1;
            do {
                System.out.println("Which field do you wish to edit?");
                System.out.println("1) Edit Description");
                System.out.println("2) Edit Usage");
                System.out.println("0) Back");
                
                option = Console.readInteger("Option: ");
                
                switch(option) {
                    case 1:
                        String description = Console.readLine("Enter the new description:");
                        ctrl.editAndSaveMaintenanceTypeDescription(maintenanceTypeToBeEdited, description);
                        System.out.println(GREEN + "\n✅ SUCCESS: Maintenance type description updated!" + RESET);
                        return true;
                    case 2:
                        boolean reset = Console.readBoolean("Does this maintenance type require the drone to reset its usage time? (Y/N)");
                        ctrl.editAndSaveMaintenanceTypeUsage(maintenanceTypeToBeEdited, reset);
                        System.out.println(GREEN + "\n✅ SUCCESS: Maintenance type usage reset setting updated!" + RESET);
                        return true;
                    case 0:
                        return false;
                    default:
                        System.out.println(RED + "\n❌ ERROR: Invalid option!" + RESET);
                }
            } while (option != 0);
            
            return true;
        } catch (Exception e) {
            System.out.println(RED + "\n❌ ERROR: " + e.getMessage() + RESET);
            return false;
        }
    }

    @Override
    public String headline() {
        return "Edit Maintenance Type";
    }
}
