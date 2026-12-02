# Cryptography Labs

Practical Java implementations of cryptographic algorithms, cryptanalysis and key agreement. Each module includes source code, an explanation of the algorithm, build commands, reproducible examples and security limitations.

**Java 17+ · Standard library only · Offline demonstrations**

## Explore the labs

| Lab | What you can learn |
| --- | --- |
| [Text analysis](labs/text-analysis/README.md) | Letter frequencies, line and word counts |
| [Classical ciphers](labs/classical-ciphers/README.md) | Additive, extended shift, monoalphabetic, Vigenere, Rail Fence, frequency analysis, Kasiski |
| [Hill cipher](labs/hill-cipher/README.md) | Matrix multiplication, modular inverses and seeded keys |
| [Playfair](labs/playfair/README.md) | Digraph substitution and a 5 x 5 key square |
| [Columnar transposition](labs/columnar-transposition/README.md) | Column permutations and uneven rows |
| [Vernam](labs/vernam/README.md) | Bytewise XOR and key-length constraints |
| [DES](labs/des/README.md) | Feistel rounds, key schedule and S-boxes |
| [AES](labs/aes/README.md) | AES-128/192, key expansion, ECB, CBC and CFB |
| [Diffie–Hellman](labs/diffie-hellman/README.md) | Modular exponentiation and key agreement |

## Start here

From a local checkout, compile and run the AES demo:

```bash
javac -d build labs/aes/src/aes/*.java
java -cp build aes.Main
```

To compile every Java module and execute representative checks in one command on Linux, macOS or Git Bash:

```bash
bash scripts/test-all-labs.sh
```

The script uses temporary build output and exits on a failed assertion. No services, credentials or third-party dependencies are required.

## Public reference examples

| Algorithm | Input | Expected output |
| --- | --- | --- |
| Additive (shift 3) | Hello | Khoor |
| Vigenere (lemon) | attackatdawn | lxfopvefrnhr |
| Hill (ddcf) | help | hiat |
| DES (public 64-bit key) | 0123456789ABCDEF | 85E813540F0AB405 |
| AES-128 (public ascending-byte key) | 00112233445566778899AABBCCDDEEFF | 69C4E0D86A7B0430D8CDB78070B4C55A |

The AES implementations additionally passed 60 checks on source files whose Git blob hashes matched the published code. Exact demonstration keys and commands are in the corresponding lab guides. Expected outputs are not a claim that the current branch has passed continuous integration.

## Security and verification

These are educational implementations, not production cryptography. Classical ciphers and DES are obsolete. ECB leaks patterns; CBC and CFB alone do not authenticate data. Use vetted authenticated encryption for real applications. No personal plaintext, passwords, email accounts or external API credentials are required.

[Verification notes](TEST-RESULTS.md) · [Publication and privacy notes](PUBLICATION-NOTES.md)
