package shodrone.base.persistence.impl.in_memory;

import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.repositories.FigureCategoryRepository;

import java.util.Optional;

public class InMemoryFigureCategoryRepository
    extends InMemoryDomainRepository<FigureCategory, FigureCategoryName>
    implements FigureCategoryRepository {


    @Override
    public FigureCategory save(final FigureCategory entity) {
        if (entity == null) throw new IllegalArgumentException("Cannot save null");
        return super.save(entity);
    }

    @Override
    public Optional<FigureCategory> findByName(final FigureCategoryName name) {
        // usa ofIdentity (que busca por business identity)
        return super.ofIdentity(name);
    }

    @Override
    public Iterable<FigureCategory> activeCategories() {
        throw new UnsupportedOperationException();
    }
}
