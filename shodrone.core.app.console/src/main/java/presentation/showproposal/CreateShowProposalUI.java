package presentation.showproposal;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.SelectWidget;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.dto.DroneModelDTO;
import shodrone.base.dronemodel.dto.DroneModelDTOMapper;
import shodrone.base.showproposal.application.services.AddShowProposalService;
import shodrone.base.proposaltemplate.domain.ProposalTemplate;
import shodrone.base.showproposal.domain.ShowProposal;
import shodrone.base.showrequest.domain.ShowRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * UI for creating a show proposal.
 */
public class CreateShowProposalUI extends AbstractUI {
    private final AddShowProposalService proposalService = new AddShowProposalService();

    @Override
    protected boolean doShow() {
        printWelcomeHeader();

        // 🎯 Get available show requests
        Iterable<ShowRequest> availableRequests = proposalService.findShowRequests();
        List<ShowRequest> requestList = new ArrayList<>();
        availableRequests.forEach(requestList::add);

        if (requestList.isEmpty()) {
            printError("❌ No available show requests found! Please create a show request first.");
            return false;
        }

        // 📋 Select a show request
        printSectionHeader("📋 STEP 1: Choose Your Show Request");
        final SelectWidget<ShowRequest> requestSelector = new SelectWidget<>("🎪 Select a show request:", requestList);
        requestSelector.show();
        final ShowRequest selectedRequest = requestSelector.selectedElement();
        if (selectedRequest == null) {
            printWarning("⚠️ No show request selected. Operation canceled.");
            return false;
        }
        printSuccess("✅ Selected: " + selectedRequest.getRequestId().toString());

        // 📄 Get available templates
        Iterable<ProposalTemplate> availableTemplates = proposalService.getAvailableTemplates();
        List<ProposalTemplate> templateList = new ArrayList<>();
        availableTemplates.forEach(templateList::add);

        if (templateList.isEmpty()) {
            printError("❌ No available templates found! Please create a template first.");
            return false;
        }

        // 🎨 Select a template
        printSectionHeader("🎨 STEP 2: Choose Your Proposal Template");
        final SelectWidget<ProposalTemplate> templateSelector = new SelectWidget<>("📝 Select a template:", templateList);
        templateSelector.show();
        final ProposalTemplate selectedTemplate = templateSelector.selectedElement();
        if (selectedTemplate == null) {
            printWarning("⚠️ No template selected. Operation canceled.");
            return false;
        }
        printSuccess("✅ Selected: " + selectedTemplate.getName().getTemplateName());

        // ✍️ Enter description
        printSectionHeader("✍️ STEP 3: Describe Your Amazing Show");
        final String description = Console.readLine("📖 Enter proposal description (make it epic!):");
        if (description == null || description.trim().isEmpty()) {
            printError("❌ Description cannot be empty. Every great show needs a story!");
            return false;
        }
        printSuccess("✅ Description added: \"" + (description.length() > 50 ? description.substring(0, 47) + "..." : description) + "\"");

        // 🚁 Select multiple drone models with quantities
        printSectionHeader("🚁 STEP 4: Build Your Drone Fleet");
        Map<DroneModelDTO, Integer> droneModels = new HashMap<>();
        
        do {
            // Get available drone models
            Iterable<DroneModel> availableDroneModels = proposalService.getAvailableDroneModels();
            List<DroneModel> droneModelList = new ArrayList<>();
            availableDroneModels.forEach(droneModelList::add);

            if (droneModelList.isEmpty()) {
                printError("❌ No available drone models found! Please add drone models to inventory first.");
                return false;
            }

            // 📊 Display current selections
            if (!droneModels.isEmpty()) {
                printCurrentSelection(droneModels);
            }

            // 🎯 Select a drone model
            final SelectWidget<DroneModel> droneModelSelector = new SelectWidget<>("🚁 Choose your drone model:", droneModelList);
            droneModelSelector.show();
            final DroneModel selectedDroneModel = droneModelSelector.selectedElement();
            if (selectedDroneModel == null) {
                printWarning("⚠️ No drone model selected.");
                break;
            }

            // 🔄 Check if this drone model was already selected
            DroneModelDTO selectedDTO = DroneModelDTOMapper.toDTO(selectedDroneModel);
            if (droneModels.containsKey(selectedDTO)) {
                printWarning("⚠️ This drone model has already been selected!");
                boolean updateQuantity = Console.readBoolean("🔄 Do you want to update the quantity? (y/n):");
                if (!updateQuantity) {
                    continue;
                }
            }

            // 📦 Get quantity for this drone model
            printInventoryInfo(selectedDroneModel);
            
            int droneCount;
            do {
                droneCount = Console.readInteger("🔢 Enter number of drones for " + 
                                               selectedDroneModel.getDroneModelName().getDroneModelName() + ":");
                if (droneCount <= 0) {
                    printError("❌ Quantity must be greater than zero!");
                } else if (droneCount > selectedDroneModel.getAmountInInventory()) {
                    printError("❌ Quantity cannot exceed available inventory (" + 
                             selectedDroneModel.getAmountInInventory() + " available)!");
                    droneCount = 0; // Reset to continue loop
                }
            } while (droneCount <= 0);

            // ✅ Add or update the drone model selection
            droneModels.put(selectedDTO, droneCount);
            printSuccess("🎉 Added " + droneCount + " × " + selectedDroneModel.getDroneModelName().getDroneModelName() + " to your fleet!");

        } while (Console.readBoolean("➕ Do you want to add another drone model? (y/n):"));

        // 📝 Validate that at least one drone model was selected
        if (droneModels.isEmpty()) {
            printError("❌ No drone models selected! A show needs drones to fly!");
            return false;
        }

        // 🧮 Calculate total drones from all selected models
        int totalDrones = droneModels.values().stream().mapToInt(Integer::intValue).sum();
        
        // 📊 Display final selection summary
        printFinalSummary(droneModels, totalDrones);

        // 💰 Get insurance amount
        printSectionHeader("💰 STEP 5: Secure Your Investment");
        final double insuranceAmount = Console.readDouble("💵 Enter insurance amount (USD):");
        if (insuranceAmount <= 0.0) {
            printError("❌ Insurance amount should be greater than $0! Protect your investment!");
            return false;
        }
        printSuccess("✅ Insurance set: $" + String.format("%.2f", insuranceAmount));

        try {
            printSectionHeader("🚀 CREATING YOUR SPECTACULAR SHOW PROPOSAL...");
            
            // Create the show proposal
            ShowProposal proposal = proposalService.createShowProposal(
                    selectedRequest.getRequestId().toString(),
                    selectedTemplate.getName().getTemplateName(),
                    droneModels,
                    totalDrones,
                    description,
                    insuranceAmount
            );

            printSuccessHeader();
            System.out.println("🎉 CONGRATULATIONS! Your show proposal has been created successfully! 🎉");
            System.out.println("");
            System.out.println("📋 Proposal Details:");
            System.out.println("   🆔 ID: " + proposal.getId());
            System.out.println("   📊 Status: " + proposal.getStatus());
            System.out.println("   📅 Created: " + proposal.getCreationDate());
            System.out.println("   🚁 Total Drones: " + totalDrones);
            System.out.println("   💰 Insurance: $" + String.format("%.2f", insuranceAmount));
            System.out.println("");
            System.out.println("🌟 Your proposal is ready to amaze! Time to create some sky magic! ✨");
            printFooter();
            
            return true;
        } catch (IllegalArgumentException e) {
            printError("💥 Oops! Something went wrong: " + e.getMessage());
            return false;
        }
    }

