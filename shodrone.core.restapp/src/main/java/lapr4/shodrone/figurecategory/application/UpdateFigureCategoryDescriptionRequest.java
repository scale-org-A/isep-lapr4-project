package lapr4.shodrone.figurecategory.application;

/**
 * DTO para a payload de PATCH /api/figurecategories/{name}.
 * Recebe apenas o novo valor de descrição.
 */
public class UpdateFigureCategoryDescriptionRequest {

    private String newDescription;

    public UpdateFigureCategoryDescriptionRequest() {
    }

    public UpdateFigureCategoryDescriptionRequest(String newDescription) {
        this.newDescription = newDescription;
    }

    public String getNewDescription() {
        return newDescription;
    }

    public void setNewDescription(String newDescription) {
        this.newDescription = newDescription;
    }
}
