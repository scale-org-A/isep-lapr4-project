package shodrone.capp.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for ShowProposalDTO and all its inner DTOs.
 * Tests construction, getters/setters, serialization, and business logic.
 */
@DisplayName("ShowProposalDTO Domain Tests")
public class ShowProposalDTOTest {

    private ShowProposalDTO showProposalDTO;

    @BeforeEach
    void setUp() {
        showProposalDTO = new ShowProposalDTO();
    }

    @Nested
    @DisplayName("ShowProposalDTO Main Class Tests")
    class MainClassTests {

        @Test
        @DisplayName("Should create empty ShowProposalDTO with default constructor")
        void shouldCreateEmptyShowProposalDTO() {
            // Given & When
            ShowProposalDTO dto = new ShowProposalDTO();

            // Then
            assertNotNull(dto);
            assertNull(dto.getId());
            assertNull(dto.getRequestId());
            assertNull(dto.getTemplateId());
            assertNull(dto.getDescription());
            assertNull(dto.getCreationDate());
            assertNull(dto.getStatus());
            assertNull(dto.getCreatorId());
            assertNull(dto.getVideoPath());
            assertNull(dto.getVideoDescription());
            assertNull(dto.getDroneModels());
            assertEquals(0, dto.getTotalDrones());
            assertNull(dto.getFigures());
            assertNull(dto.getInsurance());
            assertNull(dto.getTemplate());
            assertNull(dto.getShowRequest());
        }

        @Test
        @DisplayName("Should set and get basic proposal information")
        void shouldSetAndGetBasicProposalInformation() {
            // Given
            String id = "PROP-001";
            String requestId = "REQ-001";
            String templateId = "TEMP-001";
            String description = "Test show proposal";
            String creationDate = "2024-01-15";
            String status = "DRAFT";
            String creatorId = "USER-001";

            // When
            showProposalDTO.setId(id);
            showProposalDTO.setRequestId(requestId);
            showProposalDTO.setTemplateId(templateId);
            showProposalDTO.setDescription(description);
            showProposalDTO.setCreationDate(creationDate);
            showProposalDTO.setStatus(status);
            showProposalDTO.setCreatorId(creatorId);

            // Then
            assertEquals(id, showProposalDTO.getId());
            assertEquals(requestId, showProposalDTO.getRequestId());
            assertEquals(templateId, showProposalDTO.getTemplateId());
            assertEquals(description, showProposalDTO.getDescription());
            assertEquals(creationDate, showProposalDTO.getCreationDate());
            assertEquals(status, showProposalDTO.getStatus());
            assertEquals(creatorId, showProposalDTO.getCreatorId());
        }

        @Test
        @DisplayName("Should set and get video information")
        void shouldSetAndGetVideoInformation() {
            // Given
            String videoPath = "/videos/show-001.mp4";
            String videoDescription = "Spectacular drone show video";

            // When
            showProposalDTO.setVideoPath(videoPath);
            showProposalDTO.setVideoDescription(videoDescription);

            // Then
            assertEquals(videoPath, showProposalDTO.getVideoPath());
            assertEquals(videoDescription, showProposalDTO.getVideoDescription());
        }

        @Test
        @DisplayName("Should set and get enhanced information for US373")
        void shouldSetAndGetEnhancedInformation() {
            // Given
            List<ShowProposalDTO.DroneModelInfoDTO> droneModels = new ArrayList<>();
            int totalDrones = 50;
            List<ShowProposalDTO.FigureInfoDTO> figures = new ArrayList<>();
            ShowProposalDTO.InsuranceInfoDTO insurance = new ShowProposalDTO.InsuranceInfoDTO();
            ShowProposalDTO.TemplateInfoDTO template = new ShowProposalDTO.TemplateInfoDTO();
            ShowProposalDTO.ShowRequestInfoDTO showRequest = new ShowProposalDTO.ShowRequestInfoDTO();

            // When
            showProposalDTO.setDroneModels(droneModels);
            showProposalDTO.setTotalDrones(totalDrones);
            showProposalDTO.setFigures(figures);
            showProposalDTO.setInsurance(insurance);
            showProposalDTO.setTemplate(template);
            showProposalDTO.setShowRequest(showRequest);

            // Then
            assertEquals(droneModels, showProposalDTO.getDroneModels());
            assertEquals(totalDrones, showProposalDTO.getTotalDrones());
            assertEquals(figures, showProposalDTO.getFigures());
            assertEquals(insurance, showProposalDTO.getInsurance());
            assertEquals(template, showProposalDTO.getTemplate());
            assertEquals(showRequest, showProposalDTO.getShowRequest());
        }

