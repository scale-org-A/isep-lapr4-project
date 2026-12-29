package show_generation;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import shodrone.base.show_generation.generator.ShowGenerator;
import show_generation.gen.dsl_show_grammarLexer;
import show_generation.gen.dsl_show_grammarParser;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ShowGenerationService implements ShowGenerator {
    
    private final ShowGenerationProgram generator;

    public ShowGenerationService(){
        this.generator=new ShowGenerationProgram();
    }

    @Override
    public boolean generateShow(List<String> filePaths) {
        if(filePaths==null || filePaths.isEmpty()){
            System.err.println("No file paths provided for show generation.");
            return false;
        }
        try {
            for(String filePath : filePaths){
                Path path = Path.of(filePath);
                if(!Files.exists(path)){
                    System.err.println("File not found: "+filePath);
                    return false;
                }

                CharStream input = CharStreams.fromPath(path);
                dsl_show_grammarLexer lexer = new dsl_show_grammarLexer(input);
                CommonTokenStream tokens = new CommonTokenStream(lexer);
                dsl_show_grammarParser parser = new dsl_show_grammarParser(tokens);
                ParseTree tree = parser.start();
                if (parser.getNumberOfSyntaxErrors() > 0) {
                    System.err.println("Syntax errors found in DSL file: " + filePath);
                    return false;
                }

                generator.visit(tree);
            }

            String finalOutput = generator.buildFinalOutput();
            Path outputDir = Path.of(System.getProperty("user.dir"), "lprog", "sprint3", "us348");
            if(!Files.exists(outputDir)){
                Files.createDirectories(outputDir);
            }
            Path outputPath = outputDir.resolve("final_show.txt");
            Files.writeString(outputPath, finalOutput, StandardCharsets.UTF_8);
            System.out.println(" Show generation completed. Output saved to " + outputPath.toAbsolutePath());
            return true;
        } catch (IOException e){
            System.err.println("I/O error during show generation: "+e.getMessage());
            return false;
        } catch (Exception e) {
            System.err.println("Unexpected error during show generation: " + e.getMessage());
            return false;
        }
    }
}
