# SecureRSA API

A learning-focused Spring Boot REST API starter. The first milestone provides RSA key-pair generation and PEM encoding.

## Requirements

- JDK 21 or newer
- Maven 3.6.3 or newer

## Run

```bash
mvn clean test
mvn spring-boot:run
```

The API listens on `http://localhost:8080` by default.

## Generate an RSA key pair

```bash
curl -X POST http://localhost:8080/api/v1/keys/generate \\
  -H 'Content-Type: application/json' \\
  -d '{"keySize":2048}'
```

Supported key sizes: `2048`, `3072`, `4096`.

Health check: `GET http://localhost:8080/actuator/health`.

## Security warning

This initial learning endpoint generates the private key in the application process and returns it in the HTTP response. It does not persist the key, but the server temporarily handles private key material. Do not expose this endpoint publicly as-is. For a public-facing product, add authentication, rate limiting, TLS, abuse controls, secret-safe logging, and preferably client-side key generation or a properly designed KMS/HSM integration. Never commit generated private keys to source control or share real private keys in support requests.

This project is a starting point, not a security-audited product. Have the design independently reviewed before using it for production or selling it with production-security claims.
