# Publication notes

The existing classical and Hill repositories and the uploaded Java labs are consolidated here. Core algorithm code is retained; local launchers and the Count/Driver repair are publication adaptations.

Excluded: GmailSender, SendSms, maincrypto (external integrations and potential secrets), incomplete Encryption.java, empty placeholder classes, former menu programs, old compiled binaries, bundled JARs and IDE files. Personal Windows paths and personal demo messages are removed. Original files remain private. No third-party license is asserted.

AES known-answer vectors and mode round trips were checked locally after the padding and trace fixes. Additional input guards are included. Other modules have reproducible commands and expected examples, not a claim of complete end-to-end verification.

Current tree cleanup does not remove previous Git commits or forks. Revoke any previously exposed credentials at their providers and audit Git history, including old binaries. Never commit private inputs, keys or environment files.

A local compilation and representative classical-cipher checks also identified a Vigenere decryption loop using plaintext length. Both decryption loops now use ciphertext length.
