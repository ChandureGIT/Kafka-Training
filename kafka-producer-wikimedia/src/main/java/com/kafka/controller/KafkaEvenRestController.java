package com.kafka.controller;

import com.kafka.producer.KafkaProducerWikimedia;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("a1/api/message")
public class KafkaEvenRestController {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaEvenRestController.class);
    private final KafkaProducerWikimedia kafkaProducerWikimedia;

    public KafkaEvenRestController(KafkaProducerWikimedia kafkaProducerWikimedia) {
        this.kafkaProducerWikimedia = kafkaProducerWikimedia;
    }

    @GetMapping("/number")
    public ResponseEntity<String> publishMessage() throws InterruptedException {

        for (int i = 1; i <= 100; i++) {
            kafkaProducerWikimedia.publishMessage(String.valueOf(i));
            LOGGER.info(String.format("Message sent  -> %s", i));
            Thread.sleep(1000);
        }
        return ResponseEntity.ok("Message sent to Kafka Topic");
    }
}
