# DES — Feistel network and key schedule

## Objective

Study 64-bit blocks, PC-1/PC-2, the sixteen 48-bit round keys, expansion, eight S-boxes and permutations.

```mermaid
flowchart TD
 A[64-bit block] --> B[Initial permutation]
 B --> C[16 Feistel rounds]
 K[PC1 / rotations / PC2] --> C
 C --> D[Swap halves R16 L16]
 D --> E[Final permutation]
```

## Build and run

From the repository root, with JDK 17+:

```bash
javac -d build labs/des/src/des/*.java
java -cp build des.Main
java -cp build des.Main enc 133457799BBCDFF1 0123456789ABCDEF
java -cp build des.Main dec 133457799BBCDFF1 85E813540F0AB405
```

## Expected result

Key 133457799BBCDFF1, plaintext 0123456789ABCDEF, ciphertext 85E813540F0AB405. Decryption restores the original block; the first subkey is 1B02EFFC7072.

The included demo asserts the expected result and fails if it does not match. These are public test inputs, not private coursework data.

## Implementation notes and limitations

Adapted from the complete DES.java, preserving its standard tables and core permutation/S-box/round routines. Corrected the P table to the DES specification, final half swap, decryption permutations and leading-zero handling. Replaced the shared mutable key list, unsafe text conversion and key/debug traces with a stateless hex-block interface. The two partial DES files and separate KEYS draft are superseded. Single DES has only a 56-bit effective key and is obsolete; do not use it in production.

[Back to lab index](../../README.md)
