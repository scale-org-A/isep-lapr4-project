package shodrone.base.figurecategory.application;

import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.AuthorizationService;

public class EditFigureCategoryService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryRepository repo =
        PersistenceContext.repositories().categories();


    public FigureCategory editDescription(final String currentName, final String newDescription) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.SHOW_DESIGNER, Roles.POWER_USER);
        
        FigureCategory fc = repo.findByName(FigureCategoryName.valueOf(currentName))
            .orElseThrow(() -> new IllegalArgumentException(
                "Category not found: " + currentName));
        fc.editDescription(newDescription);
        return repo.save(fc);
    }
}
