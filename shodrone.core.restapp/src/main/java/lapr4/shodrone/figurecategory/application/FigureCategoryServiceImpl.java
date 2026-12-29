package lapr4.shodrone.figurecategory.application;

import org.springframework.stereotype.Service;                                  

import lapr4.shodrone.exceptions.BadRequestException;
import lapr4.shodrone.exceptions.ConflictException;
import shodrone.base.figurecategory.application.AddFigureCategoryController;
import shodrone.base.figurecategory.application.ListFigureCategoryController;
import shodrone.base.figurecategory.application.ToggleActivationFigureCategoryController;
import shodrone.base.figurecategory.application.EditFigureCategoryController; 
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;    
import lapr4.shodrone.exceptions.NotFoundException;      


@Service
public class FigureCategoryServiceImpl implements FigureCategoryService {

    private final AddFigureCategoryController addController;
    private final ListFigureCategoryController listController;
    private final EditFigureCategoryController editController;
    private final ToggleActivationFigureCategoryController toggleController;


    public FigureCategoryServiceImpl() {
        this.addController = new AddFigureCategoryController();
        this.listController = new ListFigureCategoryController();
        this.editController = new EditFigureCategoryController();
        this.toggleController = new ToggleActivationFigureCategoryController();

    }

    @Override
    public Iterable<FigureCategoryDTO> findAll() {
        return listController.listFigureCategoryDTOs();
    }

    @Override
    public FigureCategory create(AddFigureCategoryRequest req) {
        try {
            FigureCategory result = addController.addFigureCategory(req.getName(), req.getDescription());
            return result;
        }
        catch (IllegalArgumentException ex) {
            // Pelo menos Uma das Pre-condiçoes do domínio inválidas  → cai em handleIllegalArgument (400)
            throw new BadRequestException(ex.getMessage());
        }
        catch (SecurityException ex) {
             // sem permissão → cai em handleNotFound (404)
            throw new NotFoundException("Utilizador sem permissão para criar categoria");
        }
        catch (IllegalStateException ex) {
            // já existe → cai em handleConflict (409)
            throw new ConflictException("FigureCategory com name '" + req.getName() + "' já existe", ex);
        }
        catch (Exception ex) {
            // outras falhas de persistência → também tratamos como duplicata (409)
            throw new ConflictException("FigureCategory com name '" + req.getName() + "' já existe", ex);
        }
    }

    /**
     * Edita apenas a descrição de uma categoria existente.
     */
    public FigureCategory editDescription(EditFigureCategoryRequest req) {
        try {
            // Usa exatamente getNameBeingEdited() e getNewDescription():
            String currentName = req.getNameBeingEdited();
            String newDesc = req.getNewDescription();
            return editController.editDescription(currentName, newDesc);
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (SecurityException ex) {
            throw new NotFoundException("Utilizador sem permissão para editar categoria");
        } catch (Exception ex) {
            throw new ConflictException(
                "Falha ao editar FigureCategory com name '" + req.getNameBeingEdited() + "'",
                ex
            );
        }
    }

    @Override
    public FigureCategoryDTO toggleActivation(String name) {
        try {
            // chama o controller EAPLI que alterna o estado e retorna a entidade
            FigureCategory updated = toggleController.toggleActivation(name);
            // devolve apenas o DTO
            return updated.toDTO();
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException(ex.getMessage());
        } catch (SecurityException ex) {
            throw new NotFoundException("Sem permissão");
        } catch (Exception ex) {
            throw new ConflictException("Falha ao alternar estado", ex);
        }
    }
}
