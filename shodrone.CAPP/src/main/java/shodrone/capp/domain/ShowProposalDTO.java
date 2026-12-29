package shodrone.capp.domain;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * Enhanced Data Transfer Object for show proposals in the ShoDrone Customer Application.
 * Implements US373 - Get Show Info functionality with comprehensive show details.
 * <p>
 * This class serves as a complete data transfer object for show proposals, including
 * all relevant information that customers need to view about their shows: basic details,
 * technical specifications (drone models, figures), content details, and media information.
 * </p>
 */
public class ShowProposalDTO implements Serializable {
    
    // Basic proposal information
    private String id;
    private String requestId;
    private String templateId;
    private String description;
    private String creationDate;
    private String status;
    private String creatorId;
    
    // Video information
    private String videoPath;
    private String videoDescription;

    // Enhanced information for US373
    private List<DroneModelInfoDTO> droneModels;
    private int totalDrones;
    private List<FigureInfoDTO> figures;
    private InsuranceInfoDTO insurance;
    private TemplateInfoDTO template;
    private ShowRequestInfoDTO showRequest;
    
    /**
     * Inner DTO for drone model information
     */
    public static class DroneModelInfoDTO implements Serializable {
        private String id;
        private String name;
        private int quantity;
        private String specifications;
        
        public DroneModelInfoDTO() {}
        
        public DroneModelInfoDTO(String id, String name, int quantity, String specifications) {
        this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.specifications = specifications;
        }
        
        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        public String getSpecifications() { return specifications; }
        public void setSpecifications(String specifications) { this.specifications = specifications; }
    }
    
    /**
     * Inner DTO for figure information
     */
    public static class FigureInfoDTO implements Serializable {
        private String id;
        private String code;
        private String name;
        private String description;
        private int duration;
        private int position;
        
        public FigureInfoDTO() {}
        
        public FigureInfoDTO(String id, String code, String name, String description, int duration, int position) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.description = description;
            this.duration = duration;
            this.position = position;
        }
        
        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public int getDuration() { return duration; }
        public void setDuration(int duration) { this.duration = duration; }
        public int getPosition() { return position; }
        public void setPosition(int position) { this.position = position; }
    }
    
    /**
     * Inner DTO for insurance information
     */
    public static class InsuranceInfoDTO implements Serializable {
        private double amount;
        private String currency;
        
        public InsuranceInfoDTO() {}
        
        public InsuranceInfoDTO(double amount, String currency) {
            this.amount = amount;
            this.currency = currency;
        }
        
        // Getters and setters
        public double getAmount() { return amount; }
        public void setAmount(double amount) { this.amount = amount; }
        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }
    }
    
    /**
     * Inner DTO for template information
     */
    public static class TemplateInfoDTO implements Serializable {
        private String id;
        private String name;
        private String content;
        
        public TemplateInfoDTO() {}
        
        public TemplateInfoDTO(String id, String name, String content) {
            this.id = id;
            this.name = name;
            this.content = content;
        }
        
        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }
    
    /**
     * Inner DTO for show request information
     */
    public static class ShowRequestInfoDTO implements Serializable {
        private String id;
        private String showDate;
        private String location;
        private String duration;
        private String customerName;
        
        public ShowRequestInfoDTO() {}
        
        public ShowRequestInfoDTO(String id, String showDate, String location, String duration, String customerName) {
            this.id = id;
            this.showDate = showDate;
            this.location = location;
            this.duration = duration;
            this.customerName = customerName;
        }
        
        // Getters and setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getShowDate() { return showDate; }
        public void setShowDate(String showDate) { this.showDate = showDate; }
        public String getLocation() { return location; }
        public void setLocation(String location) { this.location = location; }
        public String getDuration() { return duration; }
        public void setDuration(String duration) { this.duration = duration; }
        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
    }

    /**
     * Default constructor.
     */
    public ShowProposalDTO() {
        // Empty constructor required for Jackson
    }

    // Basic getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }
    
    public String getTemplateId() { return templateId; }
    public void setTemplateId(String templateId) { this.templateId = templateId; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getCreationDate() { return creationDate; }
    public void setCreationDate(String creationDate) { this.creationDate = creationDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public String getCreatorId() { return creatorId; }
    public void setCreatorId(String creatorId) { this.creatorId = creatorId; }
    
    public String getVideoPath() { return videoPath; }
    public void setVideoPath(String videoPath) { this.videoPath = videoPath; }
    
    public String getVideoDescription() { return videoDescription; }
    public void setVideoDescription(String videoDescription) { this.videoDescription = videoDescription; }
    
    // Enhanced getters and setters for US373
    public List<DroneModelInfoDTO> getDroneModels() { return droneModels; }
    public void setDroneModels(List<DroneModelInfoDTO> droneModels) { this.droneModels = droneModels; }
    
    public int getTotalDrones() { return totalDrones; }
    public void setTotalDrones(int totalDrones) { this.totalDrones = totalDrones; }
    
    public List<FigureInfoDTO> getFigures() { return figures; }
    public void setFigures(List<FigureInfoDTO> figures) { this.figures = figures; }
    
    public InsuranceInfoDTO getInsurance() { return insurance; }
    public void setInsurance(InsuranceInfoDTO insurance) { this.insurance = insurance; }
    
    public TemplateInfoDTO getTemplate() { return template; }
    public void setTemplate(TemplateInfoDTO template) { this.template = template; }
    
    public ShowRequestInfoDTO getShowRequest() { return showRequest; }
    public void setShowRequest(ShowRequestInfoDTO showRequest) { this.showRequest = showRequest; }
}
