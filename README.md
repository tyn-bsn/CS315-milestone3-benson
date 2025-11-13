# CS315 Milestone 3 – WordCounter

## Environment

- **Editor:** VS Code (macOS)
- **Compiler:** Java 17+ (standard `javac`)
- **Run Environment:** macOS Terminal / iTerm2

## How to Build

From the project root (`CS315-milestone3-benson/`), run:

```bash
javac src/*.java
```

## Run with explicit filenames

```bash
java -cp src WordCounter stopwords.txt text.txt
```

## If no filenames are provided

```bash
java -cp src WordCounter
```

## Bugs

// Removed noisy debug output
// System.out.println("Could not find item");