    private void printWelcomeHeader() {
        System.out.println("");
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                🚁✨ CREATE SHOW PROPOSAL ✨🚁                ║");
        System.out.println("║              Let's build something spectacular!              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println("");
    }

    private void printSectionHeader(String title) {
        System.out.println("");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("  " + title);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    private void printCurrentSelection(Map<DroneModelDTO, Integer> droneModels) {
        System.out.println("");
        System.out.println("🎯 Your Current Fleet:");
        System.out.println("┌─────────────────────────────────────────────┐");
        int totalSoFar = 0;
        for (Map.Entry<DroneModelDTO, Integer> entry : droneModels.entrySet()) {
            System.out.println("│ 🚁 " + String.format("%-25s", entry.getKey().droneModelName()) + 
                             " │ " + String.format("%3d", entry.getValue()) + " drones │");
            totalSoFar += entry.getValue();
        }
        System.out.println("├─────────────────────────────────────────────┤");
        System.out.println("│ 📊 TOTAL DRONES SO FAR: " + String.format("%18d", totalSoFar) + " │");
        System.out.println("└─────────────────────────────────────────────┘");
        System.out.println("");
    }

    private void printInventoryInfo(DroneModel droneModel) {
        System.out.println("");
        System.out.println("📦 Inventory Check for " + droneModel.getDroneModelName().getDroneModelName());
        System.out.println("   Available: " + droneModel.getAmountInInventory() + " drones 📈");
        System.out.println("");
    }

    private void printFinalSummary(Map<DroneModelDTO, Integer> droneModels, int totalDrones) {
        System.out.println("");
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                    🎯 FINAL FLEET SUMMARY 🎯                  ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        for (Map.Entry<DroneModelDTO, Integer> entry : droneModels.entrySet()) {
            String modelName = entry.getKey().droneModelName();
            int quantity = entry.getValue();
            System.out.println("║ 🚁 " + String.format("%-35s", modelName) + 
                             String.format("%15s", quantity + " drones") + " ║");
        }
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║ 🎯 TOTAL FLEET SIZE: " + String.format("%38s", totalDrones + " DRONES") + " ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
        System.out.println("");
    }

    private void printSuccessHeader() {
        System.out.println("");
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║  🎊🎉🎊🎉🎊🎉  SUCCESS!  🎉🎊🎉🎊🎉🎊  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }

    private void printSuccess(String message) {
        System.out.println("✅ " + message);
    }

    private void printError(String message) {
        System.out.println("❌ " + message);
    }

    private void printWarning(String message) {
        System.out.println("⚠️  " + message);
    }

    private void printFooter() {
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("         🌟 Thank you for using Shodrone! 🌟");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("");
    }

    @Override
    public String headline() {
        return "🚁✨ Create Show Proposal ✨🚁";
    }
}
