package shodrone.base.figure.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
public class DSLCode implements ValueObject {

    @Lob
    private final String dsl;

    protected DSLCode() {
        //for ORM
        this.dsl = null;
    }

    public DSLCode(final String code) {
        this.dsl = code;
    }

    @Override
    public String toString() {
        return dsl;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (DSLCode) obj;
        return this.dsl.equals(o.dsl);
    }

    @Override
    public int hashCode() {
        return dsl.hashCode();
    }
}

