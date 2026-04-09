package com.volodymyrkozlov.sportbets.processor;

import com.volodymyrkozlov.sportbets.repository.BetRepository;
import com.volodymyrkozlov.sportbets.resource.EventOutcomeRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventOutcomeProcessor {

    private static final String BET_SETTLEMENTS_TOPIC = "bet-settlements";

    private final BetRepository betRepository;
    private final RocketMqTemplate rocketMqTemplate;

    @EventListener
    public void consumeEventOutcome(EventOutcomeRequest eventOutcome) {
        final var betSettlements = betRepository.findAllByEventIdAndEventWinnerIdIsNull(eventOutcome.eventId())
                .stream()
                .map(bet -> new BetSettlement(bet.getBetId(), eventOutcome.eventWinnerId()))
                .toList();

        rocketMqTemplate.send(BET_SETTLEMENTS_TOPIC, betSettlements);
    }
}
