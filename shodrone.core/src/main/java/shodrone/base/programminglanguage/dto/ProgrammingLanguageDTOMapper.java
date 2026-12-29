package shodrone.base.programminglanguage.dto;


import shodrone.base.programminglanguage.domain.ProgrammingLanguage;

import java.util.ArrayList;
import java.util.List;

public class ProgrammingLanguageDTOMapper {
    
    public ProgrammingLanguageDTO toDTO(ProgrammingLanguage programmingLanguage){
        return new ProgrammingLanguageDTO(programmingLanguage.getLanguageID(), programmingLanguage.getLanguageName().toString(), programmingLanguage.getLanguageVersion().toString(), programmingLanguage.getHandler().toString());
    }
    
    public List<ProgrammingLanguageDTO> toDTOList(List<ProgrammingLanguage> programmingLanguageList){
        List<ProgrammingLanguageDTO> programmingLanguageDTOList = new ArrayList<>();
        
        for(ProgrammingLanguage model : programmingLanguageList){
            programmingLanguageDTOList.add(toDTO(model));
        }
        
        return programmingLanguageDTOList;
    }

    public String getProgrammingLanguageName(ProgrammingLanguageDTO selectedLanguage) {
        return selectedLanguage.languageName();
    }

    public Long getProgrammingLanguageId(ProgrammingLanguageDTO selectedLanguage) {
        return selectedLanguage.languageID();
    }
}
