package shodrone.base.showproposal.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import eapli.framework.general.domain.model.Designation;
import shodrone.base.dronemodel.domain.DroneModel;
import shodrone.base.dronemodel.domain.DroneModelName;
import shodrone.base.dronemodel.domain.DroneWindBehaviour;
import shodrone.base.dronemodel.domain.Quantity;
import shodrone.base.programminglanguage.domain.LanguageVersion;
import shodrone.base.programminglanguage.domain.ProgrammingLanguage;
import shodrone.base.utils.FQClassName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Domain tests for DroneMapping value object.
 * Tests all business rules and behaviors of the DroneMapping class.
 */
@DisplayName("DroneMapping Domain Tests")
public class DroneMappingTest {

    private DroneMapping droneMapping;
    private DroneModel droneModel;
    private final String validDroneType = "LEADER";
    private final int validQuantity = 5;

    @BeforeEach
    void setUp() {
        // Create a test drone model
        DroneModelName modelName = new DroneModelName("Test Drone Model");
        DroneWindBehaviour windBehaviour = new DroneWindBehaviour(0.5, 0.5, 0.5, true);
        List<DroneWindBehaviour> windBehaviours = List.of(windBehaviour);
        Designation languageName = Designation.valueOf("Python");
        LanguageVersion languageVersion = new LanguageVersion(3);
        FQClassName fqClassName = FQClassName.valueOf("shodrone.base.programminglanguage.domain.PythonLanguage");
        ProgrammingLanguage language = new ProgrammingLanguage(languageName, languageVersion, fqClassName);
        Quantity quantity = new Quantity(10);
        droneModel = new DroneModel(modelName, windBehaviours, language, quantity, 1);

        // Create drone mapping
        droneMapping = new DroneMapping(validDroneType, validQuantity, droneModel);
    }

    @Test
    @DisplayName("Should create DroneMapping with valid parameters")
    void shouldCreateDroneMappingWithValidParameters() {
        // Given & When
        DroneMapping mapping = new DroneMapping(validDroneType, validQuantity, droneModel);

        // Then
        assertNotNull(mapping);
        assertEquals(validDroneType, mapping.getDroneType());
        assertEquals(validQuantity, mapping.getQuantity());
        assertEquals(droneModel, mapping.getDroneModel());
    }

    @Test
    @DisplayName("Should create DroneMapping with different drone types")
    void shouldCreateDroneMappingWithDifferentDroneTypes() {
        // Given
        String[] droneTypes = {"LEADER", "FOLLOWER", "SUPPORT", "BACKUP", "SCOUT"};

        for (String droneType : droneTypes) {
            // When
            DroneMapping mapping = new DroneMapping(droneType, validQuantity, droneModel);

            // Then
            assertEquals(droneType, mapping.getDroneType());
            assertEquals(validQuantity, mapping.getQuantity());
            assertEquals(droneModel, mapping.getDroneModel());
        }
    }

    @Test
    @DisplayName("Should create DroneMapping with different quantities")
    void shouldCreateDroneMappingWithDifferentQuantities() {
        // Given
        int[] quantities = {1, 5, 10, 50, 100};

        for (int quantity : quantities) {
            // When
            DroneMapping mapping = new DroneMapping(validDroneType, quantity, droneModel);

            // Then
            assertEquals(validDroneType, mapping.getDroneType());
            assertEquals(quantity, mapping.getQuantity());
            assertEquals(droneModel, mapping.getDroneModel());
        }
    }

    @Test
    @DisplayName("Should create DroneMapping with zero quantity")
    void shouldCreateDroneMappingWithZeroQuantity() {
        // Given & When
        DroneMapping mapping = new DroneMapping(validDroneType, 0, droneModel);

        // Then
        assertEquals(validDroneType, mapping.getDroneType());
        assertEquals(0, mapping.getQuantity());
        assertEquals(droneModel, mapping.getDroneModel());
    }

    @Test
    @DisplayName("Should create DroneMapping with negative quantity")
    void shouldCreateDroneMappingWithNegativeQuantity() {
        // Given & When
        DroneMapping mapping = new DroneMapping(validDroneType, -1, droneModel);

        // Then
        assertEquals(validDroneType, mapping.getDroneType());
        assertEquals(-1, mapping.getQuantity());
        assertEquals(droneModel, mapping.getDroneModel());
    }

    @Test
    @DisplayName("Should handle empty drone type")
    void shouldHandleEmptyDroneType() {
        // Given & When
        DroneMapping mapping = new DroneMapping("", validQuantity, droneModel);

        // Then
        assertEquals("", mapping.getDroneType());
        assertEquals(validQuantity, mapping.getQuantity());
        assertEquals(droneModel, mapping.getDroneModel());
    }

    @Test
    @DisplayName("Should handle null drone type")
    void shouldHandleNullDroneType() {
        // Given & When
        DroneMapping mapping = new DroneMapping(null, validQuantity, droneModel);

        // Then
        assertNull(mapping.getDroneType());
        assertEquals(validQuantity, mapping.getQuantity());
        assertEquals(droneModel, mapping.getDroneModel());
    }

