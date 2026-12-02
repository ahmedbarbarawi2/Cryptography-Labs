# Text analysis

Count lines, whitespace-separated words and ASCII letters, then calculate a letter-frequency table.

```bash
javac -d build labs/text-analysis/src/textanalysis/*.java
java -cp build textanalysis.Driver labs/text-analysis/examples/sample.txt
```

The synthetic sample contains 2 lines, 4 words and 27 ASCII letters. The original Count/Driver exercise was repaired to remove personal paths, replace the missing Manager class, handle uppercase and empty text, and calculate percentages over ASCII letters. No data is transmitted.
