package com.re.cyber.service;

import com.re.cyber.service.impl.EmailSender;
import com.re.cyber.service.impl.SmsSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final EmailSender emailSender;
    private final SmsSender smsSender;

    @Autowired
    public NotificationService(EmailSender emailSender, SmsSender smsSender) {
        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    public void notifyRecharge(String username, double amount) {
        String msg = "Tai khoan " + username + " vua nap " + amount + " VND";
        
        try {
            emailSender.send(msg);
        } catch (Exception e) {
            System.err.println("[EMAIL FAILED]: " + e.getMessage());
        }

        try {
            smsSender.send(msg);
        } catch (Exception e) {
            System.err.println("[SMS FAILED]: " + e.getMessage());
        }
        
        System.out.println("Hoan tat tien trinh thong bao.");
    }
}
