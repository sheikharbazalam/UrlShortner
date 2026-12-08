package com.learner.urlshortener.producer;

import com.learner.urlshortener.event.ClickEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ClickEventProducer {
    //KafkaTemplate is Spring's tool for sending messages
    private final KafkaTemplate<String, ClickEvent> kafkaTemplate;
    public ClickEvent publish;

    public ClickEventProducer(KafkaTemplate<String, ClickEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(ClickEvent event) {
        // Send the click event to the Kafka topic "click-events"
        kafkaTemplate.send("click-events", event.getShortCode(), event);
        System.out.println("Published event to kafka: " + event.getEventId());
    }

    
}
