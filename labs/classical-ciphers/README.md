# Classical ciphers and cryptanalysis

## Objective

Study substitution, transposition and statistical weaknesses using local demonstration text.

| Algorithm | Principle |
| --- | --- |
| Additive | C = (P + k) mod 26 |
| Monoalphabetic | Fixed substitution permutation from a demo seed |
| Vigenere | Repeating letter key |
| Rail Fence | Zigzag transposition |
| Exhaustive search | Enumerate 26 additive shifts |
| Frequency analysis | Count ASCII letters and estimate shift |
| Kasiski | Repeated trigrams and distance GCD |

```mermaid
flowchart LR
 P[Plaintext] --> C[Substitution or transposition]
 K[Demo key] --> C
 C --> R[Ciphertext]
```

## Compile and run

From repository root:

```bash
javac -d build labs/classical-ciphers/src/classical/*.java
java -cp build classical.Main additive "Hello" 3 enc
java -cp build classical.Main additive "Khoor" 3 dec
java -cp build classical.Main mono "hello" demo-seed enc
java -cp build classical.Main vigenere attackatdawn lemon enc
java -cp build classical.Main vigenere lxfopvefrnhr lemon dec
java -cp build classical.Main rail wearediscoveredfleeatonce 3 enc
java -cp build classical.Main brute Khoor
java -cp build classical.Main frequency eeeeaaaabbc
java -cp build classical.Main kasiski abcxyzabcxyzabc
```

Expected examples: Hello -> Khoor; attackatdawn -> lxfopvefrnhr; Rail Fence -> wecrlteerdsoeefeaocaivden.

Original algorithm classes are retained with relative paths and selected input fixes. The new launcher uses local single-operation invocations instead of the old network-connected menu. Start a separate process per operation because the original classes use static state. Legacy file helpers are not used by the launcher. Preprocessing differs by algorithm; use ASCII letters for the non-additive demonstrations. Deterministic Random/hashCode mapping is for education, not security. Frequency and Kasiski results are heuristic.

## Extended shift exercise

The second shift lab uses the original 92-character alphabet (uppercase, lowercase, digits and symbols). Unsupported characters, including spaces in this alphabet variant, are preserved. Shifts are normalized with floorMod; the deterministic seed mode is for demonstration only. The other 26-letter shift implementation duplicates the existing Additive lab.

```bash
javac -d build labs/classical-ciphers/src/classical/*.java
java -cp build classical.ExtendedShift
java -cp build classical.ExtendedShift enc 15 "Hello, Lab 2026!"
```

Source: Shift_cipher_2.java and the related Encryption lab. The original file-output and input-menu paths are omitted.
