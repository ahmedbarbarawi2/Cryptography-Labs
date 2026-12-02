# Local verification — additional coursework

The following representative checks passed on locally reconstructed Java implementations using the same algorithms and corrected source routines as the published additions (OpenJDK 21). A direct checkout of the GitHub repository could not be performed in the local execution environment, so these checks are not a claim that the full remote tree was compiled.

| Module | Check | Result |
| --- | --- | --- |
| DES | Known-answer block, inverse operation, first round key | PASS |
| Playfair | Standard example, prepared-text recovery, repeated filler | PASS |
| Columnar transposition | Uneven rows and spaces, independent short vector | PASS |
| Extended shift | Alphabet size 92, reversible text, single shift | PASS |
| Vernam | Equal-length byte XOR and inverse operation | PASS |
| Diffie–Hellman | Toy public values and matching shared value | PASS |

Public test outputs: DES 85E813540F0AB405; Playfair bmodzbxdnabekudmuixmmouvif; Columnar bfdaecg; Vernam 49474f484a; Diffie–Hellman shared toy value 2.

The seeded Hill extension has a runnable assertion but was not executed locally in this verification round. Run `bash scripts/test-new-labs.sh` from a local checkout to compile and test the published additions together. This is representative functional testing, not a cryptographic security audit.

## Current branch verification

Added `bash scripts/test-all-labs.sh` to compile every Java source using the Java 17 target and run representative known-answer, round-trip, edge-case and text-count checks. A direct checkout was blocked by unavailable GitHub DNS in the execution environment; this review inspected remote source files and added tests, but does not assert that the new script has passed on the current branch. Run the script locally for a fresh verification.

### Independently verified source files

The review reconstructed the published AES128.java, AES192.java and Kasiski.java from the original coursework and confirmed their Git blob SHA-1 hashes exactly match the published files. They were compiled with OpenJDK 21 using the Java 17 release target.

| Verified check | Result |
| --- | --- |
| AES-128/192 × ECB/CBC/CFB × 9 message lengths (0, 1, 15, 16, 17, 31, 32, 33, 64 bytes), round trips and byte-for-byte comparison with JCA | 54 passed |
| AES hex parser: three malformed inputs per key size | 6 passed |
| Kasiski repeated input, no repeated trigrams, mixed-case/punctuation and reuse of a single instance | Observed expected candidate/no-repeat/candidate outputs |

The AES audit code is in tests/aes/Audit.java; the Kasiski repeatability demo is in tests/classical/KasiskiAudit.java. The fixed test PRNG is used only to produce reproducible test bytes, never real secrets. Full-tree test execution remains unverified.
