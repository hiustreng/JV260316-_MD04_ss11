package com.example.pharmacy.service;

import com.example.pharmacy.dto.AlertMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlertSubscriber {

    private final ObjectMapper objectMapper;

    public void onMessage(String message, String pattern) {
        try {
            AlertMessage alert = objectMapper.readValue(message, AlertMessage.class);
            System.out.println("=== THONG BAO DASHBOARD QUAN LY ===");
            System.out.println("Type : " + alert.getType());
            System.out.println("Noi dung: " + alert.getMessage());
            System.out.println("===================================");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
