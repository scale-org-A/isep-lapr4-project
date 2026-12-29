package presentation.drone_management.ui;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.drone.application.AddDroneToInventoryController;
import shodrone.base.drone.domain.Drone;
import shodrone.base.dronemodel.dto.DroneModelDTO;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import static presentation.utils.Utils.*;

public class AddDroneToInventoryUI extends AbstractUI {

    private final AddDroneToInventoryController ctrl;

    public AddDroneToInventoryUI() {
        ctrl = new AddDroneToInventoryController();
    }

    @Override
    public boolean doShow() {
        System.out.println(BLUE + "─────── Add Drone to Inventory ───────" + RESET);

        try {
            String serialNumber = Console.readLine("Enter drone serial number (format: AAXXX — e.g., AB123): ");

            Date legacyDate = Console.readDate("Enter acquisition date (yyyy/MM/dd): ");
            LocalDate acquisitionDate = legacyDate.toInstant()
                    .atZone(java.time.ZoneId.systemDefault())
                    .toLocalDate();

            List<DroneModelDTO> droneModels = ctrl.listDroneModels();

            if (droneModels.isEmpty()) {
                System.out.println(RED + "\n❌ ERROR: No drone models found. Please create a drone model first." + RESET);
                return false;
            }

            SelectWidget<DroneModelDTO> selector = new SelectWidget<>("Select a Drone Model:", droneModels);
            selector.show();
            DroneModelDTO selectedModel = selector.selectedElement();

            
            System.out.println(YELLOW + "\nAdding drone to inventory..." + RESET);
            Drone savedDrone = ctrl.addDroneToInventory(
                    serialNumber, 
                    acquisitionDate, 
                    selectedModel);

            System.out.println(GREEN + "\n✅ SUCCESS: Drone successfully added to inventory!" + RESET);
            System.out.println(GREEN + "Drone details:" + RESET);
            System.out.println("  - Serial Number: " + savedDrone.getDroneSerialNumber());
            System.out.println("  - Model: " + savedDrone.getDroneModel().getDroneModelName());
            System.out.println("  - Status: " + savedDrone.getDroneStatus());
            System.out.println("  - Acquisition Date: " + savedDrone.getAcquisitionDate());
            
            return true;
        } catch (Exception e) {
            System.out.println(RED + "\n❌ ERROR: " + e.getMessage() + RESET);
            return false;
        }
    }

    @Override
    public String headline() {
        return "Add Drone to Inventory";
    }
}
