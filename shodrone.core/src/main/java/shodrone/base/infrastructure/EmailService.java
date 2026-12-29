package shodrone.base.infrastructure;

import com.mailjet.client.ClientOptions;
import com.mailjet.client.MailjetClient;
import com.mailjet.client.MailjetRequest;
import com.mailjet.client.MailjetResponse;
import com.mailjet.client.errors.MailjetException;
import com.mailjet.client.resource.Emailv31;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * EmailService provides email sending functionality using the Mailjet API.
 * This service handles email delivery for the Shodrone application.
 */
public class EmailService {
    
    // Mailjet API credentials
    private static final String API_KEY = "d0812740c179bc8d356f212481453e9c";
    private static final String API_SECRET = "6aa67f347e20abab1f9cc25683aecabc";
    private static final String FROM_EMAIL = "shodrone4@gmail.com"; // Default sender email
    private static final String FROM_NAME = "Shodrone System"; // Default sender name
    
    private final MailjetClient mailjetClient;
    
    /**
     * Constructor initializes the Mailjet client with API credentials
     */
    public EmailService() {
        ClientOptions options = ClientOptions.builder()
                .apiKey(API_KEY)
                .apiSecretKey(API_SECRET)
                .build();
        this.mailjetClient = new MailjetClient(options);
    }
    
    /**
     * Sends an email using the Mailjet API
     * 
     * @param emailToSend The recipient email address
     * @param emailContent The content/body of the email
     * @return true if email was sent successfully, false otherwise
     */
    public boolean sendEmail(String emailToSend, String emailContent) {
        return sendEmail(emailToSend, "Shodrone Show Proposal", emailContent);
    }
    
    /**
     * Sends an email with a custom subject using the Mailjet API
     * 
     * @param emailToSend The recipient email address
     * @param subject The email subject
     * @param emailContent The content/body of the email
     * @return true if email was sent successfully, false otherwise
     */
    public boolean sendEmail(String emailToSend, String subject, String emailContent) {
        if (emailToSend == null || emailToSend.trim().isEmpty()) {
            System.err.println("Email address cannot be null or empty");
            return false;
        }
        
        if (emailContent == null || emailContent.trim().isEmpty()) {
            System.err.println("Email content cannot be null or empty");
            return false;
        }
        
        try {
            // Create the email request using Mailjet's JSON structure
            MailjetRequest request = new MailjetRequest(Emailv31.resource)
                    .property(Emailv31.MESSAGES, new JSONArray()
                            .put(new JSONObject()
                                    .put(Emailv31.Message.FROM, new JSONObject()
                                            .put("Email", FROM_EMAIL)
                                            .put("Name", FROM_NAME))
                                    .put(Emailv31.Message.TO, new JSONArray()
                                            .put(new JSONObject()
                                                    .put("Email", emailToSend)))
                                    .put(Emailv31.Message.SUBJECT, subject != null ? subject : "Shodrone Notification")
                                    .put(Emailv31.Message.TEXTPART, emailContent)
                                    .put(Emailv31.Message.HTMLPART, formatEmailContent(emailContent))));
            
            // Send the email
            MailjetResponse response = mailjetClient.post(request);
            
            if (response.getStatus() >= 200 && response.getStatus() < 300) {
                System.out.println("Email sent successfully to: " + emailToSend + 
                                  " with status code: " + response.getStatus());
                return true;
            } else {
                System.err.println("Failed to send email to: " + emailToSend + 
                                 ". Status code: " + response.getStatus() + 
                                 ", Response: " + response.getData());
                return false;
            }
            
        } catch (MailjetException e) {
            System.err.println("Mailjet exception occurred while sending email to: " + emailToSend);
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            System.err.println("Unexpected error occurred while sending email to: " + emailToSend);
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Formats the email content as HTML for better presentation
     * 
     * @param content The plain text content
     * @return HTML formatted content
     */
    private String formatEmailContent(String content) {
        if (content == null) {
            return "";
        }
        
        // Basic HTML formatting - convert line breaks to <br> tags
        String htmlContent = content.replace("\n", "<br>");
        
        return String.format(
            "<html>" +
            "<head>" +
                "<style>" +
                    "body { font-family: Arial, sans-serif; margin: 20px; }" +
                    ".header { color: #2c3e50; border-bottom: 2px solid #3498db; padding-bottom: 10px; }" +
                    ".content { margin-top: 20px; line-height: 1.6; }" +
                    ".footer { margin-top: 30px; font-size: 12px; color: #7f8c8d; }" +
                "</style>" +
            "</head>" +
            "<body>" +
                "<div class=\"header\">" +
                    "<h2>Shodrone System</h2>" +
                "</div>" +
                "<div class=\"content\">" +
                    "%s" +
                "</div>" +
                "<div class=\"footer\">" +
                    "<p>This email was sent automatically by the Shodrone system.</p>" +
                "</div>" +
            "</body>" +
            "</html>", htmlContent);
    }
    
    /**
     * Validates if an email address has a basic valid format
     * 
     * @param email The email address to validate
     * @return true if email format appears valid, false otherwise
     */
    public boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        // Basic email validation regex
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return email.matches(emailRegex);
    }
    
    /**
     * Sends an email with validation
     * 
     * @param emailToSend The recipient email address
     * @param emailContent The content/body of the email
     * @return true if email was sent successfully, false otherwise
     */
    public boolean sendEmailWithValidation(String emailToSend, String emailContent) {
        if (!isValidEmail(emailToSend)) {
            System.err.println("Invalid email address format: " + emailToSend);
            return false;
        }
        
        return sendEmail(emailToSend, emailContent);
    }
} 