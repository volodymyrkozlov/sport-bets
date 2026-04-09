package com.volodymyrkozlov.sportbets.repository;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@EqualsAndHashCode
@AllArgsConstructor
public class BetEntity {
    private UUID betId;
    private UUID userId;
    private UUID eventId;
    private UUID eventMarketId;
    private UUID eventWinnerId;
    private BigDecimal amount;
}
