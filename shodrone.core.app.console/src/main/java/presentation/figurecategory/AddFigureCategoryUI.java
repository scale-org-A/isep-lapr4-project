package presentation.figurecategory;

import shodrone.base.figurecategory.application.AddFigureCategoryController;
import shodrone.base.figurecategory.application.FigureCategoryAlreadyExistsException;
import shodrone.base.figurecategory.domain.FigureCategory;
import eapli.framework.io.util.Console;
import eapli.framework.presentation.console.AbstractUI;

public class AddFigureCategoryUI extends AbstractUI {

    private final AddFigureCategoryController ctrl = new AddFigureCategoryController();

    @Override
    protected boolean doShow() {
        System.out.println("\n=== Add Figure Category ===\n");

        final String name = Console.readLine("Name of new category");
        final String description = Console.readLine("Description");

        try {
            ctrl.addFigureCategory(name, description);
            System.out.printf(">> Figura categoria '%s' adicionada com sucesso!%n", name);
        } catch (FigureCategoryAlreadyExistsException e) {
            System.out.printf(">> Figura categoria '%s' já existe!%n", name);
        }

        return false;
    }

    @Override
    public String headline() {
        return "Add Figure Category";
    }
}
