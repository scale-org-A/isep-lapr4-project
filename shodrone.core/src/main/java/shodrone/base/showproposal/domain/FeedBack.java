package shodrone.base.showproposal.domain;

import eapli.framework.domain.model.ValueObject;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.Objects;

@Embeddable
@Getter
public class FeedBack implements ValueObject {

    private final String feedback;

    public FeedBack(String feedback) {
        this.feedback = feedback;
    }

    protected FeedBack() {
        this.feedback = null;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        else if (obj == null || this.getClass() != obj.getClass())
            return false;

        var o = (FeedBack) obj;
        return this.feedback.equals(o.feedback);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.feedback);
    }

    @Override
    public String toString() {
        return "Feedback given :" + feedback;
    }
}
