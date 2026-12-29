package shodrone.base.proposaltemplate.domain;

import eapli.framework.domain.model.ValueObject;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.Objects;

@Getter
@Embeddable
public class TemplateName implements ValueObject {

    @Column(nullable = false, unique = true)
    private final String templateName;

    protected TemplateName() {
        //for ORM
        this.templateName = null;
    }

    public TemplateName(String templateName) {
        Preconditions.nonEmpty(templateName, "template name cannot be empty.");
        Preconditions.ensure(templateName.length() >=3, "template name should at least have more than 2 characters.");
        this.templateName = templateName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (TemplateName) obj;
        return this.templateName.equals(o.templateName);
    }


    public static TemplateName valueOf(final String name) {
        return new TemplateName(name);
    }


    @Override
    public int hashCode() {
        return Objects.hash(this.templateName);
    }

    @Override
    public String toString() {
        return templateName;
    }

}
