package com.volodymyrkozlov.sportbets.processor;

import com.volodymyrkozlov.sportbets.repository.BetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class BetSettlementProcessor  {

    private final BetRepository betRepository;

    @EventListener
    public void onMessage(BetSettlementEvent event) {
        final var eventWinnerByBetId = event.betSettlements().stream()
                .collect(Collectors.toMap(BetSettlement::betId, BetSettlement::eventWinnerId));

        final var winnerBets = betRepository.findAllByBetIdIn(eventWinnerByBetId.keySet()).stream()
                .peek(bet -> bet.setEventWinnerId(eventWinnerByBetId.get(bet.getBetId())))
                .toList();

        betRepository.saveAll(winnerBets);
    }
}
