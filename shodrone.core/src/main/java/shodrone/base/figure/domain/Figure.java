package shodrone.base.figure.domain;

import eapli.framework.domain.model.AggregateRoot;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import eapli.framework.validations.Preconditions;
import jakarta.persistence.*;
import lombok.Getter;
import shodrone.base.figurecategory.domain.FigureCategory;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Entity
@Table(
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"figureCode", "version"}),
                @UniqueConstraint(columnNames = {"description"})
        }
)
public class Figure implements AggregateRoot<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Embedded
    //business id
    private FigureCode figureCode;

    @Embedded
    @AttributeOverride(name = "description", column = @Column(name = "description", nullable = false, unique = true))
    private Description description;

    @Embedded
    private Version version;

    @Enumerated(EnumType.STRING)
    private FigureCatalogueStatus status;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "category_id")
    private FigureCategory category;

    @ElementCollection
    private Set<Keyword> keywords = new HashSet<>();

    @Embedded
    private DSLCode dslCode;

    @Embedded
    private CreationDate creationDate;

    @Embedded
    private LastStatusUpdateDate statusLastUpdateDate;

    @Embedded
    private ExclusivityClause exclusivityClause;


    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    private SystemUser creator;


    protected Figure() {
        //for ORM
    }

    public Figure(FigureCode figureCode, Description description, Version version,
                  FigureCatalogueStatus status, FigureCategory category, DSLCode dslCode,
                  CreationDate creationDate, LastStatusUpdateDate lastStatusUpdateDate,
                  ExclusivityClause exclusivityClause,
                  HashSet<Keyword> keywords, SystemUser creator) {
        Preconditions.noneNull(figureCode, description, version, status, category, creationDate, keywords);
        this.figureCode = figureCode;
        this.description = description;
        this.version = version;
        this.status = status;
        this.category = category;
        this.dslCode = dslCode;
        this.creationDate = creationDate;
        this.statusLastUpdateDate = lastStatusUpdateDate;
        this.exclusivityClause = exclusivityClause;
        this.keywords = keywords;
        this.creator = creator;

    }

    public void decommissionFigure() {
        this.status = FigureCatalogueStatus.DECOMMISSIONED;
        this.statusLastUpdateDate = new LastStatusUpdateDate(LocalDate.now());
    }

    @Override
    public int compareTo(Long other) {
        return AggregateRoot.super.compareTo(other);
    }

    @Override
    public Long identity() {
        return this.id;
    }

    @Override
    public boolean hasIdentity(Long id) {
        return this.id != null && this.id.equals(id);
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;

        Figure figure = (Figure) other;
        return Objects.equals(id, figure.id) &&
                Objects.equals(figureCode, figure.figureCode) &&
                Objects.equals(version, figure.version) &&
                status == figure.status &&
                Objects.equals(category, figure.category) &&
                Objects.equals(keywords, figure.keywords) &&
                Objects.equals(dslCode, figure.dslCode) &&
                Objects.equals(creationDate, figure.creationDate) &&
                Objects.equals(statusLastUpdateDate, figure.statusLastUpdateDate) &&
                Objects.equals(exclusivityClause, figure.exclusivityClause);
    }
}
