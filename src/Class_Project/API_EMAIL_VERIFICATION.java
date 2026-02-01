package Class_Project;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import oop_project.Forgot_Email_Verification;

public class API_EMAIL_VERIFICATION {
    
    Forgot_Email_Verification fev = new Forgot_Email_Verification();
    String email;
    
    public API_EMAIL_VERIFICATION(String e){
        this.email = e;
    }
    
    public void Display_Email(){
        String toMail = email;
       // String toMail="kazhas88412@gmail.com";
        String fromMail="oopprojectapi@gmail.com";
        String fromMailPassword="gvak znxq dfat tyud";
        String subjectMail="Code for password reset";

        String messageMail="Your verification code for password reset\nCode: "+fev.code;
        System.out.println("Code: "+fev.code);
        Properties properties=new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");

        Session session=Session.getDefaultInstance(properties,new javax.mail.Authenticator(){
            protected PasswordAuthentication getPasswordAuthentication(){
                return new PasswordAuthentication(fromMail,fromMailPassword);
            }
        });
        try{
            MimeMessage message=new MimeMessage(session);
            message.setFrom(new InternetAddress(fromMail));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(toMail));
            message.setSubject(subjectMail);
            message.setText(messageMail);
            Transport.send(message);
        }
        catch(Exception e){
            System.out.println(""+e.getMessage());
        }        
    }
}
