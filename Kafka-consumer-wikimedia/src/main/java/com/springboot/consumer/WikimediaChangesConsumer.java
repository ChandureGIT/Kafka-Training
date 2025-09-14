package com.springboot.consumer;

import com.springboot.entity.NumberStore;
import com.springboot.repository.NumberStoreRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class WikimediaChangesConsumer  {

    private static final Logger LOGGER = LoggerFactory.getLogger(WikimediaChangesConsumer.class);

    @Autowired
    private NumberStoreRepository numberStoreRepository;

    @KafkaListener(topics = "wikimedia_recentchange", groupId = "myGroup")
    public void consumeMessage(String messageEvent) {
        LOGGER.info(String.format("Message received from Event Source-> %s", messageEvent));
        NumberStore numberStore = new NumberStore(Long.valueOf(messageEvent));
        numberStoreRepository.save(numberStore);
    }
}
