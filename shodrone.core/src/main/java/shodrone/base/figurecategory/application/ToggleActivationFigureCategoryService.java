package shodrone.base.figurecategory.application;

import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;
import eapli.framework.infrastructure.authz.application.AuthorizationService;

/**
 * Serviço para alternar ativo/inativo de FigureCategory.
 */
public class ToggleActivationFigureCategoryService {

    private final AuthorizationService authz = AuthzRegistry.authorizationService();
    private final FigureCategoryRepository repo = PersistenceContext.repositories().categories();

    /**
     * Ativa ou desativa a categoria com este nome.
     *
     * @param rawName nome de negócio da categoria
     * @return a entidade atualizada
     * @throws IllegalArgumentException se não existir
     * @throws SecurityException se sem permissão
     */
    public FigureCategory toggle(final String rawName) {
        authz.ensureAuthenticatedUserHasAnyOf(Roles.SHOW_DESIGNER, Roles.POWER_USER);

        FigureCategoryName key = FigureCategoryName.valueOf(rawName);
        FigureCategory cat = repo.findByName(key)
            .orElseThrow(() -> new IllegalArgumentException("Categoria não encontrada: " + rawName));

        if (cat.isActive()) {
            cat.inactivate();
        } else {
            cat.activate();
        }
        return repo.save(cat);
    }
}
