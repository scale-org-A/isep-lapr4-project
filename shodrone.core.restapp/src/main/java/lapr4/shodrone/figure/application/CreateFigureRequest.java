package lapr4.shodrone.figure.application;

public class CreateFigureRequest {
    private String name;
    private String description;
    private String designationCode;
    private String categoryId;

    public CreateFigureRequest() {}

    public CreateFigureRequest(String name, String description, String designationCode, String categoryId) {
        this.name = name;
        this.description = description;
        this.designationCode = designationCode;
        this.categoryId = categoryId;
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

    public String getDesignationCode() {
        return designationCode;
    }

    public void setDesignationCode(String designationCode) {
        this.designationCode = designationCode;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }
}
