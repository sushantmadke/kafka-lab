package com.sushant.consumerservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(
            topics = "user-events",
            groupId = "user-consumer-group"
    )
    public void consume(String message) {
        System.out.println("Consumed message: " + message);
    }
}
