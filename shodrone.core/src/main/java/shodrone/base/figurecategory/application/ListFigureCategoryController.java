package shodrone.base.figurecategory.application;

import eapli.framework.application.UseCaseController;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;
import shodrone.base.figurecategory.application.viadto.ListFigureCategoryDTOService;


@UseCaseController
public class ListFigureCategoryController {

    private final ListFigureCategoryDTOService svc = new ListFigureCategoryDTOService();

    /**
     * Devolve apenas os DTOs de categorias activas.
     */
    public Iterable<FigureCategoryDTO> listFigureCategoryDTOs() {
        return svc.allFigureCategories();
    }

}
