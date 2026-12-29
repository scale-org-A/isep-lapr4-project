package lapr4.shodrone.aggregate.controllers;

import org.springframework.stereotype.Service;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTO;
import shodrone.base.programminglanguage.dto.ProgrammingLanguageDTOMapper;
import shodrone.base.programminglanguage.repositories.ProgrammingLanguageRepository;
import shodrone.base.infrastructure.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;

/**
 * Aggregate controller for programming language operations
 */
@Service
public class ProgrammingLanguageService {

    private final ProgrammingLanguageRepository programmingLanguageRepository;
    private final ProgrammingLanguageDTOMapper mapper;

    /**
     * Constructor with dependency injection
     */
    public ProgrammingLanguageService() {
        this.programmingLanguageRepository = PersistenceContext.repositories().programmingLanguages();
        this.mapper = new ProgrammingLanguageDTOMapper();
    }

    /**
     * Get all programming languages
     * 
     * @return List of all programming languages
     */
    public List<ProgrammingLanguageDTO> getAllProgrammingLanguages() {
        List<ProgrammingLanguage> programmingLanguages = new ArrayList<>();
        programmingLanguageRepository.findAll().forEach(programmingLanguages::add);
        return mapper.toDTOList(programmingLanguages);
    }

    /**
     * Find programming language by ID
     * 
     * @param id The ID of the programming language
     * @return The programming language DTO
     */
    public ProgrammingLanguage getProgrammingLanguageById(String id) {
        try {
            Long langId = Long.parseLong(id);
            return programmingLanguageRepository.findProgrammingLanguageByID(langId);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid programming language ID format");
        }
    }
}