        @Test
        @DisplayName("Should handle null values gracefully")
        void shouldHandleNullValuesGracefully() {
            // Given & When
            showProposalDTO.setId(null);
            showProposalDTO.setRequestId(null);
            showProposalDTO.setVideoPath(null);
            showProposalDTO.setDroneModels(null);
            showProposalDTO.setFigures(null);

            // Then
            assertNull(showProposalDTO.getId());
            assertNull(showProposalDTO.getRequestId());
            assertNull(showProposalDTO.getVideoPath());
            assertNull(showProposalDTO.getDroneModels());
            assertNull(showProposalDTO.getFigures());
        }

        @Test
        @DisplayName("Should be serializable")
        void shouldBeSerializable() throws IOException, ClassNotFoundException {
            // Given
            showProposalDTO.setId("PROP-001");
            showProposalDTO.setDescription("Test proposal");
            showProposalDTO.setTotalDrones(25);

            // When - Serialize
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(showProposalDTO);
            oos.close();

            // When - Deserialize
            ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
            ObjectInputStream ois = new ObjectInputStream(bais);
            ShowProposalDTO deserializedDTO = (ShowProposalDTO) ois.readObject();
            ois.close();

            // Then
            assertEquals(showProposalDTO.getId(), deserializedDTO.getId());
            assertEquals(showProposalDTO.getDescription(), deserializedDTO.getDescription());
            assertEquals(showProposalDTO.getTotalDrones(), deserializedDTO.getTotalDrones());
        }
    }

    @Nested
    @DisplayName("DroneModelInfoDTO Tests")
    class DroneModelInfoDTOTests {

        @Test
        @DisplayName("Should create DroneModelInfoDTO with default constructor")
        void shouldCreateDroneModelInfoDTOWithDefaultConstructor() {
            // Given & When
            ShowProposalDTO.DroneModelInfoDTO dto = new ShowProposalDTO.DroneModelInfoDTO();

            // Then
            assertNotNull(dto);
            assertNull(dto.getId());
            assertNull(dto.getName());
            assertEquals(0, dto.getQuantity());
            assertNull(dto.getSpecifications());
        }

        @Test
        @DisplayName("Should create DroneModelInfoDTO with parameterized constructor")
        void shouldCreateDroneModelInfoDTOWithParameterizedConstructor() {
            // Given
            String id = "DRONE-001";
            String name = "DJI Phantom";
            int quantity = 10;
            String specifications = "4K Camera, GPS";

            // When
            ShowProposalDTO.DroneModelInfoDTO dto = new ShowProposalDTO.DroneModelInfoDTO(id, name, quantity, specifications);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(name, dto.getName());
            assertEquals(quantity, dto.getQuantity());
            assertEquals(specifications, dto.getSpecifications());
        }

        @Test
        @DisplayName("Should set and get all properties")
        void shouldSetAndGetAllProperties() {
            // Given
            ShowProposalDTO.DroneModelInfoDTO dto = new ShowProposalDTO.DroneModelInfoDTO();
            String id = "DRONE-002";
            String name = "DJI Mavic";
            int quantity = 15;
            String specifications = "Foldable, Long Range";

            // When
            dto.setId(id);
            dto.setName(name);
            dto.setQuantity(quantity);
            dto.setSpecifications(specifications);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(name, dto.getName());
            assertEquals(quantity, dto.getQuantity());
            assertEquals(specifications, dto.getSpecifications());
        }

        @Test
        @DisplayName("Should handle zero and negative quantities")
        void shouldHandleZeroAndNegativeQuantities() {
            // Given
            ShowProposalDTO.DroneModelInfoDTO dto = new ShowProposalDTO.DroneModelInfoDTO();

            // When & Then - Zero quantity
            dto.setQuantity(0);
            assertEquals(0, dto.getQuantity());

            // When & Then - Negative quantity
            dto.setQuantity(-5);
            assertEquals(-5, dto.getQuantity());
        }

