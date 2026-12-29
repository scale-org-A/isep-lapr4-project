package presentation.drone_management.ui;

import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import eapli.framework.io.util.Console;
import shodrone.base.drone.application.RemoveDroneFromInventoryController;
import shodrone.base.drone.dto.DroneDTO;

import java.util.List;

import static presentation.utils.Utils.*;

public class RemoveDroneFromInventoryUI extends AbstractUI {


    private final RemoveDroneFromInventoryController ctrl;
    
    public RemoveDroneFromInventoryUI(){
        ctrl = new RemoveDroneFromInventoryController();
    }

    @Override
    public boolean doShow(){
        System.out.println(BLUE + "─────── Remove Drone from Inventory ───────" + RESET);

        try {
            List<DroneDTO> activeDrones = ctrl.listActiveDrones();

            if (activeDrones.isEmpty()) {
                System.out.println(RED + "\n❌ ERROR: No active drones found in inventory." + RESET);
                return false;
            }

            displayListDrones(activeDrones);
            SelectWidget<DroneDTO> selector = new SelectWidget<>("Select a drone to remove:", activeDrones);
            selector.show();

            DroneDTO selected = selector.selectedElement();
            if (selected == null) {
                System.out.println(YELLOW + "Operation cancelled - no drone selected." + RESET);
                return false;
            }

            System.out.println(YELLOW + "Selected Drone: " + ctrl.getDroneSerialNumber(selected) + RESET);
            System.out.println("  - Model: " + ctrl.getDroneModel(selected));
            System.out.println("  - Status: " + ctrl.getDroneStatus(selected));
            System.out.println("  - Acquisition Date: " + ctrl.getDroneAcquisitionDate(selected));
            
            String disableReason = Console.readLine("Enter reason for removing drone: ");

            boolean removedDrone = ctrl.removeDroneFromInventory(ctrl.getDroneSerialNumber(selected), disableReason);

            if (removedDrone) {
                System.out.println(GREEN + "\n✅ SUCCESS: Drone " + ctrl.getDroneSerialNumber(selected) + " removed successfully from inventory." + RESET);
                System.out.println(GREEN + "The drone has been marked as UNAVAILABLE." + RESET);
            } else {
                System.out.println(RED + "\n❌ ERROR: Failed to remove drone " + ctrl.getDroneSerialNumber(selected) + " from inventory." + RESET);
                System.out.println(RED + "The drone may already be marked as UNAVAILABLE." + RESET);
            }

            return true;
            
        } catch (Exception e) {
            System.out.println(RED + "\n❌ ERROR: " + e.getMessage() + RESET);
            return false;
        }
    }
    
    private void displayListDrones(List<DroneDTO> drones) {
        System.out.println();
        System.out.println(BLUE + "═══════════ Active Drones in Inventory ═══════════" + RESET);
        System.out.printf("\n%-20s │ %-15s │ %-15s │ %-20s\n", "Serial Number", "Status", "Acquisition Date", "Model");
        System.out.println("──────────────────────┼─────────────────┼─────────────────┼───────────────────────");
        
        if (drones.isEmpty()) {
            System.out.println(YELLOW + "No active drones found in inventory" + RESET);
        } else {
            for (DroneDTO drone : drones) {
                System.out.printf("%-20s │ %-15s │ %-15s │ %-20s\n",
                        ctrl.getDroneSerialNumber(drone), 
                        ctrl.getDroneStatus(drone), 
                        ctrl.getDroneAcquisitionDate(drone), 
                        ctrl.getDroneModel(drone));
            }
        }
        
        System.out.println("════════════════════════════════════════════════════════════════════════════");
        System.out.println();
    }

    @Override
    public String headline() {
        return "Remove Drone from Inventory";
    }
}
