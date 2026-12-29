package presentation.figure.ui;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.figure.application.DecommissionFigureController;
import shodrone.base.figure.dto.FigureDTO;

import java.util.Scanner;

import static presentation.utils.Utils.*;
import static presentation.utils.Utils.GREEN;

public class DecommissionFigureUI extends AbstractUI {


    private final DecommissionFigureController controller;

    public DecommissionFigureUI() {
        this.controller = new DecommissionFigureController();
    }

    @Override
    protected boolean doShow() {
        Scanner scanner = new Scanner(System.in);

        var activeFigures = displayActiveFigures();
        if (!activeFigures.iterator().hasNext()) {
            System.out.println("⚠️ No active figures found to be decommissioned");
            return false;
        }

        System.out.println(PURPLE + "─────── Active figures: ───────" + RESET);
        for (var figure : activeFigures) {
            System.out.println("Figure " + PURPLE + figure.figureCode() + RESET);
            System.out.println("Description: " + figure.description());
            System.out.println("Version: " + figure.version());
            System.out.println("Category: " + figure.category());
            System.out.println("Keywords: " + figure.keywords());
            System.out.println("Created at : " + figure.creationDate() + " by " + figure.creator());

            if (figure.customerName() != null) {
                System.out.println("Type: " + RED + "Exclusive Figure " + RESET + "for customer: " + figure.customerName());
            }else {
                System.out.println("Type: " + GREEN + "Public Figure" + RESET);
            }
            System.out.println("\n﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌﹌\n");

        }

        String code;
        Iterable<FigureDTO> figuresByCode;
        while (true) {
            System.out.print("\nEnter the code of the figure to decommission (or type 'cancel' to abort): ");
            code = scanner.nextLine();

            if (code.equalsIgnoreCase("cancel")) {
                System.out.println("Operation cancelled.");
                return false;
            }

            try {
                figuresByCode = controller.listAllFiguresWithCode(code);
                if (!figuresByCode.iterator().hasNext()) {
                    System.out.println("⚠️ No figures found with the code: " + code + ". Please try again.");
                } else {
                    break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("⚠️ Invalid code format. " + e.getMessage());
            } catch (Exception e) {
                System.out.println("⚠️ Unexpected error: " + e.getMessage());
                return false;
            }
        }

        System.out.println("Available versions for code '" + code + "':");
        for (var f : figuresByCode) {
            System.out.println("Version: " + f.version());
        }

        int version;
        while (true) {
            System.out.print("\nEnter the version of the figure to decommission (or type 'cancel' to abort): ");
            String versionInput = scanner.nextLine();

            if (versionInput.equalsIgnoreCase("cancel")) {
                System.out.println("Operation cancelled.");
                return false;
            }

            try {
                version = Integer.parseInt(versionInput);
                boolean versionExists = false;
                for (var f : figuresByCode) {
                    if (f.version() == version) {
                        versionExists = true;
                        break;
                    }
                }

                if (!versionExists) {
                    System.out.println("⚠️ No figure with version " + version + " found for code " + code + ". Please try again.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Please enter a valid number for the version.");
            }
        }

        String confirm = Console.readLine("Are you sure you want to decommission this figure with code "
                + code + " version: " + version + "? (y/n)");
        if (!confirm.trim().equalsIgnoreCase("y")) {
            System.out.println("Operation cancelled!");
            return false;
        }

        var success = controller.decommissionFigure(code, version);

        if (success) {
            System.out.println("✔ Figure with code " + code + " successfully decommissioned!");
            return true;
        } else {
            System.out.println("⚠️ No figure found with the provided code and version!");
            return false;
        }
    }

    @Override
    public String headline() {
        return "Decommission a Figure";
    }

    public Iterable<FigureDTO> displayActiveFigures() {
      return this.controller.listActiveFigures();
    }
}
