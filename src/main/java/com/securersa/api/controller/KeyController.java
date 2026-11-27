package com.securersa.api.controller;

import com.securersa.api.dto.KeyGenerationRequest;
import com.securersa.api.dto.KeyPairResponse;
import com.securersa.api.service.RSAKeyService;
import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.KeyPair;

@RestController
@RequestMapping("/api/v1/keys")
public class KeyController {

    private final RSAKeyService rsaKeyService;

    public KeyController(RSAKeyService rsaKeyService) {
        this.rsaKeyService = rsaKeyService;
    }

    @PostMapping("/generate")
    public ResponseEntity<KeyPairResponse> generateKeys(
            @Valid @RequestBody KeyGenerationRequest request) {

        if (request.keySize() == null ||
                !java.util.Set.of(2048, 3072, 4096).contains(request.keySize())) {
            throw new IllegalArgumentException(
                    "Supported key sizes are 2048, 3072 and 4096"
            );
        }

        KeyPair keyPair = rsaKeyService.generateKeyPair(request.keySize());

        KeyPairResponse response = new KeyPairResponse(
                "RSA",
                request.keySize(),
                rsaKeyService.publicKeyToPem(keyPair.getPublic()),
                rsaKeyService.privateKeyToPem(keyPair.getPrivate()),
                "PEM"
        );

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(response);
    }
}
