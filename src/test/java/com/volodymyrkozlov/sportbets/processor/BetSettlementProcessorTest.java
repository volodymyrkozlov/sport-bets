package com.volodymyrkozlov.sportbets.processor;

import com.volodymyrkozlov.sportbets.repository.BetEntity;
import com.volodymyrkozlov.sportbets.repository.BetRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static java.util.UUID.randomUUID;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BetSettlementProcessorTest {

    private final BetRepository betRepository = mock(BetRepository.class);
    private final BetSettlementProcessor betSettlementProcessor = new BetSettlementProcessor(betRepository);

    @Test
    void processBetSettlement() {
        // given
        var bet = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), null, new BigDecimal(9));
        var betSettlement = new BetSettlement(bet.getBetId(), randomUUID());

        when(betRepository.findAllByBetIdIn(Set.of(betSettlement.betId())))
                .thenReturn(Set.of(bet));

        // when
        betSettlementProcessor.onMessage(new BetSettlementEvent(Set.of(betSettlement)));

        // then
        verify(betRepository).saveAll(List.of(bet));
    }

}
