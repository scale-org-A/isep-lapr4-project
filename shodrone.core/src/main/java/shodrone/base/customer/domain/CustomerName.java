package shodrone.base.customer.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class CustomerName implements ValueObject {
    private final String name;

    protected CustomerName() {
        // for ORM
        this.name = null;
    }

    public CustomerName(String name) {
        Preconditions.nonEmpty(name, "Customer name cannot be empty");
        Preconditions.ensure(name.length() <= 100, "Customer name must have at most 100 characters");
        this.name = name;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (CustomerName) obj;
        return this.name.equals(o.name);
    }

    @Override
    public String toString() {
        return name;
    }
} 