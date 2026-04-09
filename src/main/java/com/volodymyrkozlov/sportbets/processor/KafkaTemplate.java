package com.volodymyrkozlov.sportbets.processor;

import com.volodymyrkozlov.sportbets.resource.EventOutcomeRequest;

import java.util.UUID;

public interface KafkaTemplate {

    void send(String topic,
              UUID key,
              EventOutcomeRequest eventOutcome);
}
