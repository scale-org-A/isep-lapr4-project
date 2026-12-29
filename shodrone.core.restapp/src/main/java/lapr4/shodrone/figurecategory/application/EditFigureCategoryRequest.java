package lapr4.shodrone.figurecategory.application;

/**
 * Payload para editar a descrição de uma FigureCategory.
 */
public class EditFigureCategoryRequest {

    private String nameBeingEdited; // nome atual da categoria
    private String newDescription;  // nova descrição a ser aplicada

    public EditFigureCategoryRequest() {
    }

    public EditFigureCategoryRequest(String nameBeingEdited, String newDescription) {
        this.nameBeingEdited = nameBeingEdited;
        this.newDescription = newDescription;
    }

    public String getNameBeingEdited() {
        return nameBeingEdited;
    }

    public void setNameBeingEdited(String nameBeingEdited) {
        this.nameBeingEdited = nameBeingEdited;
    }

    public String getNewDescription() {
        return newDescription;
    }

    public void setNewDescription(String newDescription) {
        this.newDescription = newDescription;
    }
}
