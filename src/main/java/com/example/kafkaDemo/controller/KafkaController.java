package com.example.kafkaDemo.controller;

import com.example.kafkaDemo.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class KafkaController {
    private final KafkaProducerService producerService;

    @GetMapping("/send")
    public String sendMessage(@RequestParam String message){
        producerService.sendMessage(message);
        return "Message sent: "+message;
    }
}
