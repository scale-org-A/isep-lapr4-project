package lapr4.shodrone.figurecategory.application;

/**
 * Payload para criação de uma nova FigureCategory.
 */
public class AddFigureCategoryRequest {

    private String name;

    private String description;

    public AddFigureCategoryRequest() {
    }

    public AddFigureCategoryRequest(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
