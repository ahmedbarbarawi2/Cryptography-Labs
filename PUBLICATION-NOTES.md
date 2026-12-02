# Publication notes

The existing classical and Hill repositories and the uploaded Java labs are consolidated here. Core algorithm code is retained; local launchers and the Count/Driver repair are publication adaptations.

Excluded: GmailSender, SendSms, maincrypto (external integrations and potential secrets), incomplete Encryption.java, empty placeholder classes, former menu programs, old compiled binaries, bundled JARs and IDE files. Personal Windows paths and personal demo messages are removed. Original files remain private. No third-party license is asserted.

AES known-answer vectors and mode round trips were checked locally after the padding and trace fixes. Additional input guards are included. Other modules have reproducible commands and expected examples, not a claim of complete end-to-end verification.

Current tree cleanup does not remove previous Git commits or forks. Revoke any previously exposed credentials at their providers and audit Git history, including old binaries. Never commit private inputs, keys or environment files.

A local compilation and representative classical-cipher checks also identified a Vigenere decryption loop using plaintext length. Both decryption loops now use ciphertext length.

## Additional coursework batch

Added DES (complete version corrected), Playfair, columnar transposition, Vernam, Diffie–Hellman, extended shift and a seeded Hill demonstration. Source algorithms are retained or adapted as described in each lab README. New test launchers use synthetic/public inputs. Partial DES/KEYS sketches, duplicate shift/brute-force/Hill/Playfair variants, the later incomplete Kasiski draft (existing implementation retained), unfinished CBF and empty drivers/Encryption classes are not published as separate runnable labs. The previous AES module already covers CFB. Raw plaintext/ciphertext and analysis/brute-force output files were excluded from public upload; no new personal data, keys or external-service calls are needed. The new code has runnable checks, but publication does not imply a full audit or exhaustive test coverage.
