package com.example.kafkaDemo.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    @KafkaListener(topics = "my_topic", groupId = "group_id")
    public  void consumeMessage(String message){
        System.out.println("Message consumed: "+message);//gets triggered each time a msg gets published to a topic
    }
}
