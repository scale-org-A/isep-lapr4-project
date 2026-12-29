package presentation.drone_management.ui;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.dronemodel.application.CreateDroneModelController;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTO;

import java.util.ArrayList;
import java.util.List;

import static presentation.utils.Utils.*;

public class CreateDroneModelUI extends AbstractUI {

    private final CreateDroneModelController ctrl = new CreateDroneModelController();

    @Override
    public boolean doShow() {
        try {
            System.out.println(BLUE + "─────── Create Drone Model ───────" + RESET);
            
            List<ProgrammingLanguageDTO> programmingLanguages = ctrl.listProgrammingLanguages();

            if (programmingLanguages.isEmpty()) {
                System.out.println(RED + "\n❌ ERROR: No programming languages found in the system." + RESET);
                return false;
            }

            SelectWidget<ProgrammingLanguageDTO> languageSelector = new SelectWidget<>(
                    "Select a Programming Language:", programmingLanguages);
            languageSelector.show();
            ProgrammingLanguageDTO selectedLanguage = languageSelector.selectedElement();
            
            String droneModelName = Console.readLine("Enter the drone model name: ");
            
            int numberOfWindParameters = Console.readInteger("How many wind behavior parameters do you want to add? ");
            List<Double> minSpeeds = new ArrayList<>();
            List<Double> maxSpeeds = new ArrayList<>();
            List<Double> drifts = new ArrayList<>();
            List<Boolean> safeToFly = new ArrayList<>();
            
            for (int i = 0; i < numberOfWindParameters; i++) {
                System.out.println(YELLOW + "\n--- Wind Behavior Parameter #" + (i + 1) + " ---" + RESET);
                
                double minSpeed = Console.readDouble("Enter minimum wind speed (m/s): ");
                double maxSpeed = Console.readDouble("Enter maximum wind speed (m/s): ");
                double drift = Console.readDouble("Enter drift (meters): ");
                boolean safe = Console.readBoolean("Is it safe to fly in these conditions? (Y/N) ");
                
                minSpeeds.add(minSpeed);
                maxSpeeds.add(maxSpeed);
                drifts.add(drift);
                safeToFly.add(safe);
            }
            List<DroneWindBehaviour> windBehaviors = ctrl.createWindBehaviourList(
                    maxSpeeds, minSpeeds, drifts, safeToFly);
            int initialAmount = Console.readInteger("Enter the initial amount of drones in inventory for this model: ");
            Quantity initialQuantity = new Quantity(initialAmount);
            DroneModel savedModel = ctrl.createDroneModel(droneModelName, windBehaviors, selectedLanguage, initialQuantity);
            
            if (savedModel != null) {
                System.out.println(GREEN + "\n✅ SUCCESS: Drone model created successfully!" + RESET);
                System.out.println("Model Name: " + droneModelName);
                System.out.println("Number of Wind Behaviors: " + windBehaviors.size());
                return true;
            } else {
                System.out.println(RED + "\n❌ ERROR: Failed to create drone model. Please try again." + RESET);
                return false;
            }
            
        } catch (Exception e) {
            System.out.println(RED + "\n❌ ERROR: " + e.getMessage() + RESET);
            return false;
        }
    }

    @Override
    public String headline() {
        return "Create Drone Model";
    }
}
