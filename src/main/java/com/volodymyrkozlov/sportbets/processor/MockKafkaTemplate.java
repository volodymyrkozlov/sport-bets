package com.volodymyrkozlov.sportbets.processor;

import com.volodymyrkozlov.sportbets.resource.EventOutcomeRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class MockKafkaTemplate implements KafkaTemplate {
    private final ApplicationEventPublisher eventPublisher;

    @Override
    public void send(String topic,
                     UUID key,
                     EventOutcomeRequest eventOutcome) {
        log.info("Sending event to topic {} for key {}", topic, key);
        eventPublisher.publishEvent(eventOutcome);
    }
}
