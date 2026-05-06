package com.re.cyber.service.impl;

import com.re.cyber.service.Sender;
import org.springframework.stereotype.Component;

@Component
public class SmsSender implements Sender {
    @Override
    public void send(String message) {
        throw new RuntimeException("Ket noi mang bi dut. Khong the gui SMS!");
    }
}
