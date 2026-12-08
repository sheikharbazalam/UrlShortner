package com.learner.urlshortener.consumer;

import com.learner.urlshortener.event.ClickEvent;
import com.learner.urlshortener.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;

@Component
@RequiredArgsConstructor 
public class ClickEventConsumer {
    private final StringRedisTemplate redisTemplate;
    private final UrlRepository urlRepository;

    

    //This annotation tells spring to constantly listen to our kafka topic "click-events" and whenever a new message is published to that topic, this method will be invoked with the message as the parameter.
    @KafkaListener(topics = "click-events", groupId = "click-event-consumer")
    @Transactional 
    public void consume(ClickEvent event) {
        String redisKey = "processed_event:" + event.getEventId();
        // setIfAbsent is Spring's version of Redis SETNX.
        // It asks Redis: "Does this key exist?"
        // If NO: It creates the key and returns TRUE. (Atomic operation)
        // If YES: It does nothing and returns FALSE.
        // We set it to expire in 24 hours to automatically clean up Redis memory.
        Boolean isNewEvent = redisTemplate.opsForValue().setIfAbsent(redisKey, "1", Duration.ofHours(24));
        if (Boolean.TRUE.equals(isNewEvent)) {
            urlRepository.incrementClickCount(event.getShortCode());
            // This is a new event, process it
            System.out.println("Processing new event: " + event.getShortCode());
            // Here you would add your logic to handle the click event, e.g., updating a database, sending a notification, etc.
        
            // urlRepository.incrementClickCount(event.getShortCode());
        } else {
            // This event has already been processed, ignore it
            System.out.println("Ignoring duplicate event: " + event.getEventId());  

    
}
    }
}
