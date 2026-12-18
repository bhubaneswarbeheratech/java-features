package org.example.SOLIDPrinciples.DIP.BadCode;

public class EmailService {
    public void sendEmail(String message) {
        System.out.println("Sending email: " + message);
    }
}