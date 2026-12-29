package shodrone.base.figurecategory.application;

import eapli.framework.application.UseCaseController;
import shodrone.base.figurecategory.domain.FigureCategory;

/**
 * Controller do caso de uso "Adicionar Figura Category".
 */
@UseCaseController
public class AddFigureCategoryController {

    private final AddFigureCategoryService service = new AddFigureCategoryService();

    /**
     * Tenta criar uma nova FigureCategory.
     *
     * @param name        business‐key (VO dentro da entidade)
     * @param description descrição (VO dentro da entidade)
     * @return a FigureCategory criada
     * @throws IllegalStateException se houver violações de negócio (nome duplicado, etc)
     * @throws SecurityException se o utilizador não tiver permissão
     */
    public FigureCategory addFigureCategory(final String name, final String description) {
        return service.add(name, description);
    }
}