        @Test
        @DisplayName("Should be serializable")
        void shouldBeSerializable() throws IOException, ClassNotFoundException {
            // Given
            ShowProposalDTO.DroneModelInfoDTO dto = new ShowProposalDTO.DroneModelInfoDTO("DRONE-001", "Test Drone", 5, "Test specs");

            // When - Serialize
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(dto);
            oos.close();

            // When - Deserialize
            ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
            ObjectInputStream ois = new ObjectInputStream(bais);
            ShowProposalDTO.DroneModelInfoDTO deserializedDTO = (ShowProposalDTO.DroneModelInfoDTO) ois.readObject();
            ois.close();

            // Then
            assertEquals(dto.getId(), deserializedDTO.getId());
            assertEquals(dto.getName(), deserializedDTO.getName());
            assertEquals(dto.getQuantity(), deserializedDTO.getQuantity());
            assertEquals(dto.getSpecifications(), deserializedDTO.getSpecifications());
        }
    }

    @Nested
    @DisplayName("FigureInfoDTO Tests")
    class FigureInfoDTOTests {

        @Test
        @DisplayName("Should create FigureInfoDTO with default constructor")
        void shouldCreateFigureInfoDTOWithDefaultConstructor() {
            // Given & When
            ShowProposalDTO.FigureInfoDTO dto = new ShowProposalDTO.FigureInfoDTO();

            // Then
            assertNotNull(dto);
            assertNull(dto.getId());
            assertNull(dto.getCode());
            assertNull(dto.getName());
            assertNull(dto.getDescription());
            assertEquals(0, dto.getDuration());
            assertEquals(0, dto.getPosition());
        }

        @Test
        @DisplayName("Should create FigureInfoDTO with parameterized constructor")
        void shouldCreateFigureInfoDTOWithParameterizedConstructor() {
            // Given
            String id = "FIG-001";
            String code = "SPIRAL";
            String name = "Spiral Formation";
            String description = "Drones form a spiral pattern";
            int duration = 30;
            int position = 1;

            // When
            ShowProposalDTO.FigureInfoDTO dto = new ShowProposalDTO.FigureInfoDTO(id, code, name, description, duration, position);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(code, dto.getCode());
            assertEquals(name, dto.getName());
            assertEquals(description, dto.getDescription());
            assertEquals(duration, dto.getDuration());
            assertEquals(position, dto.getPosition());
        }

        @Test
        @DisplayName("Should set and get all properties")
        void shouldSetAndGetAllProperties() {
            // Given
            ShowProposalDTO.FigureInfoDTO dto = new ShowProposalDTO.FigureInfoDTO();
            String id = "FIG-002";
            String code = "HEART";
            String name = "Heart Formation";
            String description = "Romantic heart shape";
            int duration = 45;
            int position = 2;

            // When
            dto.setId(id);
            dto.setCode(code);
            dto.setName(name);
            dto.setDescription(description);
            dto.setDuration(duration);
            dto.setPosition(position);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(code, dto.getCode());
            assertEquals(name, dto.getName());
            assertEquals(description, dto.getDescription());
            assertEquals(duration, dto.getDuration());
            assertEquals(position, dto.getPosition());
        }

        @Test
        @DisplayName("Should handle zero and negative durations and positions")
        void shouldHandleZeroAndNegativeDurationsAndPositions() {
            // Given
            ShowProposalDTO.FigureInfoDTO dto = new ShowProposalDTO.FigureInfoDTO();

            // When & Then - Zero values
            dto.setDuration(0);
            dto.setPosition(0);
            assertEquals(0, dto.getDuration());
            assertEquals(0, dto.getPosition());

            // When & Then - Negative values
            dto.setDuration(-10);
            dto.setPosition(-1);
            assertEquals(-10, dto.getDuration());
            assertEquals(-1, dto.getPosition());
        }
    }

    @Nested
    @DisplayName("InsuranceInfoDTO Tests")
    class InsuranceInfoDTOTests {

        @Test
        @DisplayName("Should create InsuranceInfoDTO with default constructor")
        void shouldCreateInsuranceInfoDTOWithDefaultConstructor() {
            // Given & When
            ShowProposalDTO.InsuranceInfoDTO dto = new ShowProposalDTO.InsuranceInfoDTO();

            // Then
            assertNotNull(dto);
            assertEquals(0.0, dto.getAmount());
            assertNull(dto.getCurrency());
        }

