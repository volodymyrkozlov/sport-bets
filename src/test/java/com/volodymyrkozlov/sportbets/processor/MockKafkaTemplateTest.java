package com.volodymyrkozlov.sportbets.processor;

import com.volodymyrkozlov.sportbets.resource.EventOutcomeRequest;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationEventPublisher;

import static java.util.UUID.randomUUID;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class MockKafkaTemplateTest {

    private final ApplicationEventPublisher eventPublisher = mock(ApplicationEventPublisher.class);
    private final MockKafkaTemplate mockKafkaTemplate = new MockKafkaTemplate(eventPublisher);

    @Test
    void send() {
        // given
        var topic = "event-outcomes";
        var key = randomUUID();
        var eventOutcome = new EventOutcomeRequest(randomUUID(), "event-name", randomUUID());

        // when
        mockKafkaTemplate.send(topic, key, eventOutcome);

        // then
        verify(eventPublisher).publishEvent(eventOutcome);
    }

}
