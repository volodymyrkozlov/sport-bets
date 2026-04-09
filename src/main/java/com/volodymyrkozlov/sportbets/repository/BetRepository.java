package com.volodymyrkozlov.sportbets.repository;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

public interface BetRepository {

    Optional<BetEntity> findById(UUID id);

    Collection<BetEntity> findAllByEventIdAndEventWinnerIdIsNull(UUID eventId);

    Collection<BetEntity> findAllByBetIdIn(Collection<UUID> betIds);

    void saveAll(Collection<BetEntity> bets);

}
