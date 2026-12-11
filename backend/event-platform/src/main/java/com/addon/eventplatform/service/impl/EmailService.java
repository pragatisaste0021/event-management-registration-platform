package com.addon.eventplatform.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    // public EmailService(JavaMailSender mailSender) {
    //     this.mailSender = mailSender;
    // }

    public EmailService(JavaMailSender mailSender) {

        this.mailSender = mailSender;
    }

    public void sendRegistrationConfirmation(
            String attendeeName,
            String attendeeEmail,
            String eventName,
            String registrationNumber,
            String ticketCategory) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(attendeeEmail);
        message.setSubject("Registration Confirmed - " + eventName);

        message.setText(
                "Hello " + attendeeName + ",\n\n" +
                "Your registration has been confirmed successfully!\n\n" +
                "Event: " + eventName + "\n" +
                "Registration Number: " + registrationNumber + "\n" +
                "Ticket Category: " + ticketCategory + "\n\n" +
                "Thank you for registering. We look forward to seeing you!\n\n" +
                "Regards,\nEvent Management Team"
        );

        mailSender.send(message);
    }
}
