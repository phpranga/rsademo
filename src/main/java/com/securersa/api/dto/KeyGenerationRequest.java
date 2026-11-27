package com.securersa.api.dto;

import jakarta.validation.constraints.NotNull;

public record KeyGenerationRequest(
        @NotNull(message = "keySize is required")
        Integer keySize
) {
}
