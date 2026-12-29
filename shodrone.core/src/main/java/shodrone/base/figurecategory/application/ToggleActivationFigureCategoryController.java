package shodrone.base.figurecategory.application;

import eapli.framework.application.UseCaseController;
import shodrone.base.figurecategory.application.viadto.ListFigureCategoryDTOService;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;

/**
 * Controller para caso de uso de ativar/desativar categoria.
 */
@UseCaseController
public class ToggleActivationFigureCategoryController {

    private final ToggleActivationFigureCategoryService svc = new ToggleActivationFigureCategoryService();

    private final ListFigureCategoryDTOService tsvc = new ListFigureCategoryDTOService();

    /**
     * Devolve apenas os DTOs de categorias activas.
     */
    public Iterable<FigureCategoryDTO> listFigureCategoryDTOs() {
        return tsvc.allFigureCategories();
    }
    /**
     * Alterna entre ativo e inativo.
     *
     * @param rawName nome de negócio
     * @return categoria atualizada
     */
    public FigureCategory toggleActivation(final String rawName) {
        return svc.toggle(rawName);
    }
}
