package shodrone.base.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Lob;
import lombok.Getter;
import shodrone.base.proposaltemplate.domain.TemplateContent;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Embeddable
public class ProposalDocument implements ValueObject {

    @Lob
    private final String document;

    private boolean sent;

    private LocalDate sentDate;

    public ProposalDocument(String document) {
        this.document = document;
        this.sent = false;
        this.sentDate = null;
    }

    public void changeStatus() {
        this.sent = true;
    }

    public void updateSentDate(LocalDate sentDate) {
        this.sentDate = sentDate;
    }

    protected ProposalDocument() {
        document = "";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (ProposalDocument) obj;
        return this.document.equals(o.document);
    }
    @Override
    public int hashCode() {
        return Objects.hash(this.document);
    }

    @Override
    public String toString() {
        return "Document: " + document;
    }
}
