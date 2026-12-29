package shodrone.base.figurecategory.application;

import jakarta.persistence.PersistenceException;
import eapli.framework.domain.repositories.TransactionalContext;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;
import shodrone.base.user_management.domain.Roles;
import eapli.framework.infrastructure.authz.application.AuthorizationService;
import eapli.framework.infrastructure.authz.application.AuthzRegistry;

public class AddFigureCategoryService {

    private final AuthorizationService authz =
        AuthzRegistry.authorizationService();

    // criamos um TransactionalContext
    private final TransactionalContext txCtx =
        PersistenceContext.repositories().newTransactionalContext();

    // passamos o ctx ao repository
    private final FigureCategoryRepository repo =
        PersistenceContext.repositories().categories(txCtx);

    

    public FigureCategory add(final String name, final String description) {
        // DEBUG: chegou no método

        // 1) Verifica permissão
        try {
            authz.ensureAuthenticatedUserHasAnyOf(Roles.SHOW_DESIGNER, Roles.POWER_USER);
        } catch (Exception e) {
            throw e;
        }

        // 2) FAZENDO A VALIDAÇÃO ANTES DE QUALQUER TRANSAÇÃO
        //    Apenas instanciamos o VO; se ele lançar IAE, paramos aqui e não iniciamos transação.
        try {
            new FigureCategory(name, description); // Isso já invoca FigureCategoryName e FigureCategoryDescription
        } catch (IllegalArgumentException ex) {
            throw ex; // Sobe para o service (que converterá em BadRequestException)
        }

        // 3) Se chegou até aqui, tudo que o VO precisa passar já passou, então abrimos transação:
        txCtx.beginTransaction();
        try {
            // Precisamos recriar a instância porque o objeto acima não foi salvo
            final FigureCategory newCat = new FigureCategory(name, description);

            final FigureCategory saved = repo.save(newCat);

            txCtx.commit();
            return saved;

        } catch (PersistenceException pe) {
            txCtx.rollback();
            throw pe;
        }
    }

}
