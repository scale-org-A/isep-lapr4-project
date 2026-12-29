package presentation.figurecategory;

import shodrone.base.figurecategory.application.EditFigureCategoryController;
import shodrone.base.figurecategory.application.ListFigureCategoryController;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

import java.util.ArrayList;
import java.util.List;

public class EditFigureCategoryUI extends AbstractUI {

    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_RESET = "\u001B[0m";

    private final EditFigureCategoryController editCtrl = new EditFigureCategoryController();

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Select a Figure Category to Edit ===\n");

        Iterable<FigureCategoryDTO> dtos = editCtrl.listFigureCategoryDTOs();
        List<FigureCategoryDTO> listCategories = new ArrayList<>();
        int idx = 1;

        for (FigureCategoryDTO dto : dtos) {
            
            listCategories.add(dto);            
            System.out.printf("%s%d)%s %s%n",
                ANSI_GREEN,
                idx++,
                ANSI_RESET,
                dto.name
            );
        }

        System.out.println("0) Cancel");

        int choice = Console.readInteger("Choose category number (0-" + listCategories.size() + "): ");
        if (choice < 0 || choice > listCategories.size()) {
            System.out.println("[ERROR] Invalid option");
            return false;
        }
        if (choice == 0) return false;

        FigureCategoryDTO selected = listCategories.get(choice - 1);
        String previewDescription = selected.description;

        boolean exit = false;
        
        while (!exit) {
            System.out.println("\nEditing '" + selected.name + "'");
            System.out.println("1) Edit Description");
            System.out.println("0) Back");
            int opt = Console.readInteger("Option (0-2): ");

            switch (opt) {
                case 1:
                    previewDescription = editDescription(selected, previewDescription);
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("[ERROR] Invalid option");
            }
}

        return false;
    }


    private String editDescription(FigureCategoryDTO dto, String previewDescription) {
        String newDesc = Console.readLine("New description [" + previewDescription + "]: ");
        try {
            editCtrl.editDescription(dto.name, newDesc);
            System.out.println("Description updated to: " + newDesc);
            previewDescription = newDesc;
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
        return previewDescription;
    }

    @Override
    public String headline() {
        return "Edit Figure Category";
    }
}





