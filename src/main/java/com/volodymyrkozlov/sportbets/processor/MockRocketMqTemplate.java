package com.volodymyrkozlov.sportbets.processor;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.Collection;

@Slf4j
@Component
@RequiredArgsConstructor
public class MockRocketMqTemplate implements RocketMqTemplate {
    private final ApplicationEventPublisher eventPublisher;

    @Override
    public void send(String topic,
                     Collection<BetSettlement> eventOutcomes) {
        log.info("Sending event to topic {}", topic);
        eventPublisher.publishEvent(new BetSettlementEvent(eventOutcomes));
    }
}
