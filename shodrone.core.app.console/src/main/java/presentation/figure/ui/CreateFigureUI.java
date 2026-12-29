package presentation.figure.ui;

import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.figure.application.CreatePublicFigureController;
import shodrone.base.figure.application.SearchFigureController;

import java.util.*;

public class CreateFigureUI extends AbstractUI {

    //TODO : include creator

    private final CreatePublicFigureController controller;
    private final SearchFigureController searchController;

    public CreateFigureUI() {
        this.controller = new CreatePublicFigureController();
        this.searchController = new SearchFigureController();
    }
    private final Scanner scanner = new Scanner(System.in);

    public boolean doShow() {
        try {
            System.out.println("\n─────── Create New Public Figure ───────\n ");

            String code;
            while (true) {
                System.out.print("Enter Figure Code (format FXXX, or type 'cancel' to abort): ");
                code = scanner.nextLine().trim();
                if (code.equalsIgnoreCase("cancel")) return false;
                if (code.matches("F\\d{3}")) break;
                System.out.println("⚠️ Invalid code format. It must be 'FXXX' where X are digits.");
            }

            String description;
            while (true) {
                System.out.print("Enter Description (min 3 chars): ");
                description = scanner.nextLine().trim();
                if (description.length() >= 3) break;
                System.out.println("⚠️ Description must be at least 3 characters long.");
            }

            int version;
            while (true) {
                System.out.print("Enter Version (non-negative integer): ");
                String versionInput = scanner.nextLine().trim();
                try {
                    version = Integer.parseInt(versionInput);
                    if (version >= 0) break;
                    else System.out.println("⚠️ Version must be a non-negative number.");
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Please enter a valid number.");
                }
            }

            System.out.println("Enter Category Name : ");

            System.out.println("\n─────── Available Categories ───────\n ");
            for (var category : searchController.displayAvailableCategories()) {
                System.out.println("• " + category.name().name());
            }
            System.out.println("\n─────────────────────────────────── \n");
            String categoryName = scanner.nextLine().trim();

            var keywords = new HashSet<String>();
            while (keywords.isEmpty()) {
                while (true) {
                    System.out.print("Enter a keyword (at least 3 chars), or leave blank to finish: ");
                    String keyword = scanner.nextLine().trim();
                    if (keyword.isBlank()) {
                        if (keywords.isEmpty()) {
                            System.out.println("⚠️ You must enter at least one keyword.");
                        } else {
                            break;
                        }
                    } else if (keyword.length() < 3) {
                        System.out.println("⚠️ Keyword must be at least 3 characters long.");
                    } else {
                        keywords.add(keyword);
                    }
                }
            }
            controller.createFigure(code, description, version, categoryName, keywords);
            System.out.println("✔ Public Figure created successfully.");
            return true;

        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Unexpected error: " + e.getMessage());
        }

        return false;
    }

    @Override
    public String headline() {
        return "Create Public Figure";
    }

}

