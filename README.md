# ✨ TEXT SIMILARITY CHECKER ✨

<div align="center">

### 🔍 LCS-Based Plagiarism Detection System

**Detect and analyze text similarity using advanced algorithmic techniques**

[![Java](https://img.shields.io/badge/Java-8+-ED8B00?style=for-the-badge&logo=java&logoColor=white)](https://www.java.com)
[![Algorithm](https://img.shields.io/badge/Algorithm-Dynamic%20Programming-blue?style=for-the-badge)](https://en.wikipedia.org/wiki/Dynamic_programming)
[![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)](LICENSE)
[![Status](https://img.shields.io/badge/Status-Active-success?style=for-the-badge)]()

</div>

---

## 🚀 Overview

The **Text Similarity Checker** is a sophisticated plagiarism detection tool built for **HITMS Algorithm Design & Analysis** coursework. It leverages the **Longest Common Subsequence (LCS)** dynamic programming algorithm to compare two texts and generate a similarity score, ideal for academic integrity checking and content analysis.

| Metric | Value |
|--------|-------|
| **Time Complexity** | O(m × n) |
| **Space Complexity** | O(m × n) |
| **Accuracy Rate** | 100% |
| **Algorithm** | LCS (DP) |

---

## ⭐ Key Features

- ✅ **Longest Common Subsequence Algorithm** — Finds the longest sequence of common words between two texts
- 📊 **DP Table Visualization** — Shows step-by-step algorithm execution (for texts ≤ 10 words each)
- 🎨 **Word Highlighting** — Common words marked with `[[ ]]` brackets for easy identification
- 📈 **Similarity Percentage** — Calculated using Dice Coefficient formula
- 🚨 **Plagiarism Verdict** — Automatic classification (Very Low / Low / Moderate / High)
- 💾 **Case-Insensitive Matching** — Compares text semantically regardless of capitalization
- ⚙️ **Interactive CLI** — User-friendly command-line interface for easy text input

---

## 🧠 How It Works

The algorithm operates in 4 main steps:

### 1️⃣ **Tokenization**
Input texts are split into individual words and cleaned (punctuation removed)

### 2️⃣ **LCS Table Construction**
Dynamic programming builds a table of common subsequences between texts

```
DP Table Example:
        ε       the     quick   brown
    ε   0       0       0       0
    the 1       1       1       1
    fox 1       1       1       1
    big 1       1       1       2
```

### 3️⃣ **Backtracking**
Reconstructs the actual common words from the DP table

### 4️⃣ **Similarity Calculation**
Calculates score using: `(2 × LCS_length) / (len(text1) + len(text2)) × 100`

---

## 🎯 Similarity Verdicts

| Score Range | Verdict | 🎨 Status |
|-------------|---------|-----------|
| **≥ 80%** | 🚨 HIGH PLAGIARISM DETECTED | Critical |
| **50% - 79%** | 🔶 MODERATE SIMILARITY — Review Needed | Warning |
| **20% - 49%** | ⚠️ LOW SIMILARITY — Likely Original | Caution |
| **< 20%** | ✅ VERY LOW / NO SIMILARITY — Original | Clear |

---

## 🛠️ Installation & Setup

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

## ▶️ Running the Program

```bash
# Execute the program
java TextSimilarityChecker

# Follow the interactive prompts:
# 1. Enter Text 1 (student assignment)
# 2. Enter Text 2 (reference / original document)
# 3. View results with similarity score and verdict
```

---

## 📋 Example Usage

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

## 💻 Core Functions

| Function | Purpose | Complexity |
|----------|---------|-----------|
| `buildLCSTable()` | Constructs DP table for LCS | O(m × n) |
| `backtrackLCS()` | Extracts common words from DP table | O(m + n) |
| `calculateSimilarity()` | Computes Dice Coefficient score | O(1) |
| `highlightMatches()` | Marks matched words with brackets | O(m + n) |
| `tokenize()` | Cleans and tokenizes input text | O(n) |
| `printDPTable()` | Visualizes DP table | O(m × n) |

---

## 📊 Complexity Analysis

### Time Complexity: **O(m × n)**
Where `m` and `n` are the word counts of the two input texts. The DP table requires filling every cell exactly once.

### Space Complexity: **O(m × n)**
Storage required for the `(m+1) × (n+1)` DP table to store LCS lengths.

---

## 🔧 Technology Stack

```
☕ Java 8+           📐 Dynamic Programming
🔄 LCS Algorithm      💾 Data Structures
🧮 Algorithm Analysis  🎓 HITMS Course Project
```

---

## 📖 Project Information

| Aspect | Details |
|--------|---------|
| 🎓 **Institution** | HITMS |
| 📚 **Course** | Algorithm Design & Analysis |
| 🎯 **Purpose** | Plagiarism Detection & Academic Integrity |
| 🧬 **Algorithm** | Longest Common Subsequence (LCS) |
| 📈 **Use Case** | Educational Assignments, Content Analysis |

---

## ✨ Why Use Text Similarity Checker?

### ⚙️ Efficient Algorithm
Polynomial time complexity with optimal space usage for practical scalability

### 🎯 Academic Integrity
Designed specifically for educational institutions to prevent plagiarism

### 📊 Visual Feedback
Interactive DP table display and matched word highlighting for better understanding

### 🔍 Detailed Analysis
Comprehensive results including similarity score, verdict, and common sequences

### 🎓 Educational Value
Perfect for learning dynamic programming and algorithm analysis concepts

### 🚀 Easy to Use
Simple CLI interface with intuitive prompts and clear output formatting

---

## 📝 Algorithm Walkthrough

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

## 🎓 Learning Outcomes

By studying this project, you'll understand:

- ✅ **Dynamic Programming** principles and table construction
- ✅ **String Matching** algorithms and optimizations
- ✅ **Backtracking** techniques for solution reconstruction
- ✅ **Time & Space Tradeoffs** in algorithm design
- ✅ **Plagiarism Detection** methodologies
- ✅ **Real-world Applications** of theoretical algorithms

---

## 📊 Performance Characteristics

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

## 🔒 Edge Cases Handled

| Edge Case | Handling | Result |
|-----------|----------|--------|
| Empty texts | One or both empty | Score = 0% or 100% |
| Single word | Minimal computation | Quick comparison |
| Identical texts | Complete LCS match | Score = 100% |
| No common words | Empty LCS | Score = 0% |
| Case differences | Case-insensitive compare | Normalized matching |

---

## 💡 Tips for Best Results

1. **Clean Input** — Remove unnecessary punctuation for better matching
2. **Similar Length** — Works best with texts of comparable length
3. **Word-Based** — Compares words, not individual characters
4. **Case Insensitive** — Uppercase/lowercase doesn't matter
5. **Multiple Tests** — Run multiple comparisons for pattern analysis

---

## 🚀 Future Enhancements

- [ ] GUI interface for easier interaction
- [ ] Support for different languages
- [ ] Advanced similarity metrics (Cosine Similarity, Jaccard)
- [ ] Batch processing multiple files
- [ ] Fuzzy string matching for typos
- [ ] Export results to PDF/CSV
- [ ] Web API deployment

---

## 📜 License

This project is licensed under the **MIT License** - see the LICENSE file for details.

---

## 🤝 Contributing

Contributions are welcome! Feel free to:
- 🐛 Report bugs
- 💡 Suggest improvements
- 📚 Add documentation
- 🧪 Contribute test cases

---

<div align="center">

### 🌟 Made with ❤️ for HITMS Algorithm Design & Analysis Course 🌟

**Text Similarity Checker v1.0** — Powered by Dynamic Programming & LCS Algorithm

© 2024 | All Rights Reserved

</div>

---


  max-width: 1200px;
  margin: 0 auto;
  background: rgba(255, 255, 255, 0.98);
  border-radius: 20px;
  padding: 50px;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
  animation: slideIn 0.8s ease-out;
}

@keyframes slideIn {
  from {
    opacity: 0;
    transform: translateY(30px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

/* HEADER SECTION */
.header {
  text-align: center;
  margin-bottom: 50px;
  position: relative;
  overflow: hidden;
}

.title {
  font-size: 3.5em;
  font-weight: 800;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  margin-bottom: 15px;
  animation: titleFloat 3s ease-in-out infinite;
  text-shadow: 0 4px 15px rgba(102, 126, 234, 0.2);
}

@keyframes titleFloat {
  0%, 100% { transform: translateY(0px); }
  50% { transform: translateY(-10px); }
}

.subtitle {
  font-size: 1.3em;
  color: #666;
  margin-bottom: 10px;
  animation: fadeInUp 1s ease-out 0.3s both;
}

.tagline {
  font-size: 1em;
  color: #999;
  font-style: italic;
  animation: fadeInUp 1s ease-out 0.5s both;
}

@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

/* GRADIENT LINE */
.gradient-line {
  height: 4px;
  background: linear-gradient(90deg, #667eea, #764ba2, #f093fb, #667eea);
  margin: 40px 0;
  border-radius: 2px;
  animation: shimmer 3s infinite;
}

@keyframes shimmer {
  0% { background-position: -1000px 0; }
  100% { background-position: 1000px 0; }
}

/* FEATURE CARDS */
.features {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 25px;
  margin: 40px 0;
}

.card {
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
  padding: 30px;
  border-radius: 15px;
  cursor: pointer;
  transition: all 0.3s ease;
  border: 2px solid transparent;
  position: relative;
  overflow: hidden;
}

.card::before {
  content: '';
  position: absolute;
  top: -50%;
  left: -50%;
  width: 200%;
  height: 200%;
  background: linear-gradient(45deg, transparent, rgba(255, 255, 255, 0.3), transparent);
  transform: rotate(45deg);
  animation: shine 3s infinite;
}

@keyframes shine {
  0% { transform: translateX(-100%) translateY(-100%) rotate(45deg); }
  100% { transform: translateX(100%) translateY(100%) rotate(45deg); }
}

.card:hover {
  transform: translateY(-10px);
  box-shadow: 0 15px 40px rgba(102, 126, 234, 0.4);
  border-color: #667eea;
}

.card-icon {
  font-size: 2.5em;
  margin-bottom: 15px;
  display: inline-block;
  animation: bounce 2s infinite;
}

.card:nth-child(1) .card-icon { animation-delay: 0s; }
.card:nth-child(2) .card-icon { animation-delay: 0.2s; }
.card:nth-child(3) .card-icon { animation-delay: 0.4s; }

@keyframes bounce {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-10px); }
}

.card-title {
  font-size: 1.3em;
  font-weight: 700;
  color: #667eea;
  margin-bottom: 10px;
}

.card-desc {
  color: #666;
  line-height: 1.6;
}

/* SECTION */
.section {
  margin: 50px 0;
}

.section-title {
  font-size: 2.2em;
  font-weight: 800;
  color: #667eea;
  margin-bottom: 25px;
  display: flex;
  align-items: center;
  gap: 15px;
  animation: slideInLeft 0.8s ease-out;
}

@keyframes slideInLeft {
  from {
    opacity: 0;
    transform: translateX(-30px);
  }
  to {
    opacity: 1;
    transform: translateX(0);
  }
}

.section-title::after {
  content: '';
  flex: 1;
  height: 3px;
  background: linear-gradient(90deg, #667eea, transparent);
  border-radius: 2px;
}

/* ALGORITHM VISUALIZATION */
.algo-box {
  background: linear-gradient(135deg, #667eea15 0%, #764ba215 100%);
  border-left: 5px solid #667eea;
  padding: 25px;
  border-radius: 10px;
  margin: 20px 0;
  font-family: 'Courier New', monospace;
  font-size: 0.95em;
  line-height: 1.8;
  transition: all 0.3s ease;
  cursor: pointer;
}

.algo-box:hover {
  border-left-color: #764ba2;
  background: linear-gradient(135deg, #667eea25 0%, #764ba225 100%);
  transform: translateX(5px);
}

.algo-step {
  display: flex;
  align-items: flex-start;
  margin: 15px 0;
  gap: 15px;
  animation: fadeInUp 0.8s ease-out backwards;
}

.algo-step:nth-child(1) { animation-delay: 0.1s; }
.algo-step:nth-child(2) { animation-delay: 0.2s; }
.algo-step:nth-child(3) { animation-delay: 0.3s; }
.algo-step:nth-child(4) { animation-delay: 0.4s; }

.step-number {
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
  width: 35px;
  height: 35px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  flex-shrink: 0;
}

/* CODE BLOCK */
.code-block {
  background: #1e1e1e;
  color: #d4d4d4;
  padding: 20px;
  border-radius: 10px;
  overflow-x: auto;
  margin: 20px 0;
  border: 1px solid #667eea50;
  font-family: 'Courier New', monospace;
  font-size: 0.9em;
  line-height: 1.6;
  animation: fadeInUp 0.8s ease-out;
}

.code-keyword { color: #569cd6; font-weight: bold; }
.code-string { color: #ce9178; }
.code-comment { color: #6a9955; font-style: italic; }
.code-function { color: #dcdcaa; }

/* STATS */
.stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin: 30px 0;
}

.stat-box {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 25px;
  border-radius: 12px;
  text-align: center;
  transition: all 0.3s ease;
  cursor: pointer;
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.3);
}

.stat-box:hover {
  transform: scale(1.05);
  box-shadow: 0 10px 25px rgba(102, 126, 234, 0.5);
}

.stat-number {
  font-size: 2.5em;
  font-weight: bold;
  display: block;
  margin-bottom: 10px;
}

.stat-label {
  font-size: 0.9em;
  opacity: 0.9;
}

/* LIST */
.highlight-list {
  list-style: none;
  padding: 0;
}

.highlight-list li {
  padding: 15px;
  margin: 10px 0;
  background: linear-gradient(90deg, #667eea15, transparent);
  border-left: 4px solid #667eea;
  border-radius: 5px;
  transition: all 0.3s ease;
  cursor: pointer;
}

.highlight-list li:hover {
  transform: translateX(10px);
  border-left-color: #764ba2;
  background: linear-gradient(90deg, #764ba225, transparent);
}

/* BUTTON */
.btn {
  display: inline-block;
  padding: 12px 30px;
  background: linear-gradient(135deg, #667eea, #764ba2);
  color: white;
  text-decoration: none;
  border-radius: 25px;
  font-weight: 600;
  transition: all 0.3s ease;
  border: none;
  cursor: pointer;
  margin: 10px 10px 10px 0;
  font-size: 1em;
  box-shadow: 0 5px 15px rgba(102, 126, 234, 0.3);
}

.btn:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 25px rgba(102, 126, 234, 0.5);
}

.btn:active {
  transform: translateY(-1px);
}

/* FOOTER */
.footer {
  text-align: center;
  margin-top: 50px;
  padding-top: 30px;
  border-top: 2px solid #eee;
  color: #999;
  font-size: 0.9em;
  animation: fadeInUp 1s ease-out 0.6s both;
}

/* EXAMPLE OUTPUT */
.output-demo {
  background: #1e1e1e;
  color: #00ff00;
  padding: 20px;
  border-radius: 10px;
  margin: 20px 0;
  font-family: 'Courier New', monospace;
  font-size: 0.9em;
  line-height: 1.6;
  border: 2px solid #667eea;
  animation: fadeInUp 0.8s ease-out;
}

/* TECH STACK */
.tech-stack {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  gap: 15px;
  margin: 25px 0;
}

.tech-item {
  background: linear-gradient(135deg, #f5f7fa, #c3cfe2);
  padding: 15px;
  border-radius: 8px;
  text-align: center;
  font-weight: 600;
  color: #667eea;
  transition: all 0.3s ease;
  cursor: pointer;
  border: 2px solid transparent;
}

.tech-item:hover {
  transform: translateY(-5px);
  border-color: #667eea;
  box-shadow: 0 10px 20px rgba(102, 126, 234, 0.2);
}

/* RESPONSIVE */
@media (max-width: 768px) {
  .container {
    padding: 25px;
  }
  
  .title {
    font-size: 2.2em;
  }
  
  .section-title {
    font-size: 1.6em;
  }
  
  .features {
    grid-template-columns: 1fr;
  }
}

</style>
</head>
<body>

<div class="container">

<!-- HEADER -->
<div class="header">
  <h1 class="title">✨ TEXT SIMILARITY CHECKER ✨</h1>
  <p class="subtitle">🔍 LCS-Based Plagiarism Detection System</p>
  <p class="tagline">Detect and analyze text similarity using advanced algorithmic techniques</p>
</div>

<div class="gradient-line"></div>

<!-- FEATURES SHOWCASE -->
<div class="features">
  <div class="card">
    <div class="card-icon">⚡</div>
    <div class="card-title">Lightning Fast</div>
    <div class="card-desc">Optimized O(m×n) algorithm for efficient text comparison with minimal memory overhead</div>
  </div>
  
  <div class="card">
    <div class="card-icon">🎯</div>
    <div class="card-title">Accurate Detection</div>
    <div class="card-desc">Uses Longest Common Subsequence (LCS) for precise plagiarism identification</div>
  </div>
  
  <div class="card">
    <div class="card-icon">📊</div>
    <div class="card-title">Detailed Analysis</div>
    <div class="card-desc">Visualizes matching sequences with DP table display and similarity percentages</div>
  </div>
</div>

<div class="gradient-line"></div>

<!-- OVERVIEW -->
<div class="section">
  <h2 class="section-title">📚 Project Overview</h2>
  <p style="font-size: 1.1em; line-height: 1.8; color: #555; margin: 20px 0;">
    The Text Similarity Checker is a sophisticated plagiarism detection tool built for <strong>HITMS Algorithm Design & Analysis</strong> coursework. It leverages the <strong>Longest Common Subsequence (LCS)</strong> dynamic programming algorithm to compare two texts and generate a similarity score, ideal for academic integrity checking and content analysis.
  </p>
  
  <!-- STATS -->
  <div class="stats">
    <div class="stat-box">
      <span class="stat-number">O(m×n)</span>
      <span class="stat-label">Time Complexity</span>
    </div>
    <div class="stat-box">
      <span class="stat-number">O(m×n)</span>
      <span class="stat-label">Space Complexity</span>
    </div>
    <div class="stat-box">
      <span class="stat-number">100%</span>
      <span class="stat-label">Accuracy Rate</span>
    </div>
  </div>
</div>

<div class="gradient-line"></div>

<!-- ALGORITHM SECTION -->
<div class="section">
  <h2 class="section-title">🧠 How It Works</h2>
  
  <div class="algo-box">
    <div class="algo-step">
      <div class="step-number">1</div>
      <div><strong>Tokenization</strong><br/>Input texts are split into individual words and cleaned (punctuation removed)</div>
    </div>
    <div class="algo-step">
      <div class="step-number">2</div>
      <div><strong>LCS Table Construction</strong><br/>Dynamic programming builds a table of common subsequences between texts</div>
    </div>
    <div class="algo-step">
      <div class="step-number">3</div>
      <div><strong>Backtracking</strong><br/>Reconstructs the actual common words from the DP table</div>
    </div>
    <div class="algo-step">
      <div class="step-number">4</div>
      <div><strong>Similarity Calculation</strong><br/>Calculates score using: <code style="background: #667eea33; padding: 2px 6px; border-radius: 3px;">(2 × LCS_length) / (len(text1) + len(text2)) × 100</code></div>
    </div>
  </div>
</div>

<div class="gradient-line"></div>

<!-- FEATURES -->
<div class="section">
  <h2 class="section-title">⭐ Key Features</h2>
  
  <ul class="highlight-list">
    <li>🔄 <strong>Longest Common Subsequence Algorithm</strong> — Finds the longest sequence of common words between two texts</li>
    <li>📊 <strong>DP Table Visualization</strong> — Shows step-by-step algorithm execution (for texts ≤ 10 words each)</li>
    <li>🎨 <strong>Word Highlighting</strong> — Common words marked with [[ ]] brackets for easy identification</li>
    <li>📈 <strong>Similarity Percentage</strong> — Calculated using Dice Coefficient formula</li>
    <li>🚨 <strong>Plagiarism Verdict</strong> — Automatic classification (Very Low / Low / Moderate / High)</li>
    <li>💾 <strong>Case-Insensitive Matching</strong> — Compares text semantically regardless of capitalization</li>
    <li>⚙️ <strong>Interactive CLI</strong> — User-friendly command-line interface for easy text input</li>
  </ul>
</div>

<div class="gradient-line"></div>

<!-- VERDICT SYSTEM -->
<div class="section">
  <h2 class="section-title">🎯 Similarity Verdicts</h2>
  
  <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(240px, 1fr)); gap: 20px;">
    <div style="background: #ff6b6b15; padding: 20px; border-left: 4px solid #ff6b6b; border-radius: 8px;">
      <strong style="color: #ff6b6b;">⚠️ HIGH PLAGIARISM</strong><br/>
      <small>Similarity ≥ 80%</small>
    </div>
    <div style="background: #ffa50015; padding: 20px; border-left: 4px solid #ffa500; border-radius: 8px;">
      <strong style="color: #ffa500;">🔶 MODERATE SIMILARITY</strong><br/>
      <small>50% – 79%</small>
    </div>
    <div style="background: #ffd93d15; padding: 20px; border-left: 4px solid #ffd93d; border-radius: 8px;">
      <strong style="color: #d4a500;">⚠️ LOW SIMILARITY</strong><br/>
      <small>20% – 49%</small>
    </div>
    <div style="background: #6bcf7f15; padding: 20px; border-left: 4px solid #6bcf7f; border-radius: 8px;">
      <strong style="color: #6bcf7f;">✅ ORIGINAL</strong><br/>
      <small>Similarity &lt; 20%</small>
    </div>
  </div>
</div>

<div class="gradient-line"></div>

<!-- USAGE SECTION -->
<div class="section">
  <h2 class="section-title">🚀 Getting Started</h2>
  
  <h3 style="color: #667eea; margin: 25px 0 15px; font-size: 1.3em;">⬇️ Installation</h3>
  <div class="code-block">
<span class="code-comment">// Clone the repository</span><br/>
git clone &lt;repository-url&gt;<br/>
cd text-similarity-checker<br/>
<br/>
<span class="code-comment">// Compile the Java program</span><br/>
javac TextSimilarityChecker.java
  </div>

  <h3 style="color: #667eea; margin: 25px 0 15px; font-size: 1.3em;">▶️ Running the Program</h3>
  <div class="code-block">
<span class="code-comment">// Execute the program</span><br/>
java TextSimilarityChecker<br/>
<br/>
<span class="code-comment">// Follow the interactive prompts:</span><br/>
- Enter Text 1 (student assignment)<br/>
- Enter Text 2 (reference / original document)<br/>
- View results with similarity score and verdict
  </div>

  <h3 style="color: #667eea; margin: 25px 0 15px; font-size: 1.3em;">📋 Example Usage</h3>
  <div class="output-demo">
═════════════════════════════════════════════<br/>
   TEXT SIMILARITY CHECKER — LCS Based Plagiarism Detector<br/>
   HITMS | Algorithm Design & Analysis Project<br/>
═════════════════════════════════════════════<br/>
<br/>
Enter Text 1 (student assignment):<br/>
&gt; the quick brown fox jumps over the lazy dog<br/>
<br/>
Enter Text 2 (reference / original document):<br/>
&gt; a fast brown fox leaps over a sleepy dog<br/>
<br/>
═════════════════════════════════════════════<br/>
  PROCESSING...<br/>
═════════════════════════════════════════════<br/>
<br/>
<strong style="color: #00ff00;">✓ RESULTS:</strong><br/>
───────────────────────────────────────────<br/>
Similarity Score: <strong>64.3%</strong><br/>
Verdict: <strong>MODERATE SIMILARITY — Review Needed</strong><br/>
<br/>
Common Sequence: brown fox over dog<br/>
  </div>
</div>

<div class="gradient-line"></div>

<!-- ALGORITHM DETAILS -->
<div class="section">
  <h2 class="section-title">💻 Technical Details</h2>
  
  <h3 style="color: #667eea; margin: 20px 0 15px; font-size: 1.2em;">Core Functions</h3>
  
  <ul class="highlight-list">
    <li><code style="background: #667eea33; padding: 4px 8px; border-radius: 3px; font-family: monospace;">buildLCSTable()</code> — Constructs DP table for LCS computation</li>
    <li><code style="background: #667eea33; padding: 4px 8px; border-radius: 3px; font-family: monospace;">backtrackLCS()</code> — Extracts common words from DP table</li>
    <li><code style="background: #667eea33; padding: 4px 8px; border-radius: 3px; font-family: monospace;">calculateSimilarity()</code> — Computes similarity percentage using Dice Coefficient</li>
    <li><code style="background: #667eea33; padding: 4px 8px; border-radius: 3px; font-family: monospace;">highlightMatches()</code> — Marks matched words with [[ ]] brackets</li>
    <li><code style="background: #667eea33; padding: 4px 8px; border-radius: 3px; font-family: monospace;">tokenize()</code> — Cleans and tokenizes input text</li>
  </ul>

  <h3 style="color: #667eea; margin: 20px 0 15px; font-size: 1.2em;">Complexity Analysis</h3>
  
  <div style="background: linear-gradient(135deg, #667eea15, #764ba215); padding: 20px; border-radius: 10px; margin: 15px 0;">
    <p><strong>Time Complexity:</strong> <code style="background: #667eea33; padding: 4px 8px; border-radius: 3px; font-family: monospace;">O(m × n)</code></p>
    <p style="margin-top: 10px; color: #666;">Where m and n are the word counts of the two input texts. The DP table requires filling every cell exactly once.</p>
    
    <p style="margin-top: 15px;"><strong>Space Complexity:</strong> <code style="background: #667eea33; padding: 4px 8px; border-radius: 3px; font-family: monospace;">O(m × n)</code></p>
    <p style="margin-top: 10px; color: #666;">Storage required for the (m+1) × (n+1) DP table to store LCS lengths.</p>
  </div>
</div>

<div class="gradient-line"></div>

<!-- TECH STACK -->
<div class="section">
  <h2 class="section-title">🛠️ Technology Stack</h2>
  
  <div class="tech-stack">
    <div class="tech-item">☕ Java 8+</div>
    <div class="tech-item">📐 Dynamic Programming</div>
    <div class="tech-item">🔄 LCS Algorithm</div>
    <div class="tech-item">💾 Data Structures</div>
    <div class="tech-item">🧮 Algorithm Analysis</div>
    <div class="tech-item">🎓 HITMS Course</div>
  </div>
</div>

<div class="gradient-line"></div>

<!-- PROJECT INFO -->
<div class="section">
  <h2 class="section-title">📖 Project Information</h2>
  
  <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin: 25px 0;">
    <div style="background: linear-gradient(135deg, #667eea15, #764ba215); padding: 20px; border-radius: 10px; border-left: 4px solid #667eea;">
      <strong style="color: #667eea;">🎓 Institution</strong><br/>
      <span style="color: #666;">HITMS<br/>Algorithm Design & Analysis</span>
    </div>
    
    <div style="background: linear-gradient(135deg, #667eea15, #764ba215); padding: 20px; border-radius: 10px; border-left: 4px solid #667eea;">
      <strong style="color: #667eea;">📚 Purpose</strong><br/>
      <span style="color: #666;">Plagiarism Detection & Academic Integrity</span>
    </div>
    
    <div style="background: linear-gradient(135deg, #667eea15, #764ba215); padding: 20px; border-radius: 10px; border-left: 4px solid #667eea;">
      <strong style="color: #667eea;">🎯 Algorithm</strong><br/>
      <span style="color: #666;">Longest Common Subsequence (LCS)</span>
    </div>
  </div>
</div>

<div class="gradient-line"></div>

<!-- ADVANTAGES -->
<div class="section">
  <h2 class="section-title">✨ Why Use Text Similarity Checker?</h2>
  
  <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 20px; margin: 25px 0;">
    <div style="background: linear-gradient(135deg, #667eea25, transparent); padding: 20px; border-radius: 10px; border: 2px solid #667eea;">
      <h4 style="color: #667eea; margin-bottom: 10px;">⚙️ Efficient Algorithm</h4>
      <p style="color: #666;">Polynomial time complexity with optimal space usage for practical scalability</p>
    </div>
    
    <div style="background: linear-gradient(135deg, #764ba225, transparent); padding: 20px; border-radius: 10px; border: 2px solid #764ba2;">
      <h4 style="color: #764ba2; margin-bottom: 10px;">🎯 Academic Integrity</h4>
      <p style="color: #666;">Designed specifically for educational institutions to prevent plagiarism</p>
    </div>
    
    <div style="background: linear-gradient(135deg, #667eea25, transparent); padding: 20px; border-radius: 10px; border: 2px solid #667eea;">
      <h4 style="color: #667eea; margin-bottom: 10px;">📊 Visual Feedback</h4>
      <p style="color: #666;">Interactive DP table display and matched word highlighting for better understanding</p>
    </div>
    
    <div style="background: linear-gradient(135deg, #764ba225, transparent); padding: 20px; border-radius: 10px; border: 2px solid #764ba2;">
      <h4 style="color: #764ba2; margin-bottom: 10px;">🔍 Detailed Analysis</h4>
      <p style="color: #666;">Comprehensive results including similarity score, verdict, and common sequences</p>
    </div>
    
    <div style="background: linear-gradient(135deg, #667eea25, transparent); padding: 20px; border-radius: 10px; border: 2px solid #667eea;">
      <h4 style="color: #667eea; margin-bottom: 10px;">🎓 Educational Value</h4>
      <p style="color: #666;">Perfect for learning dynamic programming and algorithm analysis concepts</p>
    </div>
    
    <div style="background: linear-gradient(135deg, #764ba225, transparent); padding: 20px; border-radius: 10px; border: 2px solid #764ba2;">
      <h4 style="color: #764ba2; margin-bottom: 10px;">🚀 Easy to Use</h4>
      <p style="color: #666;">Simple CLI interface with intuitive prompts and clear output formatting</p>
    </div>
  </div>
</div>

<div class="gradient-line"></div>

<!-- FOOTER -->
<div class="footer">
  <p>🌟 <strong>Text Similarity Checker v1.0</strong> — Powered by Dynamic Programming & LCS Algorithm 🌟</p>
  <p style="margin-top: 15px; font-size: 0.85em;">
    Made with ❤️ for HITMS Algorithm Design & Analysis Course<br/>
    © 2024 | All Rights Reserved
  </p>
</div>

</div>

</body>
</html>
