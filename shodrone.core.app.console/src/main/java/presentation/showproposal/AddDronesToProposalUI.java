package presentation.showproposal;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import presentation.utils.Utils;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.showproposal.application.controller.AddDronesToProposalController;
import shodrone.base.showproposal.domain.DroneModels;
import shodrone.base.showproposal.domain.ShowProposal;

import java.util.*;

public class AddDronesToProposalUI extends AbstractUI {
    private final AddDronesToProposalController addDronesToProposalController = new AddDronesToProposalController();
    @Override
    protected boolean doShow() {
        String proposalId = Utils.readLineFromConsole("Enter the proposal ID to which you want to add drones: ");
        Optional<ShowProposal> showProposalOptional = addDronesToProposalController.getProposalById(proposalId);
        if (showProposalOptional.isEmpty()) {
            System.out.println("No proposal found with the given ID.");
            return false;
        }
        ShowProposal proposal = showProposalOptional.get();
        Map<DroneModel, Quantity> droneModels = null;
        do {

            Iterable<DroneModel> availableDroneModels = addDronesToProposalController.getAvailableDroneModels();
            List<DroneModel> droneModelList = new ArrayList<>();

            // Select a drone model
            final SelectWidget<DroneModel> droneModelSelector = new SelectWidget<>("Select a drone model:", availableDroneModels);
            droneModelSelector.show();
            final DroneModel selectedDroneModel = droneModelSelector.selectedElement();
            if (selectedDroneModel == null) {
                System.out.println("No drone model selected, operation canceled.");
                return false;
            }
            int droneCount = Utils.readIntegerFromConsole("Enter number of drones for this model:");
            if (droneCount <= 0) {
                System.out.println("Invalid drone count. Please enter a positive integer.");
                return false;
            }
            Quantity quantity = new Quantity(droneCount);
            if (droneModels == null) {
                droneModels = new HashMap<>(Map.of(selectedDroneModel, quantity));
            } else {
                droneModels.put(selectedDroneModel, quantity);
            }
        } while (Console.readBoolean("Do you wish to add another drone?"));
        DroneModels droneModels1 = proposal.getDroneModels().addDroneModels(droneModels);
        proposal.addDrones(droneModels1);
        addDronesToProposalController.saveProposal(proposal);
        return true;
    }

    @Override
    public String headline() {
        return "Add Drones to Proposal";
    }
}
