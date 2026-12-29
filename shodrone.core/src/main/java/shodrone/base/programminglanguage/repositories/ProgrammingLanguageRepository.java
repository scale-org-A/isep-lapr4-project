package shodrone.base.programminglanguage.repositories;

import eapli.framework.domain.repositories.DomainRepository;
import eapli.framework.general.domain.model.Designation;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;

import java.util.List;


public interface ProgrammingLanguageRepository extends DomainRepository<Designation,ProgrammingLanguage> {
    ProgrammingLanguage findProgrammingLanguageByID(Long languageID);
}
