package shodrone.base.figure.application;

import eapli.framework.application.UseCaseController;
import shodrone.base.figure.dto.FigureDTO;
import shodrone.base.figure.dto.FigureMapper;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import java.util.ArrayList;

/**
 * Controller responsible for listing public figures in the system.
 * 
 * This controller implements functionality to retrieve all public figures
 * from the figure repository and convert them to DTOs for presentation.
 * It is part of the public figure management functionality which allows
 * users to view available figures for drone shows.
 * 
 * @author SHODrone Team
 */

@UseCaseController
public class ListPublicFiguresController {
    private final FigureRepository repo;

    /**
     * Constructs a new ListPublicFiguresController with the required repository.
     * The repository is obtained from the PersistenceContext.
     */
    public ListPublicFiguresController() {
        this.repo = PersistenceContext.repositories().figure();
    }

    /**
     * Retrieves all public figures from the repository and converts them to DTOs.
     * 
     * This method queries the figure repository for all public figures and maps
     * each domain entity to its corresponding DTO representation for presentation.
     * 
     * @return An iterable collection of FigureDTO objects representing all public figures
     */
    public Iterable<FigureDTO> listPublicFigures() {


       var publicFigures = repo.findAllPublicFigures();
       var figureDTOs = new ArrayList<FigureDTO>();

       for(var figure : publicFigures) {
           figureDTOs.add(FigureMapper.toDTO(figure));
       }

       return figureDTOs;
    }
}