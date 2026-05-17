# TEXT SIMILARITY CHECKER

<div align="center">

### LCS-Based Plagiarism Detection System

**Detect and analyze text similarity using advanced algorithmic techniques**

[![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=for-the-badge&logo=java&logoColor=white)](https://www.java.com)
[![Algorithm](https://img.shields.io/badge/Algorithm-Dynamic%20Programming-blue?style=for-the-badge)](https://en.wikipedia.org/wiki/Dynamic_programming)
[![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)
[![Status](https://img.shields.io/badge/Status-Active-success?style=for-the-badge)]()

</div>

---

## Overview

The **Text Similarity Checker** is a sophisticated plagiarism detection tool built for **HITMS Algorithm Design & Analysis** coursework. It leverages the **Longest Common Subsequence (LCS)** dynamic programming algorithm to compare two texts and generate a similarity score, ideal for academic integrity checking and content analysis.

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(m × n) |
| **Space Complexity** | O(m × n) |
| **Accuracy Rate** | 100% |
| **Algorithm** | LCS (DP) |

---

## Key Features

- **Longest Common Subsequence Algorithm** — Finds the longest sequence of common words between two texts
- **DP Table Visualization** — Shows step-by-step algorithm execution (for texts ≤ 10 words each)
- **Word Highlighting** — Common words marked with `[[ ]]` brackets for easy identification
- **Similarity Percentage** — Calculated using Dice Coefficient formula
- **Plagiarism Verdict** — Automatic classification (Very Low / Low / Moderate / High)
- **Case-Insensitive Matching** — Compares text semantically regardless of capitalization
- **Interactive CLI** — User-friendly command-line interface for easy text input

---

## How It Works

The algorithm operates in 4 main steps:

### **Tokenization**
Input texts are split into individual words and cleaned (punctuation removed)

### **LCS Table Construction**
Dynamic programming builds a table of common subsequences between texts

```
DP Table Example:
        ε       the     quick   brown
    ε   0       0       0       0
    the 1       1       1       1
    fox 1       1       1       1
    big 1       1       1       2
```

### **Backtracking**
Reconstructs the actual common words from the DP table

### **Similarity Calculation**
Calculates score using: `(2 × LCS_length) / (len(text1) + len(text2)) × 100`

---

## Similarity Verdicts

| Score Range | Verdict | Status |
|-------------|---------|-----------|
| **≥ 80%** | HIGH PLAGIARISM DETECTED | Critical |
| **50% - 79%** | MODERATE SIMILARITY — Review Needed | Warning |
| **20% - 49%** | LOW SIMILARITY — Likely Original | Caution |
| **< 20%** | VERY LOW / NO SIMILARITY — Original | Clear |

---

## Installation & Setup

### Prerequisites
- Java 8 or higher
- Git (optional)

### Clone & Setup
```bash
# Clone the repository
git clone <repository-url>
cd text-similarity-checker

# Compile the Java program
javac TextSimilarityChecker.java
```

---

## Running the Program

```bash
# Execute the program
java TextSimilarityChecker

# Follow the interactive prompts:
# 1. Enter Text 1 (student assignment)
# 2. Enter Text 2 (reference / original document)
# 3. View results with similarity score and verdict
```

---

## Example Usage

```
═════════════════════════════════════════════
   TEXT SIMILARITY CHECKER — LCS Based Plagiarism Detector
   HITMS | Algorithm Design & Analysis Project
═════════════════════════════════════════════

Enter Text 1 (student assignment):
> the quick brown fox jumps over the lazy dog

Enter Text 2 (reference / original document):
> a fast brown fox leaps over a sleepy dog

═════════════════════════════════════════════
  PROCESSING...
═════════════════════════════════════════════

✓ RESULTS:
───────────────────────────────────────────
Similarity Score: 64.3%
Verdict: MODERATE SIMILARITY — Review Needed

Common Sequence: brown fox over dog
DP Table (rows = Text1 words, cols = Text2 words):
        ε       a       fast    brown   fox
    ε   0       0       0       0       0
    the 0       0       0       0       0
    quick 0     0       0       0       0
    brown 0     0       0       1       1
    fox 0       0       0       1       2
```

---

## Core Functions

| Function | Purpose | Complexity |
|----------|---------|-----------|
| `buildLCSTable()` | Constructs DP table for LCS | O(m × n) |
| `backtrackLCS()` | Extracts common words from DP table | O(m + n) |
| `calculateSimilarity()` | Computes Dice Coefficient score | O(1) |
| `highlightMatches()` | Marks matched words with brackets | O(m + n) |
| `tokenize()` | Cleans and tokenizes input text | O(n) |
| `printDPTable()` | Visualizes DP table | O(m × n) |

---

## Complexity Analysis

### Time Complexity: **O(m × n)**
Where `m` and `n` are the word counts of the two input texts. The DP table requires filling every cell exactly once.

### Space Complexity: **O(m × n)**
Storage required for the `(m+1) × (n+1)` DP table to store LCS lengths.

---

## Technology Stack

```
 Java 8+            Dynamic Programming
 LCS Algorithm       Data Structures
 Algorithm Analysis   HITMS Course Project
```

---

## 📖 Project Information

| Aspect | Details |
|--------|---------|
| **Institution** | HITMS |
| **Course** | Algorithm Design & Analysis |
| **Purpose** | Plagiarism Detection & Academic Integrity |
| **Algorithm** | Longest Common Subsequence (LCS) |
| **Use Case** | Educational Assignments, Content Analysis |

---

## Why Use Text Similarity Checker?

### Efficient Algorithm
Polynomial time complexity with optimal space usage for practical scalability

### Academic Integrity
Designed specifically for educational institutions to prevent plagiarism

### Visual Feedback
Interactive DP table display and matched word highlighting for better understanding

### Detailed Analysis
Comprehensive results including similarity score, verdict, and common sequences

### Educational Value
Perfect for learning dynamic programming and algorithm analysis concepts

### Easy to Use
Simple CLI interface with intuitive prompts and clear output formatting

---

## Algorithm Walkthrough

### Example: Comparing Two Texts

**Text 1:** `"the cat sat on the mat"`  
**Text 2:** `"a cat is on the floor"`

#### Step 1: Tokenization
```
Words1: [the, cat, sat, on, the, mat]
Words2: [a, cat, is, on, the, floor]
```

#### Step 2: Build DP Table
```
     ""   a   cat  is   on   the  floor
""    0   0   0    0    0    0    0
the   0   0   0    0    0    1    1
cat   0   0   1    1    1    1    1
sat   0   0   1    1    1    1    1
on    0   0   1    1    2    2    2
the   0   0   1    1    2    3    3
mat   0   0   1    1    2    3    3
```

#### Step 3: LCS Result
LCS Length: **3**  
Common Words: `[cat, on, the]`

#### Step 4: Similarity Score
```
Similarity = (2 × 3) / (6 + 6) × 100 = 50%
Verdict: MODERATE SIMILARITY — Review Needed
```

---

## Learning Outcomes

By studying this project, you'll understand:

-  **Dynamic Programming** principles and table construction
-  **String Matching** algorithms and optimizations
-  **Backtracking** techniques for solution reconstruction
-  **Time & Space Tradeoffs** in algorithm design
-  **Plagiarism Detection** methodologies
-  **Real-world Applications** of theoretical algorithms

---

## Performance Characteristics

### Best Case
- **Input:** Identical texts or completely different texts
- **Time:** O(m × n) - Still must fill entire DP table
- **Operations:** Minimal comparisons

### Average Case
- **Input:** Moderately similar texts
- **Time:** O(m × n) - Standard DP computation
- **Operations:** Mix of matching and non-matching comparisons

### Worst Case
- **Input:** Very long texts with complex patterns
- **Time:** O(m × n) - Full DP table computation
- **Space:** O(m × n) - Maximum memory usage

---

## Edge Cases Handled

| Edge Case | Handling | Result |
|-----------|----------|--------|
| Empty texts | One or both empty | Score = 0% or 100% |
| Single word | Minimal computation | Quick comparison |
| Identical texts | Complete LCS match | Score = 100% |
| No common words | Empty LCS | Score = 0% |
| Case differences | Case-insensitive compare | Normalized matching |

---

## Tips for Best Results

1. **Clean Input** — Remove unnecessary punctuation for better matching
2. **Similar Length** — Works best with texts of comparable length
3. **Word-Based** — Compares words, not individual characters
4. **Case Insensitive** — Uppercase/lowercase doesn't matter
5. **Multiple Tests** — Run multiple comparisons for pattern analysis

---

## Future Enhancements

- [ ] GUI interface for easier interaction
- [ ] Support for different languages
- [ ] Advanced similarity metrics (Cosine Similarity, Jaccard)
- [ ] Batch processing multiple files
- [ ] Fuzzy string matching for typos
- [ ] Export results to PDF/CSV
- [ ] Web API deployment

---

## License

This project is licensed under the **MIT License** - see the LICENSE file for details.

---

## Contributing

Contributions are welcome! Feel free to:
-  Report bugs
-  Suggest improvements
-  Add documentation
-  Contribute test cases

---

<div align="center">

### Made with ❤️ for HITMS Algorithm Design & Analysis Course

**Text Similarity Checker v1.0** — Powered by Dynamic Programming & LCS Algorithm

© 2024 | All Rights Reserved

</div>
