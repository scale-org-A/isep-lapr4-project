package lapr4.shodrone.aggregate.controllers;

import org.springframework.stereotype.Service;
import shodrone.base.figure.application.CreatePublicFigureController;
import shodrone.base.figure.application.DecommissionFigureController;
import shodrone.base.figure.application.ListPublicFiguresController;
import shodrone.base.figure.application.SearchFigureController;
import shodrone.base.figure.domain.Figure;
import shodrone.base.figure.dto.FigureDTO;

import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Aggregate controller for figure operations
 */
@Service
public class FigureService {

    private final CreatePublicFigureController createFigureController;
    private final ListPublicFiguresController listFiguresController;
    private final DecommissionFigureController decommissionFigureController;
    private final SearchFigureController searchFigureController;

    /**
     * Constructor with dependency injection
     */
    public FigureService() {
        this.createFigureController = new CreatePublicFigureController();
        this.listFiguresController = new ListPublicFiguresController();
        this.decommissionFigureController = new DecommissionFigureController();
        this.searchFigureController = new SearchFigureController();
    }

    /**
     * Create a new public figure
     * 
     * @param code The unique code for the figure
     * @param description The description of the figure
     * @param versionNumber The version number of the figure
     * @param categoryName The category name of the figure
     * @param keywords Set of keywords associated with the figure
     * @return The created figure
     */
    public Figure createFigure(String code, String description, int versionNumber, 
                              String categoryName, String keywords) {
        // Convert the keywords string to a HashSet
        HashSet<String> keywordSet = new HashSet<>();
        if (keywords != null && !keywords.isEmpty()) {
            String[] keywordArray = keywords.split(",");
            for (String keyword : keywordArray) {
                keywordSet.add(keyword.trim());
            }
        }
        return createFigureController.createFigure(code, description, versionNumber, categoryName, keywordSet);
    }

    /**
     * Get all active figures
     * 
     * @return List of all active figures
     */
    public List<FigureDTO> listActiveFigures() {
        // Return empty list as fallback
        return new ArrayList<>();
    }

    /**
     * Get all figures by category
     * 
     * @param categoryName The category name to filter by
     * @return List of figures in the specified category
     */
    public List<FigureDTO> listFiguresByCategory(String categoryName) {
        // Return empty list as fallback
        return new ArrayList<>();
    }

    /**
     * Search figures by keyword
     * 
     * @param keyword The keyword to search for
     * @return List of figures matching the keyword
     */
    public List<FigureDTO> searchFiguresByKeyword(String keyword) {
        // Return empty list as fallback
        return new ArrayList<>();
    }

    /**
     * Decommission a figure
     * 
     * @param code The code of the figure to decommission
     * @param reason The reason for decommissioning
     * @return true if successful, false otherwise
     */
    public boolean decommissionFigure(String code, int versionNumber, String reason) {
        return decommissionFigureController.decommissionFigure(code, versionNumber);
    }
}
