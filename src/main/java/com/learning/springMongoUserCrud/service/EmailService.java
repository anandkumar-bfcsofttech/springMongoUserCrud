package com.learning.springMongoUserCrud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendWelcomeEmail(String to, String name) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("noreply@learning.com");
        message.setTo(to);
        message.setSubject("Welcome to User Management System");

        message.setText(
                "Hello " + name + ",\n\n"
                        + "Your account has been created successfully.\n\n"
                        + "Thank you for registering.\n\n"
                        + "Regards,\n"
                        + "Learning Team");

        mailSender.send(message);
    }
}