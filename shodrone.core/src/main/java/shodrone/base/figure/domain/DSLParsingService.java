package shodrone.base.figure.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Service for extracting DroneType identifiers from a DSLCode,
 * with debug output to verify the DSL content.
 */
public class DSLParsingService {

    private static final Pattern DRONE_TYPE_PATTERN =
        Pattern.compile("DroneType\\s+(\\w+);");

    public static List<String> extractDroneTypes(final DSLCode dslCode) {
        // Debug: check if the VO itself is null
        if (dslCode == null) {
            System.out.println("DEBUG: DSLCode is null");
            return Collections.emptyList();
        }

        // Retrieve the raw DSL string
        String dsl = dslCode.getDsl();
        System.out.println("DEBUG: DSL content = \"" + dsl + "\"");

        // Debug: check if the DSL text is null or blank
        if (dsl == null) {
            System.out.println("DEBUG: DSL string is null");
            return Collections.emptyList();
        }
        if (dsl.isBlank()) {
            System.out.println("DEBUG: DSL string is blank");
            return Collections.emptyList();
        }

        // Actual extraction logic
        List<String> droneTypes = new ArrayList<>();
        Matcher matcher = DRONE_TYPE_PATTERN.matcher(dsl);
        while (matcher.find()) {
            droneTypes.add(matcher.group(1));
        }
        return droneTypes;
    }
}
