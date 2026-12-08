package com.learner.urlshortener.event;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ClickEvent {
    private String eventId; // Unique identifier for the click event which event id get UUID and consumer remeber which IDs already processed and which not.
    private String shortCode;
    private Instant clickedAt;
    
}
