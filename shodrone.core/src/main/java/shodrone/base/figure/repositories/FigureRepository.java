package shodrone.base.figure.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.base.figure.domain.Figure;
import shodrone.base.figure.domain.FigureCode;
import shodrone.base.figure.domain.Keyword;
import shodrone.base.figure.domain.Version;
import shodrone.base.figurecategory.domain.FigureCategoryName;
import java.util.Optional;
import java.util.Set;

public interface FigureRepository extends DomainRepository<Long, Figure> {

    Iterable<Figure> findAllPublicFigures();
    Iterable<Figure> findAllActiveFigures();
    Iterable<Figure> findByCategoryName(FigureCategoryName categoryName);
    Iterable<Figure> findFigureByCode(FigureCode figureCode);
    Iterable<Figure> findByKeyword(Set<Keyword> keywords);
    Iterable<Figure> findByCategoryNameAndKeyword(FigureCategoryName categoryName, Set<Keyword> keywords);
    Optional<Figure> findByFigureCodeAndVersion(FigureCode code, Version version);



    default boolean containsFigureWithCodeAndVersion(FigureCode code, Version version) {
        return findByFigureCodeAndVersion(code, version).isPresent();
    }
}
