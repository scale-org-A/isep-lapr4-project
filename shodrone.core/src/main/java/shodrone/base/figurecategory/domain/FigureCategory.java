package shodrone.base.figurecategory.domain;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;

import shodrone.base.figurecategory.dto.FigureCategoryDTO;
import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.domain.model.DomainEntities;
import eapli.framework.representations.dto.DTOable;

/**
 * A figure category used to classify figures in the catalogue.
 * Ensures unique name, mandatory description, and audit timestamps.
 */
@Entity
@Table(uniqueConstraints = {@UniqueConstraint(columnNames = {"name"})})
public class FigureCategory implements AggregateRoot<FigureCategoryName>, DTOable<FigureCategoryDTO> {

    private static final long serialVersionUID = 1L;

    @Version
    private Long version;

    // ——— CHAVES ———

    /** Surrogate PK técnico */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    /** Business-key imutável: identity do agregado */
    @Column(nullable = false, unique = true)
    private FigureCategoryName name;

    // ——— OUTROS ATRIBUTOS ———

    @Column(nullable = false)
    private FigureCategoryDescription description;

    @Column(nullable = false)
    private boolean active;

    @Column(nullable = false)
    private FigureCategoryCreatedAt createdAt;

    @Column(nullable = false)
    private FigureCategoryLastModified lastModified;

    // ——— CONSTRUTOR PARA ORM ———
    protected FigureCategory() {
    }

    // ——— CONSTRUTOR PÚBLICO COM AUTO-DELEGAÇÕES ———

    public FigureCategory(final String rawName, final String rawDescription) {
        setName(rawName);
        setDescription(rawDescription);
        setCreatedAt();
        setLastModified();
        setActive(true);
    }


    // ——— PRIVATE SETTERS COM GUARDS ———
    
    private void setName(final String name) {
        this.name = FigureCategoryName.valueOf(name);
    }

    private void setDescription(final String rawDescription) {
        this.description = new FigureCategoryDescription(rawDescription);
    }


    private void setCreatedAt() {
        this.createdAt =  new FigureCategoryCreatedAt(LocalDateTime.now());
    }

    private void setLastModified() {
        this.lastModified = new FigureCategoryLastModified(LocalDateTime.now());

    }

    private void setActive(final boolean active) {
        this.active = active;
        setLastModified();
    }

    // ——— Intention Revealing Interface ———

    public void activate() {
        setActive(true);
        setLastModified();
    }

    public void inactivate() {
        setActive(false);
        setLastModified();
    }

    public void editDescription(final String rawDescription) {
        setDescription(rawDescription);
        setLastModified();
    }

    public FigureCategoryName name() {
        return name;
    }

    public FigureCategoryDescription description() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime createdAt() {
        return createdAt.dateAndTime();
    }

    public LocalDateTime lastModified() {
        return lastModified.dateAndTime();
    }

    // ——— Identity do agregado = business-key ———

    @Override
    public FigureCategoryName identity() {
        return name;
    }


    @Override
    public boolean hasIdentity(final FigureCategoryName id) {
        return identity().equals(id);
    }


    // ——— DTO ———

    @Override
    public FigureCategoryDTO toDTO() {
        return new FigureCategoryDTO(
            name.name(),
            description.description(),
            active,
            createdAt.dateAndTime(),
            lastModified.dateAndTime()
        );
    }

    // ——— equals / hashCode / sameAs ———

    @Override
    public boolean sameAs(final Object other) {
        if (this == other) return true;
        if (!(other instanceof FigureCategory)) return false;
        final FigureCategory that = (FigureCategory) other;
        return DomainEntities.areEqual(this, that)
                && description.equals(that.description)
                && active == that.active
                && createdAt.equals(that.createdAt)
                && lastModified.equals(that.lastModified);
    }

    @Override
    public int hashCode() {
        return DomainEntities.hashCode(this);
    }

    @Override
    public boolean equals(final Object o) {
        return sameAs(o);
    }


    @Override
    public String toString() {
        return identity().toString();
    }
}
