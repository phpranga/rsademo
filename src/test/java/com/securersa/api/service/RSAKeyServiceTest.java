package com.securersa.api.service;

import org.junit.jupiter.api.Test;

import java.security.KeyPair;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import static org.junit.jupiter.api.Assertions.*;

class RSAKeyServiceTest {

    private final RSAKeyService service = new RSAKeyService();

    @Test
    void generates2048BitRsaKeyPair() {
        KeyPair pair = service.generateKeyPair(2048);

        assertEquals(2048, ((RSAPublicKey) pair.getPublic()).getModulus().bitLength());
        assertEquals(2048, ((RSAPrivateKey) pair.getPrivate()).getModulus().bitLength());
        assertTrue(service.publicKeyToPem(pair.getPublic()).startsWith("-----BEGIN PUBLIC KEY-----"));
        assertTrue(service.privateKeyToPem(pair.getPrivate()).startsWith("-----BEGIN PRIVATE KEY-----"));
    }

    @Test
    void rejectsUnsupportedKeySize() {
        assertThrows(IllegalArgumentException.class,
                () -> service.generateKeyPair(3000));
    }
}
