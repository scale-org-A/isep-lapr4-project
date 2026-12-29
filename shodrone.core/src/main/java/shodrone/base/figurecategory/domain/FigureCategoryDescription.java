package shodrone.base.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

@Embeddable
public class FigureCategoryDescription implements ValueObject {
    private String description;

    protected FigureCategoryDescription() {
        // for ORM
        this.description = null;
    }

    public FigureCategoryDescription(final String description) {
        setDescription(description);
    }

    // ---- PRIVATE SETTERS ---------------------------------------------------------------

    private void setDescription(final String description) {
        Preconditions.nonEmpty(description, "Figure category description cannot be empty");
        Preconditions.ensure(description.length() <= 255, "Figure category description must have at most 255 characters");
        this.description = description;
    }

    // ----------------------------------------------------------------------------------

    public String description() {
        return this.description;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FigureCategoryDescription)) return false;
        final FigureCategoryDescription that = (FigureCategoryDescription) obj;
        return this.description.equals(that.description);
    }

    @Override
    public int hashCode() {
        return description.hashCode();
    }

    @Override
    public String toString() {
        return description;
    }
}
