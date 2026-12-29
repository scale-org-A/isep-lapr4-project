package shodrone.base.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.time.LocalDateTime;

@Embeddable
public class FigureCategoryCreatedAt implements ValueObject {

    private LocalDateTime createdAt;

    protected FigureCategoryCreatedAt() {
        // for ORM
        this.createdAt = null;
    }

    public FigureCategoryCreatedAt(final LocalDateTime createdAt) {
        setCreatedAt(createdAt);
    }

    // ---- PRIVATE SETTERS ---------------------------------------------------------------

    private void setCreatedAt(final LocalDateTime newCreatedAt) {
        Preconditions.nonNull(newCreatedAt, "Creation timestamp must be provided");
        this.createdAt = newCreatedAt;
    }

    // ----------------------------------------------------------------------------------

    
    public LocalDateTime dateAndTime(){
        return createdAt;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        FigureCategoryCreatedAt that = (FigureCategoryCreatedAt) obj;
        return createdAt.equals(that.createdAt);
    }

    @Override
    public String toString() {
        return createdAt.toString();
    }
}
