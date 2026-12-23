import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.*;
import java.util.*;

public class SmtpTest {
    public static void main(String[] args) throws Exception {
        Properties env = new Properties();

        try (BufferedReader reader = new BufferedReader(new FileReader(".env.dev"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#") && line.contains("=")) {
                    int i = line.indexOf('=');
                    String key = line.substring(0, i).trim();
                    String value = line.substring(i + 1).trim();
                    if (value.length() >= 2 &&
                        ((value.startsWith("\"") && value.endsWith("\"")) ||
                         (value.startsWith("'") && value.endsWith("'")))) {
                        value = value.substring(1, value.length() - 1);
                    }
                    env.setProperty(key, value);
                }
            }
        }

        String host = env.getProperty("SMTP_HOST");
        String port = env.getProperty("SMTP_PORT");
        String username = env.getProperty("SMTP_USERNAME");
        String password = env.getProperty("SMTP_PASSWORD");

        Properties mail = new Properties();
        mail.put("mail.smtp.host", host);
        mail.put("mail.smtp.port", port);
        mail.put("mail.smtp.auth", "true");
        mail.put("mail.smtp.starttls.enable", "true");
        mail.put("mail.smtp.starttls.required", "true");
        mail.put("mail.smtp.connectiontimeout", "20000");
        mail.put("mail.smtp.timeout", "20000");
        mail.put("mail.smtp.writetimeout", "20000");

        Session session = Session.getInstance(mail);

        try {
            System.out.println("Connecting and authenticating with Gmail...");
            Transport transport = session.getTransport("smtp");
            transport.connect(host, Integer.parseInt(port), username, password);

            System.out.println("Authentication successful. Sending test email...");

            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(username));
            message.setSubject("Quick Commerce Java SMTP Test");
            message.setText("JavaMail SMTP test successful!");

            transport.sendMessage(message, message.getAllRecipients());
            transport.close();

            System.out.println("SUCCESS: Test email sent. Check Inbox and Spam.");
        } catch (MessagingException e) {
            System.err.println("SMTP TEST FAILED: " + e.getClass().getSimpleName());
            System.err.println("Reason: " + e.getMessage());
        }
    }
}
