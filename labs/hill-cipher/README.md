# Hill cipher

## Objective

Apply 2 x 2 matrix multiplication modulo 26, including determinants and modular inverses.

1. Map letters to 0–25.
2. Fill the matrix row by row from four key letters.
3. Encrypt pairs using C = KP mod 26.
4. Decrypt using the inverse matrix when gcd(det(K),26)=1.
5. Odd plaintext length is padded with x.

```mermaid
flowchart LR
 A[Letter pair] --> B[Numeric vector]
 B --> C[Multiply mod 26]
 K[Key matrix] --> C
 C --> D[Ciphertext pair]
```

## Run

```bash
javac -d build labs/hill-cipher/src/hill/*.java
java -cp build hill.Main ddcf help enc
java -cp build hill.Main ddcf hiat dec
```

The key ddcf maps to [[3,3],[2,5]] with determinant 9. Expected: help -> hiat -> help.

Corrected original key indexing from row+column to row*2+column, normalized determinant for GCD validation, removed personal demo text and debug output, and added a local launcher. Padding is not automatically stripped. This historical cipher is not secure for modern applications.
