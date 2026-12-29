package shodrone.base.proposaltemplate.domain;

import eapli.framework.domain.model.AggregateRoot;
import jakarta.persistence.*;
import lombok.Getter;
import shodrone.base.figure.domain.CreationDate;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a template that can be used for creating show proposals.
 * Templates provide standardized structures for different types of drone shows.
 */
@Getter
@Entity
public class ProposalTemplate implements AggregateRoot<Long> {
    @Version
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Embedded
    private TemplateName name;

    @Embedded
    private TemplateContent content;

    @Embedded
    private CreationDate creationDate;
    
    @Column(nullable = false)
    private boolean active;

    private String plugin;


    /**
     * Protected constructor for ORM
     */
    protected ProposalTemplate() {
        // Required by ORM
    }

    /**
     * Constructs a new ProposalTemplate with the specified attributes.
     *
     * @param name The name of the template
     * @param context A description of what this template provides
     */

    public ProposalTemplate(TemplateName name, TemplateContent context, String plugin) {
        
        this.name = name;
        this.content = context;
        this.plugin = plugin;
        this.creationDate = new CreationDate(LocalDate.now());
        this.active = true;
    }

    /**
     * Activates this template, making it available for use in proposals.
     */
    public void activate() {
        this.active = true;
    }

    /**
     * Deactivates this template, making it unavailable for use in proposals.
     */
    public void deactivate() {
        this.active = false;
    }

    // Getters are provided by Lombok @Getter annotations

    public boolean isActive() {
        return active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProposalTemplate that = (ProposalTemplate) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public boolean sameAs(Object other) {
        if (!(other instanceof ProposalTemplate)) {
            return false;
        }
        
        final ProposalTemplate that = (ProposalTemplate) other;
        return this.equals(that);
    }

    
    @Override
    public Long identity() {
        return this.id;
    }

    @Override
    public String toString() {
        return "ProposalTemplate{" +
                ", name='" + name + '\'' +
                ", active=" + active +
                ", creationDate=" + creationDate +
                "plugin='" + plugin + '\'' +
                '}';
    }
}