        @Test
        @DisplayName("Should create InsuranceInfoDTO with parameterized constructor")
        void shouldCreateInsuranceInfoDTOWithParameterizedConstructor() {
            // Given
            double amount = 10000.50;
            String currency = "EUR";

            // When
            ShowProposalDTO.InsuranceInfoDTO dto = new ShowProposalDTO.InsuranceInfoDTO(amount, currency);

            // Then
            assertEquals(amount, dto.getAmount());
            assertEquals(currency, dto.getCurrency());
        }

        @Test
        @DisplayName("Should set and get all properties")
        void shouldSetAndGetAllProperties() {
            // Given
            ShowProposalDTO.InsuranceInfoDTO dto = new ShowProposalDTO.InsuranceInfoDTO();
            double amount = 25000.75;
            String currency = "USD";

            // When
            dto.setAmount(amount);
            dto.setCurrency(currency);

            // Then
            assertEquals(amount, dto.getAmount());
            assertEquals(currency, dto.getCurrency());
        }

        @Test
        @DisplayName("Should handle zero and negative amounts")
        void shouldHandleZeroAndNegativeAmounts() {
            // Given
            ShowProposalDTO.InsuranceInfoDTO dto = new ShowProposalDTO.InsuranceInfoDTO();

            // When & Then - Zero amount
            dto.setAmount(0.0);
            assertEquals(0.0, dto.getAmount());

            // When & Then - Negative amount
            dto.setAmount(-1000.0);
            assertEquals(-1000.0, dto.getAmount());
        }

        @Test
        @DisplayName("Should handle different currency formats")
        void shouldHandleDifferentCurrencyFormats() {
            // Given
            ShowProposalDTO.InsuranceInfoDTO dto = new ShowProposalDTO.InsuranceInfoDTO();

            // When & Then - Standard currency codes
            dto.setCurrency("EUR");
            assertEquals("EUR", dto.getCurrency());

            dto.setCurrency("USD");
            assertEquals("USD", dto.getCurrency());

            dto.setCurrency("GBP");
            assertEquals("GBP", dto.getCurrency());

            // When & Then - Empty and null
            dto.setCurrency("");
            assertEquals("", dto.getCurrency());

            dto.setCurrency(null);
            assertNull(dto.getCurrency());
        }
    }

    @Nested
    @DisplayName("TemplateInfoDTO Tests")
    class TemplateInfoDTOTests {

        @Test
        @DisplayName("Should create TemplateInfoDTO with default constructor")
        void shouldCreateTemplateInfoDTOWithDefaultConstructor() {
            // Given & When
            ShowProposalDTO.TemplateInfoDTO dto = new ShowProposalDTO.TemplateInfoDTO();

            // Then
            assertNotNull(dto);
            assertNull(dto.getId());
            assertNull(dto.getName());
            assertNull(dto.getContent());
        }

        @Test
        @DisplayName("Should create TemplateInfoDTO with parameterized constructor")
        void shouldCreateTemplateInfoDTOWithParameterizedConstructor() {
            // Given
            String id = "TEMP-001";
            String name = "Wedding Template";
            String content = "Romantic drone show template";

            // When
            ShowProposalDTO.TemplateInfoDTO dto = new ShowProposalDTO.TemplateInfoDTO(id, name, content);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(name, dto.getName());
            assertEquals(content, dto.getContent());
        }

        @Test
        @DisplayName("Should set and get all properties")
        void shouldSetAndGetAllProperties() {
            // Given
            ShowProposalDTO.TemplateInfoDTO dto = new ShowProposalDTO.TemplateInfoDTO();
            String id = "TEMP-002";
            String name = "Corporate Template";
            String content = "Professional drone show template";

            // When
            dto.setId(id);
            dto.setName(name);
            dto.setContent(content);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(name, dto.getName());
            assertEquals(content, dto.getContent());
        }

        @Test
        @DisplayName("Should handle empty and null values")
        void shouldHandleEmptyAndNullValues() {
            // Given
            ShowProposalDTO.TemplateInfoDTO dto = new ShowProposalDTO.TemplateInfoDTO();

            // When & Then - Empty strings
            dto.setId("");
            dto.setName("");
            dto.setContent("");
            assertEquals("", dto.getId());
            assertEquals("", dto.getName());
            assertEquals("", dto.getContent());

            // When & Then - Null values
            dto.setId(null);
            dto.setName(null);
            dto.setContent(null);
            assertNull(dto.getId());
            assertNull(dto.getName());
            assertNull(dto.getContent());
        }
    }

