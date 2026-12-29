package presentation.drone_management.ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.visitor.Visitor;
import presentation.drone_management.printer.DroneMaintenanceRecordDTOPrinter;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.dronemaintenance.application.ListDroneMaintenanceHistoryController;
import shodrone.base.dronemaintenance.dto.DroneMaintenanceRecordDTO;
import shodrone.base.dronemaintenance.dto.MaintenanceHistoryCriteriaDTO;

/**
 * UI that lists all available drones for selection, then displays
 * maintenance history records for the chosen drone within a date range.
 */
public class ListDroneMaintenanceHistoryUI extends AbstractUI {

    private final ListDroneMaintenanceHistoryController controller =
        new ListDroneMaintenanceHistoryController();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final Scanner scanner = new Scanner(System.in);

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Select a Drone to View Maintenance History ===\n");

        // 1) List all available drones
        Iterable<DroneDTO> droneDTOs = controller.listAllDrones();
        List<DroneDTO> listDrones = new ArrayList<>();
        int idx = 1;
        for (DroneDTO dto : droneDTOs) {
            listDrones.add(dto);
            System.out.printf(
                "%d) Serial: %s | Model: %s | Status: %s | Acquisition Date: %s%n",
                idx++,
                dto.droneSerialNumber(),
                dto.droneModel(),
                dto.droneStatus(),
                dto.acquisitionDate()
            );
        }
        if (listDrones.isEmpty()) {
            System.out.println("No drones available in the database.");
            return true;
        }
        System.out.println("0) Cancel");

        int choice = Console.readInteger("Choose drone number (0-" + listDrones.size() + "): ");
        if (choice < 0 || choice > listDrones.size()) {
            System.out.println("[ERROR] Invalid option.");
            return false;
        }
        if (choice == 0) {
            return true;
        }

        // 2) User selected a drone
        DroneDTO selectedDrone = listDrones.get(choice - 1);
        final String serialNumber = selectedDrone.droneSerialNumber();

        // 3) Ask for date range
        System.out.println("\n--- Drone Maintenance History ---");
        String startInput = Console.readLine("Start date (yyyy-MM-dd): ");
        LocalDate startDate;
        try {
            startDate = LocalDate.parse(startInput, fmt);
        } catch (Exception e) {
            System.out.println("[ERROR] Invalid start date format.");
            return false;
        }

        String endInput = Console.readLine("End date (yyyy-MM-dd): ");
        LocalDate endDate;
        try {
            endDate = LocalDate.parse(endInput, fmt);
        } catch (Exception e) {
            System.out.println("[ERROR] Invalid end date format.");
            return false;
        }

        // 4) Call controller to retrieve records
        MaintenanceHistoryCriteriaDTO criteria =
            new MaintenanceHistoryCriteriaDTO(serialNumber, startDate, endDate);
        Iterable<DroneMaintenanceRecordDTO> dtos =
            controller.listMaintenanceHistory(criteria);

        if (!dtos.iterator().hasNext()) {
            System.out.println("No maintenance records found.");
        } else {
            Visitor<DroneMaintenanceRecordDTO> printer = new DroneMaintenanceRecordDTOPrinter();
            for (DroneMaintenanceRecordDTO dto : dtos) {
                printer.visit(dto);
            }
        }

        return true;
    }

    @Override
    public String headline() {
        return "List Drone Maintenance History";
    }
}
