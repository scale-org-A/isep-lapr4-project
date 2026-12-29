package presentation.figure.ui;

import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.figure.application.SearchFigureController;
import shodrone.base.figure.dto.FigureDTO;

import java.util.HashSet;
import java.util.Scanner;

import static presentation.utils.Utils.*;

public class SearchFigureUI extends AbstractUI {

    private final SearchFigureController controller;

    public SearchFigureUI() {
        this.controller = new SearchFigureController();
    }


    @Override
    protected boolean doShow() {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Select a search option:\n");
        System.out.println("1. Search by Category Name");
        System.out.println("2. Search by Keyword(s)");
        System.out.println("3. Search by Both Category and Keyword(s)\n");
        System.out.print("Option (1/2/3): ");

        String option = scanner.nextLine().trim();

        switch (option) {
            case "1" -> searchByCategory(scanner);
            case "2" -> searchByKeywords(scanner);
            case "3" -> searchByCategoryAndKeywords(scanner);
            default -> System.out.println("Invalid option. Please select 1, 2, or 3.");
        }
        return true;
    }

    private void searchByCategory(Scanner scanner) {
        var categories = controller.displayAvailableCategories();
        System.out.println("\nAvailable Categories in the system:\n");
        for (var category : categories) {
            System.out.println("•" + category.name().name());
        }
        System.out.print("\nEnter category name: ");
        String inputName = scanner.nextLine().trim();

        String matchedName = null;
        for (var category : categories) {
            if (category.name().name().equalsIgnoreCase(inputName)) {
                matchedName = category.name().name(); // use the actual casing
                break;
            }
        }
        if (matchedName == null) {
            System.out.println("Invalid category name. Please try again.");
            return;
        }
        try {
            Iterable<FigureDTO> results = controller.searchByCategoryName(matchedName);
            displayFigures(results);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid category name. Please try again.");
        }
    }

    private void searchByKeywords(Scanner scanner) {
        System.out.print("Enter keyword(s), separated by commas: ");
        String keywordLine = scanner.nextLine();
        HashSet<String> keywords = parseKeywords(keywordLine);
        if (keywords.isEmpty()) {
            System.out.println("No keywords entered.");
            return;
        }
        Iterable<FigureDTO> results = controller.searchByKeyword(keywords);
        displayFigures(results);
    }

    private void searchByCategoryAndKeywords(Scanner scanner) {
        var categories = controller.displayAvailableCategories();
        System.out.println("Available Categories for figures:");
        for (var category : categories) {
            System.out.println(PURPLE + "• " + RESET+ category.name().name());
        }
        System.out.print("Enter category name: ");
        String categoryName = scanner.nextLine().trim();

        System.out.print("Enter keyword(s), separated by commas: \n");
        String keywordLine = scanner.nextLine();
        HashSet<String> keywords = parseKeywords(keywordLine);

        if (keywords.isEmpty()) {
            System.out.println("No keywords entered.");
            return;
        }

        try {
            Iterable<FigureDTO> results = controller.searchByCategoryAndKeyword(categoryName, keywords);
            displayFigures(results);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid category name. Please try again.");
        }
    }

    private HashSet<String> parseKeywords(String line) {
        HashSet<String> keywords = new HashSet<>();
        for (var kw : line.split(",")) {
            var cleaned = kw.trim();
            if (!cleaned.isEmpty()) {
                keywords.add(cleaned);
            }
        }
        return keywords;
    }

    private void displayFigures(Iterable<FigureDTO> figures) {
        boolean found = false;
        System.out.println("\n");
        for (FigureDTO dto : figures) {

            System.out.println("Figure " + PURPLE + dto.figureCode() + RESET);
            System.out.println("Description: " + dto.description());
            System.out.println("Version: " + dto.version());
            System.out.println("Category: " + dto.category());
            System.out.println("Keywords: " + dto.keywords());
            System.out.println("Created at : " + dto.creationDate() + " by " + dto.creator());

            if (dto.customerName() != null) {
                System.out.println("Type: " + RED + "Exclusive Figure " + RESET + "for customer: " + dto.customerName());
            }else {
                System.out.println("Type: " + GREEN + "Public Figure" + RESET);
            }
            System.out.println("\n﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌\n");

            found= true;
        }

        if (!found) {
            System.out.println("⚠️ No figures found!");
        }
    }

    @Override
    public String headline() {
        return "Search Figure";
    }

}

