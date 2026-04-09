package com.volodymyrkozlov.sportbets.repository;

import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryBetRepository implements BetRepository {
    private final Map<UUID, BetEntity> betsRepository = new ConcurrentHashMap<>();

    @Override
    public Optional<BetEntity> findById(UUID id) {
        return Optional.ofNullable(betsRepository.get(id));
    }

    @Override
    public Collection<BetEntity> findAllByEventIdAndEventWinnerIdIsNull(UUID eventId) {
        return betsRepository.values()
                .stream()
                .filter(bet -> bet.getEventId().equals(eventId) && bet.getEventWinnerId() == null)
                .toList();
    }

    @Override
    public Collection<BetEntity> findAllByBetIdIn(Collection<UUID> betIds) {
        return betIds.stream()
                .map(betsRepository::get)
                .toList();
    }

    @Override
    public void saveAll(Collection<BetEntity> bets) {
        bets.forEach(bet -> betsRepository.put(bet.getBetId(), bet));
    }
}
