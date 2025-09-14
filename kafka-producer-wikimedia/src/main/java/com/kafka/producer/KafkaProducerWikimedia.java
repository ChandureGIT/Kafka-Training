package com.kafka.producer;

import com.kafka.controller.KafkaEvenRestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerWikimedia {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaEvenRestController.class);
    KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerWikimedia(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishMessage(String number) {
        String topic = "wikimedia_recentchange";
        LOGGER.info(String.format("Message sent to " +topic+ "-> %s", number));
        kafkaTemplate.send(topic, number);
    }
}
