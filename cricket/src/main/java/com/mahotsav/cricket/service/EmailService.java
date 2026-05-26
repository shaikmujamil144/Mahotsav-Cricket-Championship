package com.mahotsav.cricket.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {
    
    private final JavaMailSender mailSender;
    
    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            message.setFrom("noreply@mahotsavcricket.com");
            
            mailSender.send(message);
            log.info("Email sent successfully to: {}", to);
        } catch (Exception e) {
            log.error("Failed to send email to: {}", to, e);
        }
    }
    
    public void sendMatchNotification(String to, String teamName, String matchDetails) {
        String subject = "Match Notification - " + teamName;
        String body = "Dear Team Captain,\n\n" +
                     "Your match details:\n" +
                     matchDetails + "\n\n" +
                     "Best regards,\n" +
                     "Mahotsav Cricket Management";
        
        sendEmail(to, subject, body);
    }
    
    public void sendRegistrationConfirmation(String to, String teamName) {
        String subject = "Registration Confirmed - " + teamName;
        String body = "Dear Team Captain,\n\n" +
                     "Your team '" + teamName + "' has been successfully registered.\n\n" +
                     "Best regards,\n" +
                     "Mahotsav Cricket Management";
        
        sendEmail(to, subject, body);
    }
    
    public void sendTournamentInvitation(String to, String tournamentName) {
        String subject = "Tournament Invitation - " + tournamentName;
        String body = "Dear Team,\n\n" +
                     "You are invited to participate in " + tournamentName + ".\n" +
                     "Please confirm your participation.\n\n" +
                     "Best regards,\n" +
                     "Mahotsav Cricket Management";
        
        sendEmail(to, subject, body);
    }
}
