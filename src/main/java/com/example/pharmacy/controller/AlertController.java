package com.example.pharmacy.controller;

import com.example.pharmacy.dto.AlertMessage;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/alerts")
@RequiredArgsConstructor
public class AlertController {

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    // Bai 3: Gui thong bao vao Redis Pub/Sub channel
    @PostMapping
    public ResponseEntity<String> sendAlert(@RequestBody AlertMessage alert) throws JsonProcessingException {
        String topic = (alert.getTopicListen() != null && !alert.getTopicListen().isBlank())
                ? alert.getTopicListen()
                : "pharmacy-alerts";
        String jsonMessage = objectMapper.writeValueAsString(alert);
        redisTemplate.convertAndSend(topic, jsonMessage);
        return ResponseEntity.ok("Da gui thong bao den kenh : " + topic);
    }
}
