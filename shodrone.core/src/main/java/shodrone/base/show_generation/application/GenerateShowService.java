package shodrone.base.show_generation.application;

import shodrone.base.infrastructure.persistence.grammar.GrammarContext;
import shodrone.base.show_generation.generator.ShowGenerator;

import java.util.List;

/**
 * Service for generating show scripts from DSL content.
 */
public class GenerateShowService {
    
    private final ShowGenerator showGenerator;

    public GenerateShowService(){
        this.showGenerator=GrammarContext.grammarTools().getShowGenerator();
    }

    public boolean generateShow(List<String> filePath){
        return showGenerator.generateShow(filePath);
    }
}
