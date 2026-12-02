# Cryptography Labs — Java

Academic cryptography portfolio | Birzeit University

Consolidated Java coursework covering text analysis, classical ciphers, Hill cipher, cryptanalysis, DES, AES, Vernam and key agreement. Original algorithm implementations are preserved where practical, with portable examples and documented corrections.

| Lab | Topics |
| --- | --- |
| [Text analysis](labs/text-analysis/README.md) | Line, word and letter counts; frequency analysis |
| [Classical ciphers](labs/classical-ciphers/README.md) | Additive, extended shift, monoalphabetic, Vigenere, Rail Fence, exhaustive toy-key search, Kasiski |
| [Hill cipher](labs/hill-cipher/README.md) | 2 x 2 matrices, modular arithmetic, seeded invertible matrices |
| [AES](labs/aes/README.md) | AES-128/192, key expansion, ECB, CBC, CFB |
| [DES](labs/des/README.md) | PC-1, PC-2, Feistel rounds, S-boxes |
| [Playfair](labs/playfair/README.md) | 5×5 square, digraph substitution |
| [Columnar transposition](labs/columnar-transposition/README.md) | Numeric column order, uneven rows |
| [Vernam](labs/vernam/README.md) | Equal-length byte XOR |
| [Diffie–Hellman](labs/diffie-hellman/README.md) | Modular exponentiation and toy key agreement |

## Quick start

JDK 17 or newer. No external libraries, email services or API credentials required.

```bash
javac -d build labs/aes/src/aes/*.java
java -cp build aes.Main
```

Each lab has independent source, commands, examples and limitations. More labs can be added in the labs directory.

## Additional lab checks

Run `bash scripts/test-new-labs.sh` from the root to compile and execute the new lab demos. This script is a reproducibility aid, not a CI status badge. See [local verification results](TEST-RESULTS.md).

## Security

Educational use only. Classical ciphers are insecure. ECB leaks patterns; CBC and CFB alone provide no authentication. For production use vetted authenticated encryption such as AES-GCM with correct nonce management. Do not use these implementations for real secrets.

[Publication notes](PUBLICATION-NOTES.md)
