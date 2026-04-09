package com.volodymyrkozlov.sportbets.resource;

import com.volodymyrkozlov.sportbets.processor.KafkaTemplate;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Validated
@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class SportsEventResource {

    private static final String EVENT_OUTCOMES_TOPIC = "event-outcomes";

    private final KafkaTemplate kafkaTemplate;

    @PostMapping("/outcomes")
    public ResponseEntity<Void> publish(@Valid @RequestBody EventOutcomeRequest eventOutcome) {
        kafkaTemplate.send(EVENT_OUTCOMES_TOPIC, eventOutcome.eventId(), eventOutcome);

        return ResponseEntity.accepted().build();
    }
}
