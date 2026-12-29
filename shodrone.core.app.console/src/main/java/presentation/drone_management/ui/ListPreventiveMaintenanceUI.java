// File: presentation/drone_management/ui/ListPreventiveMaintenanceUI.java
package presentation.drone_management.ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.drone.application.ListPreventiveMaintenanceController;
import shodrone.base.drone.dto.PreventiveMaintenanceDTO;

/**
 * Console UI for listing drones requiring preventive maintenance.
 */
public class ListPreventiveMaintenanceUI extends AbstractUI {

    private final ListPreventiveMaintenanceController controller =
        new ListPreventiveMaintenanceController();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    protected boolean doShow() {
        System.out.println("\n=== List Drones Needing Preventive Maintenance ===\n");

        String input = Console.readLine("Reference date (yyyy-MM-dd): ");
        LocalDate date;
        try {
            date = LocalDate.parse(input, fmt);
        } catch (Exception e) {
            System.out.println("[ERROR] Invalid date format.");
            return false;
        }

        List<PreventiveMaintenanceDTO> list =
            controller.listPreventiveMaintenance(date);

        if (list.isEmpty()) {
            System.out.println("No drones require preventive maintenance.");
            return true;
        }

        System.out.printf("%-15s %-20s %-10s %-10s%n",
            "Serial", "Model", "Usage", "Threshold");
        for (PreventiveMaintenanceDTO dto : list) {
            System.out.printf("%-15s %-20s %-10s %-10d%n",
                dto.serialNumber(),
                dto.modelName(),
                dto.usageTime(),
                dto.thresholdHours()
            );
        }

        return true;
    }

    @Override
    public String headline() {
        return "Preventive Maintenance List";
    }
}
