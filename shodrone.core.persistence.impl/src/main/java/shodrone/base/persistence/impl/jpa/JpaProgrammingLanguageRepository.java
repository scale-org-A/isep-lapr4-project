package shodrone.base.persistence.impl.jpa;

import eapli.framework.domain.repositories.TransactionalContext;
import eapli.framework.general.domain.model.Designation;
import eapli.framework.infrastructure.repositories.impl.jpa.JpaAutoTxRepository;
import jakarta.persistence.*;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;

import java.util.List;
import java.util.Optional;

public class JpaProgrammingLanguageRepository extends JpaAutoTxRepository<ProgrammingLanguage,Long, Designation> implements ProgrammingLanguageRepository {

    public JpaProgrammingLanguageRepository(TransactionalContext tx){
        super(tx, "id");
    }

    public JpaProgrammingLanguageRepository(String persistenceUnitName) {
        super(persistenceUnitName, "languageName");
    }

    @Override
    public ProgrammingLanguage findProgrammingLanguageByID(Long id){
        TypedQuery<ProgrammingLanguage> query = super.createQuery(
                "SELECT p FROM ProgrammingLanguage p WHERE p.languageID = :id", ProgrammingLanguage.class
        );
        query.setParameter("id", id);
        return query.getSingleResult();
    }
}