    @Test
    @DisplayName("Should handle different drone models")
    void shouldHandleDifferentDroneModels() {
        // Given
        DroneModelName secondModelName = new DroneModelName("Second Drone Model");
        DroneWindBehaviour secondWindBehaviour = new DroneWindBehaviour(0.3, 0.3, 0.3, false);
        List<DroneWindBehaviour> secondWindBehaviours = List.of(secondWindBehaviour);
        Designation languageName = Designation.valueOf("Java");
        LanguageVersion languageVersion = new LanguageVersion(11);
        FQClassName fqClassName = FQClassName.valueOf("shodrone.base.programminglanguage.domain.JavaLanguage");
        ProgrammingLanguage language = new ProgrammingLanguage(languageName, languageVersion, fqClassName);
        Quantity quantity = new Quantity(5);
        DroneModel secondDroneModel = new DroneModel(secondModelName, secondWindBehaviours, language, quantity, 1);

        // When
        DroneMapping mapping = new DroneMapping(validDroneType, validQuantity, secondDroneModel);

        // Then
        assertEquals(validDroneType, mapping.getDroneType());
        assertEquals(validQuantity, mapping.getQuantity());
        assertEquals(secondDroneModel, mapping.getDroneModel());
        assertNotEquals(droneModel, mapping.getDroneModel());
    }

    @Test
    @DisplayName("Should maintain drone model reference integrity")
    void shouldMaintainDroneModelReferenceIntegrity() {
        // Given & When & Then
        assertEquals(droneModel, droneMapping.getDroneModel());
        assertEquals("Test Drone Model", droneMapping.getDroneModel().getDroneModelName().getDroneModelName());
        assertEquals(10, droneMapping.getDroneModel().getAmountInInventory());
    }

    @Test
    @DisplayName("Should handle complex drone type names")
    void shouldHandleComplexDroneTypeNames() {
        // Given
        String[] complexDroneTypes = {
            "LEADER_PRIMARY",
            "FOLLOWER_SECONDARY",
            "SUPPORT_BACKUP_01",
            "SCOUT_ADVANCED_V2",
            "FORMATION_LEADER_ALPHA"
        };

        for (String droneType : complexDroneTypes) {
            // When
            DroneMapping mapping = new DroneMapping(droneType, validQuantity, droneModel);

            // Then
            assertEquals(droneType, mapping.getDroneType());
            assertEquals(validQuantity, mapping.getQuantity());
            assertEquals(droneModel, mapping.getDroneModel());
        }
    }

    @Test
    @DisplayName("Should handle large quantities")
    void shouldHandleLargeQuantities() {
        // Given
        int largeQuantity = 1000000;

        // When
        DroneMapping mapping = new DroneMapping(validDroneType, largeQuantity, droneModel);

        // Then
        assertEquals(validDroneType, mapping.getDroneType());
        assertEquals(largeQuantity, mapping.getQuantity());
        assertEquals(droneModel, mapping.getDroneModel());
    }

    @Test
    @DisplayName("Should maintain consistency across multiple mappings")
    void shouldMaintainConsistencyAcrossMultipleMappings() {
        // Given
        DroneMapping mapping1 = new DroneMapping("LEADER", 1, droneModel);
        DroneMapping mapping2 = new DroneMapping("FOLLOWER", 5, droneModel);
        DroneMapping mapping3 = new DroneMapping("SUPPORT", 3, droneModel);

        // When & Then
        assertEquals("LEADER", mapping1.getDroneType());
        assertEquals(1, mapping1.getQuantity());
        assertEquals(droneModel, mapping1.getDroneModel());

        assertEquals("FOLLOWER", mapping2.getDroneType());
        assertEquals(5, mapping2.getQuantity());
        assertEquals(droneModel, mapping2.getDroneModel());

        assertEquals("SUPPORT", mapping3.getDroneType());
        assertEquals(3, mapping3.getQuantity());
        assertEquals(droneModel, mapping3.getDroneModel());

        // All should reference the same drone model
        assertSame(mapping1.getDroneModel(), mapping2.getDroneModel());
        assertSame(mapping2.getDroneModel(), mapping3.getDroneModel());
    }

    @Test
    @DisplayName("Should handle drone type case sensitivity")
    void shouldHandleDroneTypeCaseSensitivity() {
        // Given
        String[] caseVariations = {"leader", "LEADER", "Leader", "lEaDeR"};

        for (String droneType : caseVariations) {
            // When
            DroneMapping mapping = new DroneMapping(droneType, validQuantity, droneModel);

            // Then
            assertEquals(droneType, mapping.getDroneType());
            assertEquals(validQuantity, mapping.getQuantity());
            assertEquals(droneModel, mapping.getDroneModel());
        }
    }
} 