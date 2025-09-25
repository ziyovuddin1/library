package com.example.hometasktomcat10.utils;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;
import java.util.Random;

public class EmailSender {
    public static String generateCode() {
        Random random = new Random();
        int code = 100000 + random.nextInt(900000);
        return String.valueOf(code);
    }

    public static void sendEmail(String recipientEmail, String verificationCode) {
        final String senderEmail = "ziyoziyodullayev4@gmail.com";
        final String senderPassword = "morubciyrecahsfa";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        try {

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(senderEmail));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
            message.setSubject("Tasdiqlash kodingiz");
            message.setText("Sizning tasdiqlash kodingiz: " + verificationCode);

            Transport.send(message);
            System.out.println("Tasdiqlash kodi emailga yuborildi!");

        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Email yuborishda xatolik yuz berdi.");
        }
    }

}

