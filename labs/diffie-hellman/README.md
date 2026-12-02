# Diffie–Hellman key agreement

## Objective

Compute modular exponentiation and demonstrate that two participants derive the same shared value.

```mermaid
sequenceDiagram
 participant A as Alice
 participant B as Bob
 A->>B: g^a mod p
 B->>A: g^b mod p
 Note over A,B: Both compute g^(ab) mod p
```

## Build and run

From the repository root, with JDK 17+:

```bash
javac -d build labs/diffie-hellman/src/diffiehellman/*.java
java -cp build diffiehellman.DifieHeliman
```

## Expected result

Original toy parameters p=23, g=5, a=6, b=15 yield public values 8 and 19 and shared value 2.

The included demo asserts the expected result and fails if it does not match. These are public test inputs, not private coursework data.

## Implementation notes and limitations

Corrected DifieHeliman.java: Java's ^ is XOR, not exponentiation; use BigInteger.modPow. The original Main combined the tiny shared value with DES through text padding. That insecure construction is not published as a real protocol. Tiny parameters, unauthenticated DH and raw shared secrets are unsuitable for real communication. Use vetted authenticated key exchange and a standard key derivation function.

[Back to lab index](../../README.md)
