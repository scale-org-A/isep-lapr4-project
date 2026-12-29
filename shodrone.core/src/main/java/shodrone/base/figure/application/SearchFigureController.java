package shodrone.base.figure.application;

import shodrone.base.figure.domain.Keyword;
import shodrone.base.figure.dto.FigureDTO;
import shodrone.base.figure.dto.FigureMapper;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;

import java.util.HashSet;
import java.util.Set;

public class SearchFigureController {


    /**
     * Controller responsible for searching figures in the system.
     *
     * This controller implements functionality to retrieve all figures
     * from the figure repository and convert them to DTOs for presentation.
     * It is part of the public figure management functionality which allows
     * users to search available figures by keyword, category or combination of both.
     *
     * @author SHODrone Team
     */


    private FigureRepository repo;
    private FigureCategoryRepository categoryRepo;

    public SearchFigureController() {
        this.repo = PersistenceContext.repositories().figure();
        this.categoryRepo = PersistenceContext.repositories().categories();
    }

    /**
     * Searches for all figures that belong to the given category.
     *
     * @param categoryName the name of the category to filter by (case-insensitive)
     * @return an iterable of {@link FigureDTO} matching the specified category
     * @throws IllegalArgumentException if the category name is invalid
     */

    public Iterable<FigureDTO> searchByCategoryName(String categoryName) {
        var category=FigureCategoryName.valueOf(categoryName);
        var figures=repo.findByCategoryName(category);
        var figureDTOs=new HashSet<FigureDTO>();
        for(var figure:figures) {
            figureDTOs.add(FigureMapper.toDTO(figure));
        }
        return figureDTOs;
    }

    /**
     * Searches for all figures that contain at least one of the given keywords.
     *
     * @param keywords a set of keyword strings to search for (case-insensitive)
     * @return an iterable of {@link FigureDTO} whose keywords match any from the provided set
     */

    public Iterable<FigureDTO> searchByKeyword(Set<String> keywords) {
        var filteredKeywords=new HashSet<Keyword>();
        for (var keyword : keywords) {
            filteredKeywords.add(Keyword.valueOf(keyword.toLowerCase()));
        }
        var figures=repo.findByKeyword(filteredKeywords);
        var figureDTOs=new HashSet<FigureDTO>();
        for(var figure:figures) {
            figureDTOs.add(FigureMapper.toDTO(figure));
        }
        return figureDTOs;
    }

    /**
     * Searches for all figures that belong to the specified category and also match any of the given keywords.
     *
     * @param category the name of the category to filter by
     * @param keywords a set of keyword strings to match
     * @return an iterable of {@link FigureDTO} matching both the category and at least one keyword
     * @throws IllegalArgumentException if the category name is invalid
     */

    public Iterable<FigureDTO> searchByCategoryAndKeyword(String category, Set<String> keywords) {

        var categoryName=FigureCategoryName.valueOf(category.toLowerCase());
        var filteredKeywords=new HashSet<Keyword>();
        for (var keyword : keywords) {
            filteredKeywords.add(Keyword.valueOf(keyword));
        }
        var figures = repo.findByCategoryNameAndKeyword(categoryName, filteredKeywords);
        var figureDTOs=new HashSet<FigureDTO>();
        for (var figure:figures) {
            figureDTOs.add(FigureMapper.toDTO(figure));
        }
        return figureDTOs;
    }

    /**
     * Retrieves all available figure categories from the repository.
     *
     * @return an iterable of {@link FigureCategory} objects
     */

    public Iterable<FigureCategory> displayAvailableCategories() {
        return categoryRepo.findAll();
    }
}
