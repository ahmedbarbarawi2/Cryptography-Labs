# AES-128 and AES-192

## Objective

Study AES rounds, key expansion, inverse operations and block modes through the supplied Java implementations.

| Variant | Key bytes | Rounds | Block bytes |
| --- | --- | --- | --- |
| AES-128 | 16 | 10 | 16 |
| AES-192 | 24 | 12 | 16 |

```mermaid
flowchart TD
 A[Input block] --> B[Initial AddRoundKey]
 B --> C[SubBytes]
 C --> D[ShiftRows]
 D --> E[MixColumns]
 E --> F[AddRoundKey]
 F -->|Middle rounds| C
 F -->|Final round| G[SubBytes and ShiftRows]
 G --> H[Final AddRoundKey]
 H --> I[Ciphertext]
```

## Verification

```bash
javac -d build labs/aes/src/aes/*.java
java -cp build aes.Main
```

The included test runner checks public standard known-answer vectors, inverse blocks and ECB/CBC/CFB round trips.

| Test | Expected ciphertext |
| --- | --- |
| AES-128 | 69c4e0d86a7b0430d8cdb78070b4c55a |
| AES-192 | dda97ca4864cdfe06eaf70a0ec0d7191 |

Both use plaintext 00112233445566778899aabbccddeeff and ascending-byte keys (see Main.java). Reference: NIST FIPS 197.

## Corrections

Fixed AES-128 padding from zeros to PKCS#7, validated padding and lengths, removed debug traces, replaced the old interactive driver with an offline standard test runner. Fixed zero IV is a public test value only. ECB, CBC and CFB are educational, not authenticated encryption. No production-security or side-channel-resistance claim is made.
