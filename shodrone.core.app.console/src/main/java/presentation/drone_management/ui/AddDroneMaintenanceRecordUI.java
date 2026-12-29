package presentation.drone_management.ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.drone.dto.DroneDTO;
import shodrone.base.dronemaintenance.application.AddDroneMaintenanceRecordController;
import shodrone.base.dronemaintenance.application.DroneMaintenanceException;
import shodrone.base.dronemaintenance.application.ListDroneMaintenanceHistoryController;
import shodrone.base.maintenancetype.application.ListMaintenanceTypeController;
import shodrone.base.maintenancetype.dto.MaintenanceTypeDTO;



public class AddDroneMaintenanceRecordUI extends AbstractUI {

  private final ListDroneMaintenanceHistoryController droneListCtrl =
        new ListDroneMaintenanceHistoryController(); 
    private final ListMaintenanceTypeController mtListCtrl = new ListMaintenanceTypeController();
    private final AddDroneMaintenanceRecordController controller =
        new AddDroneMaintenanceRecordController();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Add Drone Maintenance Record ===\n");

        // 1) Listar drones disponíveis
        Iterable<DroneDTO> droneDTOs = droneListCtrl.listAllDrones();
        List<DroneDTO> listDrones = new ArrayList<>();
        int dIdx = 1;
        for (DroneDTO dto : droneDTOs) {
            listDrones.add(dto);
            System.out.printf(
                "%d) Serial: %s | Model: %s | Status: %s | Acquisition Date: %s%n",
                dIdx++,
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
        int droneChoice = Console.readInteger("Choose drone number (0-" + listDrones.size() + "): ");
        if (droneChoice < 0 || droneChoice > listDrones.size()) {
            System.out.println("[ERROR] Invalid option.");
            return false;
        }
        if (droneChoice == 0) {
            return true;
        }
        String serialNumber = listDrones.get(droneChoice - 1).droneSerialNumber();

        // 2) Listar tipos de manutenção disponíveis (apenas nome/descrição/resetUsage)
        List<MaintenanceTypeDTO> mtDTOs = mtListCtrl.listAllMaintenanceTypes();
        List<MaintenanceTypeDTO> listMT = new ArrayList<>();
        int mIdx = 1;
        System.out.println("\nAvailable Maintenance Types:");
        for (MaintenanceTypeDTO mt : mtDTOs) {
            listMT.add(mt);
            System.out.printf(
                "%d) Name: %s | Description: %s | Reset Usage: %s%n",
                mIdx++,
                mt.maintenanceTypeName(),
                mt.maintenanceTypeDescription(),
                mt.resetUsageTime()
            );
        }
        if (listMT.isEmpty()) {
            System.out.println("No maintenance types available.");
            return true;
        }
        System.out.println("0) Cancel");
        int mtChoice = Console.readInteger("Choose maintenance type number (0-" + listMT.size() + "): ");
        if (mtChoice < 0 || mtChoice > listMT.size()) {
            System.out.println("[ERROR] Invalid option.");
            return false;
        }
        if (mtChoice == 0) {
            return true;
        }
        // Aqui pegamos o NOME, não o ID numérico
        String maintenanceTypeName = listMT.get(mtChoice - 1).maintenanceTypeName();

        // 3) Perguntar a data da manutenção
        String dateInput = Console.readLine("Maintenance date (yyyy-MM-dd): ");
        LocalDate maintenanceDate;
        try {
            maintenanceDate = LocalDate.parse(dateInput, fmt);
        } catch (Exception e) {
            System.out.println("[ERROR] Invalid date format.");
            return false;
        }

        // 4) Perguntar a descrição
        String description = Console.readLine("Description (max 100 letters): ");

        // 5) Chamar o serviço passando apenas o nome do tipo
        try {
            controller.addMaintenance(serialNumber, maintenanceTypeName, maintenanceDate, description);
            System.out.println(">> Maintenance record added successfully!");
        } catch (DroneMaintenanceException e) {
            System.out.printf(">> [ERROR] %s%n", e.getMessage());
        }

        return false; // retorna ao menu anterior
    }

    @Override
    public String headline() {
        return "Add Drone Maintenance Record";
    }
}

