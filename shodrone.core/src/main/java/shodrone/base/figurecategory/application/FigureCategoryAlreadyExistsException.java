package shodrone.base.figurecategory.application;

public class FigureCategoryAlreadyExistsException extends RuntimeException {
    public FigureCategoryAlreadyExistsException(String name) {
        super("Figura categoria '" + name + "' já existe!");
    }
}
