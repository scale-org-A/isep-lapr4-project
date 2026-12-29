package shodrone.base.persistence.impl.jpa;

import java.util.Optional;

import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import infrastructure.Application;
import jakarta.persistence.TypedQuery;

public class JpaFigureCategoryRepository
    extends JpaAutoTxRepository<FigureCategory, Long, FigureCategoryName>
    implements FigureCategoryRepository {

    public JpaFigureCategoryRepository(final TransactionalContext tx) {
        // passe "name" em vez de "pk"
        super(tx, "name");
    }

    public JpaFigureCategoryRepository(final String puname) {
        super(puname,
              Application.settings().extendedPersistenceProperties(),
              "name");  // aqui também
    }

    @Override
    public Optional<FigureCategory> findByName(final FigureCategoryName name) {
        // super.ofIdentity já faz SELECT fc FROM FigureCategory fc WHERE fc.name = :name
        return super.ofIdentity(name);
    }

    @Override
    public Optional<FigureCategory> ofIdentity(final FigureCategoryName id) {
        return findByName(id);
    }

    @Override
    public void deleteOfIdentity(final FigureCategoryName id) {
        ofIdentity(id).ifPresent(fc -> super.deleteOfIdentity(id));
    }

    @Override
    public Iterable<FigureCategory> findAll() {
        // 1) Limpa o cache de primeiro nível (EntityManager) antes de buscar
        entityManager().clear();

        // 2) Executa a query normalmente (agora, o EM não “segurará” mais a instância antiga)
        TypedQuery<FigureCategory> query =
            entityManager().createQuery("SELECT fc FROM FigureCategory fc", FigureCategory.class);
        return query.getResultList();
    }
    
    @Override
    public Iterable<FigureCategory> activeCategories() {
        // Retorna apenas categorias activas
        final String jpql = "SELECT fc FROM FigureCategory fc WHERE fc.active = true";
        TypedQuery<FigureCategory> query = entityManager()
            .createQuery(jpql, FigureCategory.class);
        return query.getResultList();
    }
}
