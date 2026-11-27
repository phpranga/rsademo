package com.securersa.api.service;

import org.springframework.stereotype.Service;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Set;

@Service
public class RSAKeyService {

    private static final Set<Integer> SUPPORTED_KEY_SIZES =
            Set.of(2048, 3072, 4096);

    public KeyPair generateKeyPair(int keySize) {
        if (!SUPPORTED_KEY_SIZES.contains(keySize)) {
            throw new IllegalArgumentException(
                    "Supported key sizes are 2048, 3072 and 4096"
            );
        }

        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(keySize, new SecureRandom());
            return generator.generateKeyPair();
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("RSA key generation failed", ex);
        }
    }

    public String publicKeyToPem(PublicKey key) {
        return toPem("PUBLIC KEY", key.getEncoded());
    }

    public String privateKeyToPem(PrivateKey key) {
        return toPem("PRIVATE KEY", key.getEncoded());
    }

    private String toPem(String type, byte[] encoded) {
        String base64 = Base64.getMimeEncoder(64, new byte[]{'\n'})
                .encodeToString(encoded);
        return "-----BEGIN " + type + "-----\n"
                + base64
                + "\n-----END " + type + "-----";
    }
}
