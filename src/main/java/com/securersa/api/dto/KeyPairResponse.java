package com.securersa.api.dto;

public record KeyPairResponse(
        String algorithm,
        int keySize,
        String publicKey,
        String privateKey,
        String format
) {
}