    @Nested
    @DisplayName("ShowRequestInfoDTO Tests")
    class ShowRequestInfoDTOTests {

        @Test
        @DisplayName("Should create ShowRequestInfoDTO with default constructor")
        void shouldCreateShowRequestInfoDTOWithDefaultConstructor() {
            // Given & When
            ShowProposalDTO.ShowRequestInfoDTO dto = new ShowProposalDTO.ShowRequestInfoDTO();

            // Then
            assertNotNull(dto);
            assertNull(dto.getId());
            assertNull(dto.getShowDate());
            assertNull(dto.getLocation());
            assertNull(dto.getDuration());
            assertNull(dto.getCustomerName());
        }

        @Test
        @DisplayName("Should create ShowRequestInfoDTO with parameterized constructor")
        void shouldCreateShowRequestInfoDTOWithParameterizedConstructor() {
            // Given
            String id = "REQ-001";
            String showDate = "2024-06-15";
            String location = "Central Park, NYC";
            String duration = "2 hours";
            String customerName = "John Doe";

            // When
            ShowProposalDTO.ShowRequestInfoDTO dto = new ShowProposalDTO.ShowRequestInfoDTO(id, showDate, location, duration, customerName);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(showDate, dto.getShowDate());
            assertEquals(location, dto.getLocation());
            assertEquals(duration, dto.getDuration());
            assertEquals(customerName, dto.getCustomerName());
        }

        @Test
        @DisplayName("Should set and get all properties")
        void shouldSetAndGetAllProperties() {
            // Given
            ShowProposalDTO.ShowRequestInfoDTO dto = new ShowProposalDTO.ShowRequestInfoDTO();
            String id = "REQ-002";
            String showDate = "2024-07-20";
            String location = "Times Square, NYC";
            String duration = "3 hours";
            String customerName = "Jane Smith";

            // When
            dto.setId(id);
            dto.setShowDate(showDate);
            dto.setLocation(location);
            dto.setDuration(duration);
            dto.setCustomerName(customerName);

            // Then
            assertEquals(id, dto.getId());
            assertEquals(showDate, dto.getShowDate());
            assertEquals(location, dto.getLocation());
            assertEquals(duration, dto.getDuration());
            assertEquals(customerName, dto.getCustomerName());
        }

        @Test
        @DisplayName("Should handle various date formats")
        void shouldHandleVariousDateFormats() {
            // Given
            ShowProposalDTO.ShowRequestInfoDTO dto = new ShowProposalDTO.ShowRequestInfoDTO();

            // When & Then - Different date formats
            dto.setShowDate("2024-12-25");
            assertEquals("2024-12-25", dto.getShowDate());

            dto.setShowDate("25/12/2024");
            assertEquals("25/12/2024", dto.getShowDate());

            dto.setShowDate("December 25, 2024");
            assertEquals("December 25, 2024", dto.getShowDate());
        }

        @Test
        @DisplayName("Should handle various duration formats")
        void shouldHandleVariousDurationFormats() {
            // Given
            ShowProposalDTO.ShowRequestInfoDTO dto = new ShowProposalDTO.ShowRequestInfoDTO();

            // When & Then - Different duration formats
            dto.setDuration("2 hours");
            assertEquals("2 hours", dto.getDuration());

            dto.setDuration("120 minutes");
            assertEquals("120 minutes", dto.getDuration());

            dto.setDuration("2h 30m");
            assertEquals("2h 30m", dto.getDuration());
        }
    }

    @Nested
    @DisplayName("Complex Integration Tests")
    class ComplexIntegrationTests {

