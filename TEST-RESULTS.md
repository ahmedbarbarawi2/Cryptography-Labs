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
