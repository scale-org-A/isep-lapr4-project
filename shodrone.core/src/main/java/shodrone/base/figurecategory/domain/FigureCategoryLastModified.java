package shodrone.base.figurecategory.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;

import java.time.LocalDateTime;


@Embeddable
public class FigureCategoryLastModified implements ValueObject {

    private LocalDateTime lastModified;

    protected FigureCategoryLastModified() {
        // for ORM
        this.lastModified = null;
    }

    public FigureCategoryLastModified(final LocalDateTime lastModified) {
        setLastModified(lastModified);
    }
    
    // ---- PRIVATE SETTERS ---------------------------------------------------------------
    

    private void setLastModified(LocalDateTime newLastModified) {
        Preconditions.nonNull(newLastModified, "Last‐modified timestamp must be provided");
        this.lastModified = newLastModified;
    }

    // ----------------------------------------------------------------------------------

    public LocalDateTime dateAndTime(){
        return lastModified;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        FigureCategoryLastModified that = (FigureCategoryLastModified) obj;
        return lastModified.equals(that.lastModified);
    }

    @Override
    public String toString() {
        return lastModified.toString();
    }
}
