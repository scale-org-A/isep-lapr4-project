package shodrone.base.persistence.impl.in_memory;

import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.repositories.impl.inmemory.InMemoryDomainRepository;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;

import java.util.List;

public class InMemoryProgrammingLanguageRepository extends InMemoryDomainRepository<ProgrammingLanguage, Designation> implements ProgrammingLanguageRepository {


    @Override
    public ProgrammingLanguage findProgrammingLanguageByID(Long languageID) {
        return null;
    }


}
