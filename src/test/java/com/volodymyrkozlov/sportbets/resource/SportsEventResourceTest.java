package com.volodymyrkozlov.sportbets.resource;

import com.volodymyrkozlov.sportbets.repository.BetEntity;
import com.volodymyrkozlov.sportbets.repository.InMemoryBetRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

import static java.util.UUID.randomUUID;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class SportsEventResourceTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private InMemoryBetRepository repository;

    @Test
    void test() throws Exception {
        // given
        var eventId = randomUUID();
        var eventWinnerId = randomUUID();
        var bet1 = new BetEntity(randomUUID(), randomUUID(), eventId, randomUUID(), null, new BigDecimal(1));
        var bet2 = new BetEntity(randomUUID(), randomUUID(), eventId, randomUUID(), null, new BigDecimal(1));

        var bet3 = new BetEntity(randomUUID(), randomUUID(), eventId, randomUUID(), randomUUID(), new BigDecimal(1));
        var bet4 = new BetEntity(randomUUID(), randomUUID(), randomUUID(), randomUUID(), eventWinnerId, new BigDecimal(1));

        repository.saveAll(Set.of(bet1, bet2, bet3, bet4));

        // when
        mockMvc.perform(post("/api/events/outcomes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "eventId": "%s",
                                  "eventName": "Barcelona vs Real Madrid",
                                  "eventWinnerId": "%s"
                                }
                                """.formatted(eventId, eventWinnerId)))
                .andExpect(status().isAccepted());

        // then
        assertThat(repository.findById(bet1.getBetId()))
                .contains(new BetEntity(bet1.getBetId(), bet1.getUserId(), bet1.getEventId(), bet1.getEventMarketId(), eventWinnerId, bet1.getAmount()));
        assertThat(repository.findById(bet2.getBetId()))
                .contains(new BetEntity(bet2.getBetId(), bet2.getUserId(), bet2.getEventId(), bet2.getEventMarketId(), eventWinnerId, bet2.getAmount()));
        assertThat(repository.findById(bet3.getBetId())).contains(bet3);
        assertThat(repository.findById(bet4.getBetId())).contains(bet4);
    }
}
