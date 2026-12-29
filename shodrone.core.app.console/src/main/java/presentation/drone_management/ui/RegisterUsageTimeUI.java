// File: presentation/drone_management/ui/RegisterUsageUI.java
package presentation.drone_management.ui;

import java.util.ArrayList;
import java.util.List;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.drone.application.DroneUsageException;
import shodrone.base.drone.application.RegisterUsageController;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.dronemaintenance.application.ListDroneMaintenanceHistoryController;

/**
 * Console UI for registering drone usage time.
 */
public class RegisterUsageTimeUI extends AbstractUI {

    private final ListDroneMaintenanceHistoryController droneListCtrl =
        new ListDroneMaintenanceHistoryController();
    private final RegisterUsageController controller = new RegisterUsageController();

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Register Drone Usage Time ===\n");

        // 1) List all drones
        Iterable<DroneDTO> droneDTOs = droneListCtrl.listAllDrones();
        List<DroneDTO> list = new ArrayList<>();
        int idx = 1;
        for (DroneDTO dto : droneDTOs) {
            list.add(dto);
            System.out.printf(
                "%d) Serial: %s | Model: %s | Status: %s | AcqDate: %s | Used: %s%n",
                idx++, dto.droneSerialNumber(),
                dto.droneModel(), dto.droneStatus(),
                dto.acquisitionDate(),
                dto.usageTime()  // supondo que DroneDTO foi estendido
            );
        }
        if (list.isEmpty()) {
            System.out.println("No drones in database.");
            return true;
        }

        // 2) Select drone
        System.out.println("0) Cancel");
        int choice = Console.readInteger("Choose drone (0-" + (idx - 1) + "): ");
        if (choice < 0 || choice > list.size()) {
            System.out.println("[ERROR] Invalid option.");
            return false;
        }
        if (choice == 0) {
            return true;
        }
        String serial = list.get(choice - 1).droneSerialNumber();

        // 3) Read usage time
        String usage = Console.readLine("Usage time (HH:mm): ");

        // 4) Invoke controller
        try {
            controller.registerUsage(serial, usage);
            System.out.println(">> Usage time recorded successfully!");
        } catch (DroneUsageException e) {
            System.out.printf(">> [ERROR] %s%n", e.getMessage());
        }

        return false; // return to previous menu
    }

    @Override
    public String headline() {
        return "Register Drone Usage Time";
    }
}
