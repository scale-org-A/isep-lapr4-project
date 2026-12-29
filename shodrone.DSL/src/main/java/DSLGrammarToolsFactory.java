import java.util.HashSet;
import java.util.Set;

public class DSLGrammarToolsFactory {

    private static final String DSL_TYPE = "DSL";

    public DSLGrammarToolsFactory() {
        // Simple factory for DSL grammar tools
    }

    public Set<String> getSupportedDSLTypes() {
        Set<String> supportedTypes = new HashSet<>();
        supportedTypes.add(DSL_TYPE);
        return supportedTypes;
    }

    public boolean isDSLTypeSupported(String dslType) {
        return DSL_TYPE.equals(dslType);
    }

    public String getMainDSLType() {
        return DSL_TYPE;
    }
} 