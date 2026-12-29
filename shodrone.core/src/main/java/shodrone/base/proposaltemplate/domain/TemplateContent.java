package shodrone.base.proposaltemplate.domain;

import eapli.framework.validations.Preconditions;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.Getter;

import javax.print.DocFlavor;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Getter

public class TemplateContent implements Serializable {

    @Column(nullable = false)
    @Lob
    private final String content;


    protected TemplateContent() {
        this.content = null;
    }
    public TemplateContent(String content) {
        Preconditions.noneNull(content, "content cannot be null!");
        this.content = content;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (TemplateContent) obj;
        return this.content.equals(o.content);
    }

    public static TemplateContent valueOf(final String content) {
        return new TemplateContent(content);
    }


    @Override
    public int hashCode() {
        return Objects.hash(this.content);
    }

    @Override
    public String toString() {
        return this.content ;
    }

}

