# Columnar transposition

## Objective

Write text in rows and read columns in numeric-key order; reconstruct unequal-length columns on decryption.

```mermaid
flowchart LR
 A[Plaintext rows] --> B[Column positions]
 K[Numeric permutation] --> B
 B --> C[Read by rank]
 C --> D[Ciphertext]
```

## Build and run

From the repository root, with JDK 17+:

```bash
javac -d build labs/columnar-transposition/src/columnar/*.java
java -cp build columnar.Colomnar
java -cp build columnar.Colomnar enc 3142 abcdefg
java -cp build columnar.Colomnar dec 3142 bfdaecg
```

## Expected result

For key 3142, abcdefg encrypts to bfdaecg and decrypts to abcdefg. The demo also checks an uneven message containing spaces.

The included demo asserts the expected result and fails if it does not match. These are public test inputs, not private coursework data.

## Implementation notes and limitations

Refactored Colomnar.java. The original removed literal spaces and filled every column to the same length on decryption. This version uses actual column positions, preserves spaces and handles incomplete final rows. Valid numeric keys contain 2–9 distinct digits from 1 to n. Seed-derived java.util.Random keys are predictable; this is a teaching cipher.

[Back to lab index](../../README.md)
