package shodrone.base.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Embeddable
@Getter
public class CreationDate implements ValueObject {

    @Column(nullable = false)
    private final LocalDate creationDate;

    public CreationDate() {
        //for ORM
        creationDate = null;
    }

    public CreationDate(final LocalDate creationDate) {
        Preconditions.nonNull(creationDate, "creation date cannot be null.");
        Preconditions.ensure(isCreationDateValid(creationDate), "creation date is invalid.");
        this.creationDate = creationDate;
    }

    private static boolean isCreationDateValid(final LocalDate creationDate) {
        return !creationDate.isAfter(LocalDate.now());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (CreationDate) obj;
        return this.creationDate.equals(o.creationDate);
    }

    @Override
    public int hashCode() {
        return creationDate.hashCode();
    }

    @Override
    public String toString() {
        return creationDate.toString();
    }
}
