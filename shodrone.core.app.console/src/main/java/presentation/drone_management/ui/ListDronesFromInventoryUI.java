package presentation.drone_management.ui;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.io.util.Console;
import shodrone.base.drone.application.ListDronesFromInventoryController;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.dronemodel.dto.DroneModelDTO;

import java.util.List;

import static presentation.utils.Utils.*;
public class ListDronesFromInventoryUI extends AbstractUI {

    private final ListDronesFromInventoryController ctrl;
    
    public ListDronesFromInventoryUI(){
        ctrl = new ListDronesFromInventoryController();
    }

    @Override
    public boolean doShow() {
        System.out.println(BLUE + "─────── List of Drones from Inventory ───────" + RESET);

        try {
            List<DroneModelDTO> droneModels = ctrl.listDroneModels();

            if (droneModels.isEmpty()) {
                System.out.println(RED + "\n❌ ERROR: No drone models found in the system." + RESET);
                return false;
            }

            SelectWidget<DroneModelDTO> selector = new SelectWidget<>("Select a Drone Model:", droneModels);
            selector.show();
            DroneModelDTO selected = selector.selectedElement();
            
            List<DroneDTO> drones = ctrl.listActiveDronesFromModel(ctrl.getDroneModelName(selected));

            displayListDrones(drones, selected);
            
            Console.readLine( "\nPress Enter to continue" );
            return true;
            
        } catch (Exception e) {
            System.out.println(RED + "\n❌ ERROR: " + e.getMessage() + RESET);
            return false;
        }
    }
    
    private void displayListDrones(List<DroneDTO> drones, DroneModelDTO model) {
        System.out.println();

        System.out.println(BLUE + "═══════════ Drones from Model: " + ctrl.getDroneModelName(model) + " ═══════════" + RESET);
        System.out.printf("\n%-20s │ %-15s │ %-20s\n", "Serial Number", "Status", "Acquisition Date");

        System.out.println("──────────────────────┼─────────────────┼───────────────────────");

        for (DroneDTO drone : drones) {
            System.out.printf("%-20s │ %-15s │ %-20s\n",
                    ctrl.getDroneSerialNumber(drone),
                    ctrl.getDroneStatus(drone),
                    ctrl.getDroneAcquisitionDate(drone));
        }

        System.out.println("════════════════════════════════════════════════════════════════════════════");
        System.out.println();

    }

    @Override
    public String headline() {
        return "List Drones from Inventory";
    }
}
