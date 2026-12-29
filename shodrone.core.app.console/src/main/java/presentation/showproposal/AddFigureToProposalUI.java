package presentation.showproposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.figure.domain.Figure;
import shodrone.base.showproposal.application.AddFigureToProposalController;
import shodrone.base.showproposal.domain.FigureSP;
import shodrone.base.showproposal.domain.ShowProposal;

/**
 * UI para adicionar figuras a uma proposta de show.
 */
public class AddFigureToProposalUI extends AbstractUI {

    private final AddFigureToProposalController ctrl = new AddFigureToProposalController();

    @Override
    protected boolean doShow() {
        System.out.println("=== Add Figure to Proposal ===\n");

        // 1) — Choose Show Proposal (was step 3)
        List<ShowProposal> props = new ArrayList<>();
        ctrl.getAllShowProposals().forEach(props::add);
        if (props.isEmpty()) {
            System.out.println("[ERROR] No show proposals available.");
            return true;
        }
        System.out.println("Available Show Proposals:");
        for (int i = 0; i < props.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, props.get(i).identity());
        }
        int propIdx = Console.readInteger("Choose Show Proposal: ") - 1;
        if (propIdx < 0 || propIdx >= props.size()) {
            System.out.println("[ERROR] Invalid choice.");
            return true;
        }
        ShowProposal chosenProp = props.get(propIdx);

        // 2) — Choose Figure (was step 1)
        List<Figure> figs = new ArrayList<>();
        ctrl.getActiveFigures().forEach(figs::add);
        if (figs.isEmpty()) {
            System.out.println("[ERROR] No figures available.");
            return true;
        }
        System.out.println("\nActive Figures:");
        for (int i = 0; i < figs.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, figs.get(i).getDescription().getDescription());
        }
        int figIdx = Console.readInteger("Choose a Figure: ") - 1;
        if (figIdx < 0 || figIdx >= figs.size()) {
            System.out.println("[ERROR] Invalid choice.");
            return true;
        }
        Figure chosenFig = figs.get(figIdx);

        // 3) — Extract drone types and validate count (was step 2)
        List<String> droneTypes = ctrl.extractDroneTypes(chosenFig);
        int numTypes = droneTypes.size();
        int numModels = chosenProp.getDroneModels().getDroneModels().size();
        if (numTypes < numModels) {
            System.out.println("[ERROR] Figure must have the same or MORE drone types than the number of drone models of the show proposal.");
            return true;
        }
        System.out.println("\nDrone types in chosen figure:");
        for (int i = 0; i < droneTypes.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, droneTypes.get(i));
        }

        // 4) — Map droneTypes → DroneModel + quantity (step 4)
        Map<String, Integer> typeToQty = new HashMap<>();
        Map<String, DroneModel> typeToModel = new HashMap<>();

        Map<DroneModel,Integer> modelCapacity = chosenProp.getDroneModels().getDroneModels();
        List<DroneModel> models = new ArrayList<>(modelCapacity.keySet());

        for (String type : droneTypes) {
            System.out.println("\nChoose model for type “" + type + "”:");
            for (int i = 0; i < models.size(); i++) {
                DroneModel dm = models.get(i);
                System.out.printf("%d) %s (max %d)%n", i + 1, dm.getDroneModelName(), modelCapacity.get(dm));
            }
            int mIdx = Console.readInteger("Select model: ") - 1;
            if (mIdx < 0 || mIdx >= models.size()) {
                System.out.println("[ERROR] Invalid choice.");
                return true;
            }
            DroneModel dm = models.get(mIdx);

            int maxQ = modelCapacity.get(dm);
            int qty = Console.readInteger("Quantity for “" + type + "” (0–" + maxQ + "): ");
            if (qty < 0 || qty > maxQ) {
                System.out.println("[ERROR] Quantity out of range.");
                return true;
            }

            typeToModel.put(type, dm);
            typeToQty.put(type, qty);
        }

        // 5) — New Validation: 
        //    a) All models in proposal must be mapped at least once
        Set<DroneModel> mappedModels = new HashSet<>(typeToModel.values());
        if (!mappedModels.containsAll(modelCapacity.keySet())) {
            System.out.println("[ERROR] You must map every drone model of the proposal at least once.");
            return true;
        }
        //    b) No model is over-allocated
        //       (sum of qtys for a model ≤ its capacity)
        Map<DroneModel,Integer> sumPerModel = new HashMap<>();
        for (Map.Entry<String,Integer> e : typeToQty.entrySet()) {
            DroneModel dm = typeToModel.get(e.getKey());
            sumPerModel.merge(dm, e.getValue(), Integer::sum);
        }
        for (Map.Entry<DroneModel,Integer> e : sumPerModel.entrySet()) {
            int allocated = e.getValue();
            int capacity  = modelCapacity.get(e.getKey());
            if (allocated > capacity) {
                System.out.printf("[ERROR] Over-allocated %s: requested %d but max is %d.%n",
                    e.getKey().getDroneModelName(), allocated, capacity);
                return true;
            }
        }

        // 6) — Choose insertion position (same as before)
        System.out.println("\nCurrent sequence of Figures:");
        List<FigureSP> seq = chosenProp.figureSequence();
        if (seq.isEmpty()) {
            System.out.println("  (no figures in this proposal yet)");
        } else {
            for (int i = 0; i < seq.size(); i++) {
                System.out.printf("%d) %s%n",
                    i + 1,
                    seq.get(i).getFigure().getDescription().getDescription());
            }
        }
        int pos = Console.readInteger("Position for new figure (1–" + (seq.size()+1) + "): ") - 1;
        if (pos < 0 || pos > seq.size()) {
            System.out.println("[ERROR] Invalid position.");
            return true;
        }

        // 7) — Delegate to controller & show result (unchanged até aqui)...
        try {
            ShowProposal updated = ctrl.addFigureToShowProposal(
                chosenProp, chosenFig, typeToQty, typeToModel, pos
            );
            System.out.println("\n>> Figure added successfully!");
            System.out.println("New sequence of Figures:");
            for (int i = 0; i < updated.figureSequence().size(); i++) {
                String desc = updated.figureSequence().get(i)
                    .getFigure().getDescription().getDescription();
                // se for a posição recém-inserida, marca como NEW
                if (i == pos) {
                    System.out.printf("%d) %s NEW%n", i + 1, desc);
                } else {
                    System.out.printf("%d) %s%n", i + 1, desc);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("\n[ERROR] " + e.getMessage());
        }


        return true;
    }


    @Override
    public String headline() {
        return "Add Figure to Proposal";
    }
}