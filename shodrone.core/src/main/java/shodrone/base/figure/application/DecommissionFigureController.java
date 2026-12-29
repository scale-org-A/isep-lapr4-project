package shodrone.base.figure.application;

import shodrone.base.figure.domain.FigureCode;
import shodrone.base.figure.domain.Version;
import shodrone.base.figure.dto.FigureDTO;
import shodrone.base.figure.dto.FigureMapper;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;

import java.util.ArrayList;

/**
 * Controller responsible for decommissioning figures in the system.
 * 
 * This controller implements functionality to manage the lifecycle of figures by allowing
 * active figures to be decommissioned (marked as no longer available). It provides methods
 * to list active figures, find figures by code, and decommission a specific figure.
 * 
 * Decommissioning a figure indicates that it is no longer available for use in drone shows,
 * while preserving its historical record in the system.
 * 
 * @author SHODrone Team
 */
public class DecommissionFigureController {

    private final FigureRepository repo;

    /**
     * Constructs a new DecommissionFigureController with the required repository.
     * The repository is obtained from the PersistenceContext.
     */
    public DecommissionFigureController() {
        this.repo = PersistenceContext.repositories().figure();
    }

    /**
     * Retrieves all active figures from the repository and converts them to DTOs.
     * 
     * Active figures are those that have not been decommissioned and are available for use.
     * 
     * @return An iterable collection of FigureDTO objects representing all active figures
     */
    public Iterable<FigureDTO> listActiveFigures() {
        var activeFigures = this.repo.findAllActiveFigures();
        var figureDTOS = new ArrayList<FigureDTO>();

        for (var figure : activeFigures) {
            figureDTOS.add(FigureMapper.toDTO(figure));
        }
        return figureDTOS;
    }

    /**
     * Retrieves all figures with a specific code from the repository and converts them to DTOs.
     * 
     * This method is useful for finding all versions of a figure with the same code.
     * 
     * @param code The code of the figures to retrieve
     * @return An iterable collection of FigureDTO objects representing all figures with the specified code
     */
    public Iterable<FigureDTO> listAllFiguresWithCode(String code) {
        var figures = this.repo.findFigureByCode(FigureCode.valueOf(code));
        var figureDTOS = new ArrayList<FigureDTO>();
        for (var figure : figures) {
            figureDTOS.add(FigureMapper.toDTO(figure));
        }
        return figureDTOS;
    }

    /**
     * Decommissions a specific figure identified by its code and version.
     * 
     * This method changes the status of the figure to decommissioned, indicating
     * that it is no longer available for use in drone shows.
     * 
     * @param code The code of the figure to decommission
     * @param version The version of the figure to decommission
     * @return true if the figure was successfully decommissioned, false otherwise
     * @throws IllegalArgumentException if no figure with the specified code and version is found
     */
    public boolean decommissionFigure(String code, Integer version) {

        var figure = repo.findByFigureCodeAndVersion(FigureCode.valueOf(code), Version.valueOf(version));
        var selectedFigure = figure.orElseThrow(() ->
                new IllegalArgumentException("Figure not found."));

        if (figure == null) {
            return false;
        }
        selectedFigure.decommissionFigure();
        this.repo.save(selectedFigure);
        return true;
    }


}
