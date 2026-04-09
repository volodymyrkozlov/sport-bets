package com.volodymyrkozlov.sportbets.processor;

import java.util.Collection;

public interface RocketMqTemplate {

    void send(String topic,
              Collection<BetSettlement> eventOutcome);
}
