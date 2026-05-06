package com.re.cyber.service.impl;

import com.re.cyber.service.Sender;
import org.springframework.stereotype.Component;

@Component
public class EmailSender implements Sender {
    @Override
    public void send(String message) {
        System.out.println("[EMAIL SUCCESS]: " + message);
    }
}
