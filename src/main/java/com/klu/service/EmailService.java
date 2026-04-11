package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender sender;

    public void sendPassword(String email, String password) {

        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(email);
            msg.setSubject("Your Login Password");
            msg.setText("Your password is: " + password);

            sender.send(msg);

            System.out.println("Email sent successfully ✅");

        } catch (Exception e) {
            System.out.println("Email sending failed ❌: " + e.getMessage());
        }
    }
}