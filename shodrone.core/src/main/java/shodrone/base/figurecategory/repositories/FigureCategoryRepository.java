package shodrone.base.figurecategory.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import shodrone.base.figurecategory.domain.FigureCategory;
import shodrone.base.figurecategory.domain.FigureCategoryName;

import java.util.Optional;

public interface FigureCategoryRepository extends DomainRepository<FigureCategoryName, FigureCategory> {
    Optional<FigureCategory> findByName(FigureCategoryName name);
    Iterable<FigureCategory> activeCategories();
    
}
