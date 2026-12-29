package shodrone.base.showproposal.domain;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import shodrone.base.figure.domain.Figure;

/**
 * Entidade que representa uma ocorrência de Figura numa posição da proposta,
 * com a lista de DroneMappings para esta figura.
 */
@Entity
@Table(name = "FIGURE_SEQUENCE")
@Getter
public class FigureSP {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** A figura escolhida (ACTIVE) */
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "figure_id")
    private Figure figure;

    /** Mapeamentos de droneType → DroneModel + quantidade */
    @ElementCollection
    @CollectionTable(
        name = "FIGURE_DRONE_MAPPING",
        joinColumns = @JoinColumn(name = "figure_sequence_id")
    )
    private List<DroneMapping> droneMappings = new ArrayList<>();

    protected FigureSP() {
        // para JPA
    }

    public FigureSP(final Figure figure, final List<DroneMapping> droneMappings) {
        this.figure        = figure;
        this.droneMappings = droneMappings;
    }
}
