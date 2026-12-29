package shodrone.base.persistence.impl.in_memory;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.base.figure.domain.Figure;
import shodrone.base.figure.domain.FigureCode;
import shodrone.base.figure.domain.Keyword;
import shodrone.base.figure.domain.Version;
import shodrone.base.figure.repositories.FigureRepository;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import shodrone.base.figurecategory.domain.FigureCategory;

import java.security.Key;
import java.util.Optional;
import java.util.Set;

public class InMemoryFigureRepository extends InMemoryDomainRepository<Figure, Long> implements FigureRepository {
    @Override
    public Iterable<Figure> findAllPublicFigures() {
        return null;
    }

    @Override
    public Iterable<Figure> findAllActiveFigures() {
        return null;
    }

    @Override
    public Iterable<Figure> findByCategoryName(FigureCategoryName categoryName) {
        return null;
    }

    @Override
    public Iterable<Figure> findFigureByCode(FigureCode code) {
        return null;
    }

    @Override
    public Iterable<Figure> findByKeyword(Set<Keyword> keyword) {
        return null;
    }

    @Override
    public Iterable<Figure> findByCategoryNameAndKeyword(FigureCategoryName categoryName, Set<Keyword> keywords) {
        return null;
    }

    @Override
    public Optional<Figure> findByFigureCodeAndVersion(FigureCode code, Version version) {
        return Optional.empty();
    }

    @Override
    public Figure save(Figure entity) {
        return null;
    }
}
