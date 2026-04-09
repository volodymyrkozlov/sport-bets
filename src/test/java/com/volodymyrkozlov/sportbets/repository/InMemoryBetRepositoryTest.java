package com.volodymyrkozlov.sportbets.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static java.util.UUID.randomUUID;
import static org.assertj.core.api.Assertions.assertThat;

class InMemoryBetRepositoryTest {

    private InMemoryBetRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryBetRepository();
    }

    @Test
    void saveAll() {
        // given
        var bet1 = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), null, new BigDecimal(100));
        var bet2 = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), null, new BigDecimal(50));

        // when
        repository.saveAll(List.of(bet1, bet2));

        // then
        var result = repository.findAllByBetIdIn(List.of(bet1.getBetId(), bet2.getBetId()));
        assertThat(result).containsExactlyInAnyOrder(bet1, bet2);
    }

    @Test
    void findAllByBetIdIn() {
        // given
        var bet1 = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), null, new BigDecimal(100));
        var bet2 = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), randomUUID(), new BigDecimal(50));
        var bet3 = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), null, new BigDecimal(75));
        repository.saveAll(List.of(bet1, bet2, bet3));

        // when
        var result = repository.findAllByBetIdIn(Set.of(bet1.getBetId(), bet3.getBetId()));

        // then
        assertThat(result).containsExactlyInAnyOrder(bet1, bet3);
    }

    @Test
    void findAllByEventIdAndEventWinnerIdIsNull() {
        // given
        var eventId = randomUUID();
        var bet1 = new BetEntity(randomUUID(), randomUUID(), eventId, randomUUID(), null, new BigDecimal(100));
        var bet2 = new BetEntity(randomUUID(), randomUUID(), eventId, randomUUID(), null, new BigDecimal(50));
        var bet3 = new BetEntity(randomUUID(), randomUUID(), eventId, randomUUID(), randomUUID(), new BigDecimal(75));
        var bet4 = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), null, new BigDecimal(25));
        repository.saveAll(List.of(bet1, bet2, bet3, bet4));

        // when
        var result = repository.findAllByEventIdAndEventWinnerIdIsNull(eventId);

        // then
        assertThat(result).containsExactlyInAnyOrder(bet1, bet2);
    }

}
