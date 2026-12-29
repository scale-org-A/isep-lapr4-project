package shodrone.base.programminglanguage.domain;

import eapli.framework.general.domain.model.Designation;
import jakarta.persistence.*;
import eapli.framework.domain.model.AggregateRoot;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import shodrone.base.programminglanguage.application.ProgrammingLanguagePlugin;
import shodrone.base.utils.FQClassName;

import java.lang.reflect.InvocationTargetException;

@Getter
@Entity
@Slf4j
public class ProgrammingLanguage implements AggregateRoot<Designation>{

    @Version
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long languageID;

    @Embedded
    @Column(nullable = false)
    private Designation languageName;

    @Embedded
    @Column(nullable = false)
    @AttributeOverride(name = "version", column = @Column(name = "language_version"))
    private LanguageVersion languageVersion;

    @Getter
    private FQClassName handler;

    protected ProgrammingLanguage(){}

    public ProgrammingLanguage(Designation languageName, LanguageVersion languageVersion, FQClassName handler) {
        this.languageName=languageName;
        this.languageVersion=languageVersion;
        this.handler = handler;
    }

    public void changeHandler(String handler) {
        this.handler = FQClassName.valueOf(handler);
    }

    @Override
    public boolean sameAs(Object other) {
        if (this == other){
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        ProgrammingLanguage programmingLanguage= (ProgrammingLanguage) other;
        return languageID != null && languageID.equals(programmingLanguage.languageID);
    }

    @Override
    public int compareTo(Designation other) {
        return AggregateRoot.super.compareTo(other);
    }

    @Override
    public Designation identity() {
        return this.languageName;
    }

    @Override
    public boolean hasIdentity(Designation id) {
        return AggregateRoot.super.hasIdentity(id);
    }

    public ProgrammingLanguagePlugin buildValidator() {
        try {
            return (ProgrammingLanguagePlugin) Class.forName(handler.toString()).getDeclaredConstructor().newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | IllegalArgumentException
                 | InvocationTargetException | NoSuchMethodException | SecurityException ex) {
            log.error("Unable to dynamically load the Plugin", ex);
            throw new IllegalStateException("Unable to dynamically load the Plugin: " + handler.toString(), ex);
        }
    }

    @Override
    public String toString() {
        return "ProgrammingLanguage{" +
                "languageID=" + languageID +
                ", languageName=" + languageName +
                ", languageVersion=" + languageVersion +
                ", handler=" + handler +
                '}';
    }
}