        @Test
        @DisplayName("Should create complete ShowProposalDTO with all nested DTOs")
        void shouldCreateCompleteShowProposalDTOWithAllNestedDTOs() {
            // Given
            ShowProposalDTO dto = new ShowProposalDTO();
            
            // Basic information
            dto.setId("PROP-001");
            dto.setRequestId("REQ-001");
            dto.setDescription("Complete test proposal");
            dto.setStatus("DRAFT");
            dto.setTotalDrones(100);

            // Drone models
            List<ShowProposalDTO.DroneModelInfoDTO> droneModels = Arrays.asList(
                new ShowProposalDTO.DroneModelInfoDTO("DRONE-001", "DJI Phantom", 50, "4K Camera"),
                new ShowProposalDTO.DroneModelInfoDTO("DRONE-002", "DJI Mavic", 50, "Compact Design")
            );
            dto.setDroneModels(droneModels);

            // Figures
            List<ShowProposalDTO.FigureInfoDTO> figures = Arrays.asList(
                new ShowProposalDTO.FigureInfoDTO("FIG-001", "SPIRAL", "Spiral Formation", "Beautiful spiral", 30, 1),
                new ShowProposalDTO.FigureInfoDTO("FIG-002", "HEART", "Heart Formation", "Romantic heart", 45, 2)
            );
            dto.setFigures(figures);

            // Insurance
            ShowProposalDTO.InsuranceInfoDTO insurance = new ShowProposalDTO.InsuranceInfoDTO(15000.0, "EUR");
            dto.setInsurance(insurance);

            // Template
            ShowProposalDTO.TemplateInfoDTO template = new ShowProposalDTO.TemplateInfoDTO("TEMP-001", "Wedding Template", "Romantic template");
            dto.setTemplate(template);

            // Show request
            ShowProposalDTO.ShowRequestInfoDTO showRequest = new ShowProposalDTO.ShowRequestInfoDTO("REQ-001", "2024-06-15", "Central Park", "2 hours", "John Doe");
            dto.setShowRequest(showRequest);

            // When & Then
            assertNotNull(dto);
            assertEquals("PROP-001", dto.getId());
            assertEquals(100, dto.getTotalDrones());
            assertEquals(2, dto.getDroneModels().size());
            assertEquals(2, dto.getFigures().size());
            assertEquals(15000.0, dto.getInsurance().getAmount());
            assertEquals("Wedding Template", dto.getTemplate().getName());
            assertEquals("John Doe", dto.getShowRequest().getCustomerName());
        }

        @Test
        @DisplayName("Should handle empty collections gracefully")
        void shouldHandleEmptyCollectionsGracefully() {
            // Given
            ShowProposalDTO dto = new ShowProposalDTO();
            List<ShowProposalDTO.DroneModelInfoDTO> emptyDroneModels = new ArrayList<>();
            List<ShowProposalDTO.FigureInfoDTO> emptyFigures = new ArrayList<>();

            // When
            dto.setDroneModels(emptyDroneModels);
            dto.setFigures(emptyFigures);

            // Then
            assertNotNull(dto.getDroneModels());
            assertNotNull(dto.getFigures());
            assertTrue(dto.getDroneModels().isEmpty());
            assertTrue(dto.getFigures().isEmpty());
        }

        @Test
        @DisplayName("Should serialize and deserialize complete DTO")
        void shouldSerializeAndDeserializeCompleteDTO() throws IOException, ClassNotFoundException {
            // Given
            ShowProposalDTO dto = new ShowProposalDTO();
            dto.setId("PROP-001");
            dto.setTotalDrones(25);
            
            List<ShowProposalDTO.DroneModelInfoDTO> droneModels = Arrays.asList(
                new ShowProposalDTO.DroneModelInfoDTO("DRONE-001", "Test Drone", 25, "Test specs")
            );
            dto.setDroneModels(droneModels);
            
            ShowProposalDTO.InsuranceInfoDTO insurance = new ShowProposalDTO.InsuranceInfoDTO(10000.0, "EUR");
            dto.setInsurance(insurance);

            // When - Serialize
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(dto);
            oos.close();

            // When - Deserialize
            ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
            ObjectInputStream ois = new ObjectInputStream(bais);
            ShowProposalDTO deserializedDTO = (ShowProposalDTO) ois.readObject();
            ois.close();

            // Then
            assertEquals(dto.getId(), deserializedDTO.getId());
            assertEquals(dto.getTotalDrones(), deserializedDTO.getTotalDrones());
            assertEquals(dto.getDroneModels().size(), deserializedDTO.getDroneModels().size());
            assertEquals(dto.getInsurance().getAmount(), deserializedDTO.getInsurance().getAmount());
        }
    }
} 