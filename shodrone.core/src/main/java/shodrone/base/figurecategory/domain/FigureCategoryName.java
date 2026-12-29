package shodrone.base.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import shodrone.base.validation.ValidationPatterns;

@Embeddable
public class FigureCategoryName implements ValueObject, Comparable<FigureCategoryName> {
    private String name;

    protected FigureCategoryName() {
        // for ORM
        this.name = null;
    }

    public FigureCategoryName(final String name) {
        setName(name);
    }

    // ---- PRIVATE SETTERS ---------------------------------------------------------------

    private void setName(final String name) {
        String trimmed = name.trim();
        Preconditions.nonEmpty(trimmed, "Name cannot be empty");
        Preconditions.matches(
            ValidationPatterns.LETTERS_ONLY,
            trimmed,
            "Name must contain only letters (no numbers or whitespace)"
        );
        Preconditions.ensure(
            trimmed.length() <= 100,
            "Name must have at most 100 characters"
        );
        this.name = trimmed.toUpperCase();
    }
    
    // ---- PRIVATE SETTERS ---------------------------------------------------------------


    public String name() {
        return this.name;
    }

    @Override
    public int compareTo(final FigureCategoryName other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FigureCategoryName)) return false;
        final FigureCategoryName that = (FigureCategoryName) obj;
        return this.name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return name;
    }

    public static FigureCategoryName valueOf(final String raw) {
        return new FigureCategoryName(raw);
    }
}
