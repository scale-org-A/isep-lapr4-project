package shodrone.base.programminglanguage.dto;

public record ProgrammingLanguageDTO (
     Long languageID,
     String languageName,
     String languageVersion,
     String handler)
{
    @Override
    public String toString() {
        return languageName + " " + languageVersion + " (ID: " + languageID + ", Handler: " + handler + ")";
    }
}


