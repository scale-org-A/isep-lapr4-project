package presentation.proposaltemplate;

import eapli.framework.presentation.console.AbstractUI;
import shodrone.base.proposaltemplate.application.controller.ConfigureTemplateController;

import java.util.Scanner;

public class ConfigureTemplateUI extends AbstractUI {

    private final ConfigureTemplateController controller;

    public ConfigureTemplateUI() {
        this.controller = new ConfigureTemplateController();
    }

    @Override
    protected boolean doShow() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Configure a New Proposal Template");

        try {
            System.out.print("Enter Template Name: ");
            String name = scanner.nextLine();

            System.out.println("Enter content (type 'EOF' on a new line to finish):");
            StringBuilder contentBuilder = new StringBuilder();
            String line;
            while (!(line = scanner.nextLine()).equals("EOF")) {
                contentBuilder.append(line).append("\n");
            }
            String content = contentBuilder.toString();


            var plugins= controller.getAllTemplatePlugins();
            System.out.println("Available plugins");
            for (var p : plugins) {
                System.out.println(p);
            }

            System.out.print("Enter Plugin: ");
            String plugin = scanner.nextLine();

            controller.configureTemplate(name, content, plugin);
            System.out.println("✅ Template created successfully.");
        } catch (Exception e) {
        e.printStackTrace();
        return false;}
        return true;
    }

    @Override
    public String headline() {
        return "Configure Template";
    }
}
