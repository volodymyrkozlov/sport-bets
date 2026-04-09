package com.volodymyrkozlov.sportbets.processor;

import java.util.UUID;

public record BetSettlement(UUID betId,
                            UUID eventWinnerId) {
}
