package presentation.figurecategory;

import shodrone.base.figurecategory.application.ListFigureCategoryController;
import shodrone.base.figurecategory.application.ToggleActivationFigureCategoryController;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

import java.util.ArrayList;
import java.util.List;

public class ToggleActivationFigureCategoryUI extends AbstractUI {

    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_RED   = "\u001B[31m";
    private static final String ANSI_RESET = "\u001B[0m";

    private final ToggleActivationFigureCategoryController toggleCtrl =
        new ToggleActivationFigureCategoryController();

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Activate/Inactivate Figure Category ===\n");

        // 1) Buscar todos os DTOs
        Iterable<FigureCategoryDTO> dtos = toggleCtrl.listFigureCategoryDTOs();
        List<FigureCategoryDTO> list = new ArrayList<>();
        int idx = 1;
        for (FigureCategoryDTO dto : dtos) {
            list.add(dto);
            // mostra nome + estado colorido
            String status = dto.active
                ? ANSI_GREEN + "Active" + ANSI_RESET
                : ANSI_RED   + "Inactive" + ANSI_RESET;
            System.out.printf("%d) %s [%s]%n", idx++, dto.name, status);
        }

        if (list.isEmpty()) {
            System.out.println("No categories available.");
            return false;
        }

        System.out.println("0) Cancel");

        // 2) Ler escolha
        int choice = Console.readInteger("Choose category number (0-" + list.size() + "): ");
        if (choice < 0 || choice > list.size()) {
            System.out.println("[ERROR] Invalid option");
            return false;
        }
        if (choice == 0) return false;

        FigureCategoryDTO selected = list.get(choice - 1);
        boolean currentlyActive = selected.active;

        // 3) Confirmar ação
        String action = currentlyActive ? "deactivate" : "activate";
        boolean confirm = Console.readBoolean(
            "Selected '" + selected.name + "' is currently " +
            (currentlyActive ? "Active" : "Inactive") +
            ". Do you want to " + action + " it? (y/n): "
        );
        if (!confirm) {
            System.out.println("Operation cancelled.");
            return false;
        }

        try {
            toggleCtrl.toggleActivation(selected.name);
            System.out.println("Category '" + selected.name + "' is now " +
                (currentlyActive ? "Inactive." : "Active."));
        } catch (IllegalArgumentException | SecurityException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }

        return false;
    }

    @Override
    public String headline() {
        return "Activate/Inactivate Figure Category";
    }
}
