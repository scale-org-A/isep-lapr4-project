package shodrone.base.persistence.impl.jpa;
import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.*;
import shodrone.base.figure.domain.*;
import shodrone.base.figure.domain.Version;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import java.util.Optional;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;

public class JpaFigureRepository extends JpaAutoTxRepository<Figure, Long, Long> implements FigureRepository {

    public JpaFigureRepository(TransactionalContext tx) {
        super(tx, "id");
    }

    private EntityManager getEntityManager(){
        EntityManagerFactory factory= Persistence.createEntityManagerFactory("backoffice");
        EntityManager manager= factory.createEntityManager();
        return manager;
    }
    @Override
    public Figure save(Figure entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Cannot save null entity");
        }
        EntityManager em = getEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Figure result;
        if (entity.getId() == null) {
            em.persist(entity);
            result = entity;
        } else {
            Figure managed = em.find(Figure.class, entity.getId());
            if (managed != null) {
                result = em.merge(entity);
            } else {
                em.persist(entity);
                result = entity;
            }
        }
        tx.commit();
        em.close();
        return result;
    }

    @Override
    public Iterable<Figure> findAllPublicFigures() {
        final var query = entityManager().createQuery(
                "SELECT f FROM Figure f " +
                        "WHERE f.exclusivityClause IS NULL " +
                        "AND f.status = :status",
                Figure.class
        );
        query.setParameter("status", FigureCatalogueStatus.ACTIVE);
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findAllActiveFigures() {
        final var query = entityManager().createQuery(
                "SELECT f FROM Figure f " +
                        "WHERE f.status = :status",
                Figure.class
        );
        query.setParameter("status", FigureCatalogueStatus.ACTIVE);
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findFigureByCode(FigureCode figureCode) {
        final var query = entityManager().createQuery(
                "SELECT f FROM Figure f " +
                        "WHERE f.figureCode = :code" +
                        " AND f.status = :status ",
                Figure.class
        );
        query.setParameter("code", figureCode);
        query.setParameter("status", FigureCatalogueStatus.ACTIVE);
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findByCategoryName(FigureCategoryName categoryName) {
        final var query = entityManager().createQuery(
                "SELECT f FROM Figure f  " +
                        "WHERE f.category.name = :category" +
                        " AND f.status= :status",
                Figure.class
        );
        query.setParameter("category", categoryName);
        query.setParameter("status", FigureCatalogueStatus.ACTIVE);
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findByKeyword(Set<Keyword> keywords) {
        final var query = entityManager().createQuery(
                "SELECT DISTINCT f FROM Figure f " +
                        "JOIN f.keywords k " +
                        "WHERE k IN :keywords" +
                        " AND f.status=:status",
                Figure.class
        );
        query.setParameter("keywords", keywords);
        query.setParameter("status", FigureCatalogueStatus.ACTIVE);
        return query.getResultList();
    }

    @Override
    public Iterable<Figure> findByCategoryNameAndKeyword(FigureCategoryName categoryName, Set<Keyword> keywords) {
        final var query = entityManager().createQuery(
                "SELECT DISTINCT f FROM Figure f " +
                        "JOIN f.keywords k " +
                        "WHERE k IN :keywords" +
                        " AND f.category.name = :category" +
                        " AND f.status = :status"
                , Figure.class
        );
        query.setParameter("keywords", keywords);
        query.setParameter("category", categoryName);
        query.setParameter("status", FigureCatalogueStatus.ACTIVE);
        return query.getResultList();    }

    @Override
    public Optional<Figure> findByFigureCodeAndVersion(FigureCode code, Version version) {
        final var query = entityManager().createQuery(
                "SELECT f FROM Figure f WHERE f.figureCode = :code" +
                        " AND f.version = :version" +
                        " AND f.status = :status",
                Figure.class
        );
        query.setParameter("code", code);
        query.setParameter("status", FigureCatalogueStatus.ACTIVE);

        query.setParameter("version", version);


        return query.getResultStream().findFirst();
    }


    public void forEach(Consumer<? super Figure> action) {
        super.forEach(action);
    }


    public Spliterator<Figure> spliterator() {
        return super.spliterator();
    }
}
