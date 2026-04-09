package com.volodymyrkozlov.sportbets.processor;

import com.volodymyrkozlov.sportbets.repository.BetEntity;
import com.volodymyrkozlov.sportbets.repository.BetRepository;
import com.volodymyrkozlov.sportbets.resource.EventOutcomeRequest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

import static java.util.UUID.randomUUID;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EventOutcomeProcessorTest {

    private final BetRepository betRepository = mock(BetRepository.class);
    private final RocketMqTemplate rocketMqTemplate = mock(RocketMqTemplate.class);
    private final EventOutcomeProcessor eventOutcomeProcessor = new EventOutcomeProcessor(betRepository, rocketMqTemplate);

    @Test
    void consumeEventOutcome() {
        // given
        var bet = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), null, new BigDecimal(100));
        var eventOutcome = new EventOutcomeRequest(bet.getEventId(), "event-name", randomUUID());

        when(betRepository.findAllByEventIdAndEventWinnerIdIsNull(eventOutcome.eventId()))
                .thenReturn(Set.of(bet));

        // when
        eventOutcomeProcessor.consumeEventOutcome(eventOutcome);

        // then
        verify(rocketMqTemplate).send("bet-settlements", List.of(new BetSettlement(bet.getBetId(), eventOutcome.eventWinnerId())));
    }

}
