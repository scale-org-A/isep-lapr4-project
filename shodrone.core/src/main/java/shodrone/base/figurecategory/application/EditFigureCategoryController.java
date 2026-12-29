package shodrone.base.figurecategory.application;

import eapli.framework.application.UseCaseController;
import shodrone.base.figurecategory.application.viadto.ListFigureCategoryDTOService;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;

@UseCaseController
public class EditFigureCategoryController {

    private static final EditFigureCategoryService editSvc = new EditFigureCategoryService();
    private static final ListFigureCategoryDTOService listSvc = new ListFigureCategoryDTOService();


    public FigureCategory editDescription(final String currentName, final String newDescription) {
        return editSvc.editDescription(currentName, newDescription);
    }

    public Iterable<FigureCategoryDTO> listFigureCategoryDTOs() {
        return listSvc.allFigureCategories();
    }   
}
