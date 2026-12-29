package lapr4.shodrone.figurecategory.application;

import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;


/**
 * Serviço de aplicação para operações CRUD e de estado sobre FigureCategory.
 */
public interface FigureCategoryService {

    /**
     * Retorna todas as FigureCategories.
     */
    Iterable<FigureCategoryDTO> findAll();

    /**
     * Cria uma nova FigureCategory.
     */
    FigureCategory create(AddFigureCategoryRequest req);

    /**
     * Edita apenas a descrição de uma categoria já existente.
     */
    FigureCategory editDescription(EditFigureCategoryRequest req);

    /**
    * Marca como Ativo ou Inativo.
    */
    FigureCategoryDTO toggleActivation(String name);

}