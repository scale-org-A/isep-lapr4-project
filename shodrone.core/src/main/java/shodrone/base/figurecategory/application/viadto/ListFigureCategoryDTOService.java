package shodrone.base.figurecategory.application.viadto;

import java.util.ArrayList;
import java.util.List;

import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.dto.FigureCategoryDTO;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import eapli.framework.application.ApplicationService;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import shodrone.base.user_management.domain.Roles;
import shodrone.base.infrastructure.persistence.PersistenceContext;

@ApplicationService
public class ListFigureCategoryDTOService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryRepository repo = PersistenceContext.repositories().categories();

    /**
     * Returns DTOs for all categories.
     */
    public Iterable<FigureCategoryDTO> allFigureCategories() {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.SHOW_DESIGNER, Roles.POWER_USER);
        return toDTO(repo.findAll());
    }

    /**
     * Returns DTOs for active categories only.
     */
    public Iterable<FigureCategoryDTO> activeFigureCategories() {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.SHOW_DESIGNER, Roles.POWER_USER);
        return toDTO(repo.activeCategories());
    }

    private Iterable<FigureCategoryDTO> toDTO(Iterable<FigureCategory> cats) {
        List<FigureCategoryDTO> list = new ArrayList<>();
        for (FigureCategory fc : cats) {
            list.add(fc.toDTO());
        }
        return list;
    }
}
