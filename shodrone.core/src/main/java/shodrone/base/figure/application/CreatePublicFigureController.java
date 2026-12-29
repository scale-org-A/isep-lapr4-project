package shodrone.base.figure.application;

import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.UserSession;
import eapli.framework.infrastructure.authz.domain.model.SystemUser;
import shodrone.base.figure.domain.*;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Optional;


/**
 * Controller responsible for creating public figures in the system.
 *
 * It is part of the public figure management functionality which allows
 * show designers to create figures for public catalogue to be used for drone shows.
 *
 * @author SHODrone Team
 */


public class CreatePublicFigureController {
    private FigureRepository repo;
    private FigureCategoryRepository categoryRepo;
    private AuthorizationService authService;

    public CreatePublicFigureController() {
        this.repo = PersistenceContext.repositories().figure();
        this.categoryRepo = PersistenceContext.repositories().categories();
        this.authService = AuthzRegistry.authorizationService();

    }

    /**
     * Registers a new {@link Figure} with the provided attributes.
     *
     * @param code             the code that uniquely identifies the figure
     * @param description      the textual description of the figure
     * @param versionNumber    the version number of the figure
     * @param categoryName     the name of the category to which the figure belongs
     * @param selectedKeywords a set of keywords associated with the figure
     * @return the registered {@link Figure}
     * @throws IllegalArgumentException if the category name is invalid or a figure with the same code and version already exists
     */

    public Figure createFigure(String code, String description, int versionNumber, String categoryName,
                               HashSet<String> selectedKeywords) {

        var figureCode = new FigureCode(code);
        var desc = new Description(description);
        var version = new Version(versionNumber);
        var creation = new CreationDate(LocalDate.now());

        var creator = getUserSession();

        Optional<FigureCategory> category = categoryRepo.findByName(FigureCategoryName.valueOf(categoryName));

        var selectedCategory = category.orElseThrow(() ->
                new IllegalArgumentException("Category with name '" + categoryName + "' not found."));

        HashSet<Keyword> keywords = new HashSet<>();
        for (String kw : selectedKeywords) {
            keywords.add(new Keyword(kw));
        }

        if (repo.containsFigureWithCodeAndVersion(figureCode, version)) {
            throw new IllegalArgumentException("A figure with code " + code + " and version " + versionNumber + " already exists.");
        }

        var figure = new Figure(figureCode, desc, version,
                FigureCatalogueStatus.ACTIVE, selectedCategory, null,
                creation, null, null, keywords, creator);

        return repo.save(figure);
    }

    public SystemUser getUserSession(){

        Optional<UserSession> session = authService.session();

        var selectedSession = session.orElseThrow(() ->
                new IllegalArgumentException("Session not found."));

        return selectedSession.authenticatedUser();
    }
}
