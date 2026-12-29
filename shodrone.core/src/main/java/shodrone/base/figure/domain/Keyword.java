package shodrone.base.figure.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;


@Getter
@Embeddable
public class Keyword implements ValueObject {

    @Column(nullable = false)
    private final String name;

    protected Keyword() {
        //for ORM
        this.name = null;
    }

    public Keyword(String keyword) {
        Preconditions.nonEmpty(keyword, "keyword cannot be empty");
        Preconditions.noneNull(keyword, "keyword cannot be null");
        Preconditions.ensure(keyword.trim().length() >=3, "keyword should have at least 3 characters");
        this.name = keyword.trim().toLowerCase();
    }

    public static Keyword valueOf(String keyword) {
        return new Keyword(keyword.toLowerCase());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (Keyword) obj;
        return this.name.equals(o.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }

    @Override
    public String toString() {
        return name;
    }
}
