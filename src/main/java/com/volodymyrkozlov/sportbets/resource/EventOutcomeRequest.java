package com.volodymyrkozlov.sportbets.resource;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record EventOutcomeRequest(@NotNull UUID eventId,
                                  @NotBlank String eventName,
                                  @NotNull UUID eventWinnerId) {
}
