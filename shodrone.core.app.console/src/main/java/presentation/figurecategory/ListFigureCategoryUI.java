package presentation.figurecategory;

import shodrone.base.figurecategory.application.ListFigureCategoryController;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;
import eapli.framework.presentation.console.AbstractListUI;
import eapli.framework.visitor.Visitor;

/**
 * UI que lista apenas os DTOs de FigureCategory, desacoplando do domínio.
 */
public class ListFigureCategoryUI extends AbstractListUI<FigureCategoryDTO> {

    private final ListFigureCategoryController controller = 
        new ListFigureCategoryController();

    @Override
    protected Iterable<FigureCategoryDTO> elements() {
        return controller.listFigureCategoryDTOs();
    }

    @Override
    protected Visitor<FigureCategoryDTO> elementPrinter() {
        return new FigureCategoryDTOPrinter();
    }

    @Override
    protected String elementName() {
        return "Figure Category";
    }

    @Override
    protected String listHeader() {
        return "FIGURE CATEGORIES (DTO)";
    }

    @Override
    protected String emptyMessage() {
        return "No figure categories available.";
    }

    @Override
    public String headline() {
        return "List Figure Categories";
    }
}
