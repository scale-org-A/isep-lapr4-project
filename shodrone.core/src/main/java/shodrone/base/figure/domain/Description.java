package shodrone.base.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Embeddable
@Getter
public class Description implements ValueObject {

    @Getter
    private final String description;

    protected Description() {
        //for ORM
        this.description = null;
    }

    public Description(String descriptionName) {
        Preconditions.nonEmpty(descriptionName, "descriptionName cannot be empty.");
        Preconditions.ensure(descriptionName.length() >=3);
        this.description = descriptionName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (Description) obj;
        return this.description.equals(o.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.description);
    }

    @Override
    public String toString() {
        return description;
    }
}
