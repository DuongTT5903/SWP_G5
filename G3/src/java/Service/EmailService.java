package Service;

import model.User;
import model.Class;
import model.Team;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class EmailService {
    private static final Logger LOGGER = Logger.getLogger(EmailService.class.getName());
    
    // Email configuration - thay đổi theo cấu hình email server của bạn
    private static final String SMTP_HOST = "smtp.gmail.com"; // Thay bằng SMTP server của bạn
    private static final String SMTP_PORT = "587";
    private static final String EMAIL_USERNAME = "nhangjadj9999@gmail.com"; // Thay bằng email của bạn
    private static final String EMAIL_PASSWORD = "ivpv nhzx gmyq kccy"; // Thay bằng app password
    
    /**
     * Send welcome email to new user
     */
    public boolean sendWelcomeEmail(User newUser, String password, Class classObj, String teamName) {
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", SMTP_HOST);
            props.put("mail.smtp.port", SMTP_PORT);
            
            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(EMAIL_USERNAME, EMAIL_PASSWORD);
                }
            });
            
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(EMAIL_USERNAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(newUser.getEmail()));
            
            String subject = "Welcome to " + classObj.getClassname() + " - Your Account Information";
            message.setSubject(subject);
            
            String emailBody = createWelcomeEmailBody(newUser, password, classObj, teamName);
            message.setText(emailBody);
            
            Transport.send(message);
            
            LOGGER.log(Level.INFO, "Welcome email sent successfully to: " + newUser.getEmail());
            return true;
            
        } catch (MessagingException e) {
            LOGGER.log(Level.SEVERE, "Error sending welcome email to: " + newUser.getEmail(), e);
            return false;
        }
    }
    
    /**
     * Create email body content
     */
    private String createWelcomeEmailBody(User newUser, String password, Class classObj, String teamName) {
        StringBuilder body = new StringBuilder();
        
        body.append("Dear ").append(newUser.getFullName()).append(",\n\n");
        body.append("Welcome to the learning management system!\n\n");
        body.append("You have been added to the following class:\n");
        body.append("Class: ").append(classObj.getClassname()).append("\n");
        body.append("Team: ").append(teamName).append("\n\n");
        
        body.append("Your login credentials:\n");
        body.append("Email: ").append(newUser.getEmail()).append("\n");
        body.append("Password: ").append(password).append("\n\n");
        
        body.append("Please log in to the system and change your password as soon as possible.\n\n");
        body.append("If you have any questions, please contact your teacher.\n\n");
        body.append("Best regards,\n");
        body.append("Learning Management System");
        
        return body.toString();
    }
    
    /**
     * Send multiple welcome emails
     */
    public void sendWelcomeEmails(java.util.List<WelcomeEmailData> emailDataList) {
        for (WelcomeEmailData data : emailDataList) {
            try {
                sendWelcomeEmail(data.getUser(), data.getPassword(), data.getClassObj(), data.getTeamName());
                // Add small delay to avoid overwhelming email server
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                LOGGER.log(Level.WARNING, "Email sending interrupted", e);
                break;
            }
        }
    }
    
    /**
     * Data class to hold email information
     */
    public static class WelcomeEmailData {
        private User user;
        private String password;
        private Class classObj;
        private String teamName;
        
        public WelcomeEmailData(User user, String password, Class classObj, String teamName) {
            this.user = user;
            this.password = password;
            this.classObj = classObj;
            this.teamName = teamName;
        }
        
        // Getters
        public User getUser() { return user; }
        public String getPassword() { return password; }
        public Class getClassObj() { return classObj; }
        public String getTeamName() { return teamName; }
    }
}