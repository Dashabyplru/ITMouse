package com.example.cars;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Mailer {
    public static void main(String[] args){
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.ssl.trust", "*");
        properties.put("mail.smtps.ssl.checkserveridentity", true);
        properties.put("mail.smtp.socketFactory.port", 465);
        properties.put("mail.smtp.socketFactory.class", "javax.net.ss1.SSLSocketFactory");
        properties.put("mail.smtp.auth", true);
        properties.put("mail.smtp.ssl.enable", true);
        properties.put("mail.smtp.port", 465);
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.debug", "true");
        Session session = Session.getDefaultInstance(properties, new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication("marheldasula@gmail.com","jjcyektwtkxmxiir");
                    }
                }
        );
        try{
            Message mess = new MimeMessage(session);
            mess.setFrom(new InternetAddress("marheldasula@gmail.com"));
            mess.setRecipients(Message.RecipientType.TO,InternetAddress.parse("markheld08@gmail.com"));
            mess.setSubject("Very very important letter!!!");
            mess.setText("♥");
            Transport.send(mess);
            System.out.println("qwerty");
        }
        catch (Exception ex) {
            ex.printStackTrace();
            System.out.println("Your message didn't send");
        }
        }
    }

