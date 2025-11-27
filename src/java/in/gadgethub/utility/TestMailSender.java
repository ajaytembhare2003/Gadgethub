/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package in.gadgethub.utility;

import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 *
 * @author HMB-8
 */
class MyAuthenticator1 extends Authenticator {

    private String username, password;

    public MyAuthenticator1(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    protected PasswordAuthentication getPasswordAuthentication() {
        PasswordAuthentication pwdAuthentication = new PasswordAuthentication(this.username, this.password);
        return pwdAuthentication;
    }
}

public class TestMailSender {

    public static void main(String[] args) {
        final String username = AppInfo.appName;
        final String password = AppInfo.appPassword;
        Properties prop= new Properties();
        prop.put("mail.stmp.host", "stmp.gmail.com");
        prop.put("mail.stmp.port", "465");
        prop.put("mail.stmp.auth", "true");
        prop.put("mail.stmp.socketFactory.port", "465");
        prop.put("mail.stmp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        
        MyAuthenticator myAuthenticator = new MyAuthenticator(username, password);
        Session session=Session.getInstance(prop,myAuthenticator);
        try {
            Message message=new MimeMessage(session);
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse("ajaytembhare2003@gmail.com")
            );
            message.setSubject("Email testing");
            message.setText("Good Morning");
            Transport.send(message);
            System.out.println("Mail sent successfully ! ");
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
