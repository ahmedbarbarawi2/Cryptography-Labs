# Playfair cipher

## Objective

Build a 5×5 square with I/J merged and apply row, column or rectangle rules to digraphs.

```mermaid
flowchart LR
 A[Normalize and split text] --> B[Find letter coordinates]
 K[Keyword square] --> B
 B --> C[Row / column / rectangle]
 C --> D[Ciphertext pairs]
```

## Build and run

From the repository root, with JDK 17+:

```bash
javac -d build labs/playfair/src/playfair/*.java
java -cp build playfair.Playfair
java -cp build playfair.Playfair enc playfairexample hidethegoldinthetreestump
```

## Expected result

Keyword playfairexample; plaintext hidethegoldinthetreestump; ciphertext bmodzbxdnabekudmuixmmouvif. Decryption returns prepared text with filler characters.

The included demo asserts the expected result and fails if it does not match. These are public test inputs, not private coursework data.

## Implementation notes and limitations

Uses the student's keyword-square and position routines; the console and file variants were refactored into a returning transform. Fixed duplicate x and odd-length digraph preparation and removed local file paths. Fillers are not automatically stripped; normalized text loses punctuation and the I/J distinction. Both supplied Playfair variants are consolidated here. Historical cipher only.

[Back to lab index](../../README.md)
