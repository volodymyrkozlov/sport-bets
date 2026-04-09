package com.volodymyrkozlov.sportbets.processor;

import java.util.Collection;

public record BetSettlementEvent(Collection<BetSettlement> betSettlements) {
}
