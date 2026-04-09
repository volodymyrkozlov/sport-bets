package com.volodymyrkozlov.sportbets.processor;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationEventPublisher;

import java.util.List;

import static java.util.UUID.randomUUID;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class MockRocketMqTemplateTest {

    private final ApplicationEventPublisher eventPublisher = mock(ApplicationEventPublisher.class);
    private final MockRocketMqTemplate mockRocketMqTemplate = new MockRocketMqTemplate(eventPublisher);

    @Test
    void send() {
        // given
        var topic = "bet-settlements";
        var betSettlements = List.of(
                new BetSettlement(randomUUID(), randomUUID()),
                new BetSettlement(randomUUID(), randomUUID())
        );

        // when
        mockRocketMqTemplate.send(topic, betSettlements);

        // then
        verify(eventPublisher).publishEvent(new BetSettlementEvent(betSettlements));
    }

}
