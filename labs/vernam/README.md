# Vernam cipher — byte XOR

## Objective

Demonstrate C = P XOR K and P = C XOR K.

```mermaid
flowchart LR
 P[Message bytes] --> X[XOR]
 K[Equal-length key] --> X
 X --> C[Ciphertext]
```

## Build and run

From the repository root, with JDK 17+:

```bash
javac -d build labs/vernam/src/vernam/*.java
java -cp build vernam.Vernam
```

## Expected result

Public message HELLO and key 0102030405 produce hexadecimal ciphertext 49474f484a; applying the same XOR recovers HELLO.

The included demo asserts the expected result and fails if it does not match. These are public test inputs, not private coursework data.

## Implementation notes and limitations

Refactored vernam.java to use fixed-width bytes rather than variable-width binary character strings, and to reject unequal lengths. This is a deterministic classroom test, not a secure OTP generator. Perfect secrecy requires an independent uniformly random secret key as long as the message, used exactly once. The demo key is public.

[Back to lab index](../../README.md)
