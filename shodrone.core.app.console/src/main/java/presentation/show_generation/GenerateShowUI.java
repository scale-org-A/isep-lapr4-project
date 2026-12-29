package presentation.show_generation;

import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;
import eapli.framework.presentation.console.ListWidget;
import shodrone.base.dsl.application.controller.ValidateDSLController;
import shodrone.base.show_generation.application.GenerateShowController;

import java.util.ArrayList;
import java.util.List;

public class GenerateShowUI extends AbstractUI {

    private final GenerateShowController ctrl;
    private final ValidateDSLController dslCtrl;

    public GenerateShowUI() {
         this.ctrl = new GenerateShowController();
         this.dslCtrl=new ValidateDSLController();
    }

    @Override
    protected boolean doShow() {
        List<String> dslFiles = new ArrayList<>();
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("┌──────────────────────────────────────────────┐");
            System.out.println("│              SHOW GENERATION MENU            │");
            System.out.println("└──────────────────────────────────────────────┘");
            System.out.println();

            if (!dslFiles.isEmpty()) {
                System.out.println("Current DSL files in show:");
                ListWidget<String> widget = new ListWidget<>("DSL Files", dslFiles);
                widget.show();
                System.out.println();
            }

            System.out.println("1. Add DSL file path");
            System.out.println("2. Generate show");
            System.out.println("0. Cancel / Return");
            int option = Console.readOption(0, 2, 0);

            switch (option) {
                case 0:
                    running = false;
                    break;
                case 1:
                    String path = Console.readLine("Insert DSL file path (or empty to cancel): ");
                    if (!path.trim().isEmpty()) {
                        dslFiles.add(path.trim());
                    }
                    break;
                case 2:
                    if (dslFiles.isEmpty()) {
                        System.out.println("No DSL files provided. Please add at least one file.");
                        break;
                    }
                    boolean success = ctrl.generateShow(dslFiles);
                    if (success) {
                        System.out.println("✅ Show generation completed successfully.");
                    } else {
                        System.out.println("❌ Failed to generate show. Check errors above.");
                    }
                    Console.readLine("Press ENTER to continue...");
                    running = false;
                    break;
            }
        }
        return true;
    }

    @Override
    public String headline() {
        return "Show Generation";
    }
}
