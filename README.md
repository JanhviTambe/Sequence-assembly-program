# DNA Sequence Assembly Program (Java)

## Overview
This project implements a simple DNA sequence assembly program using Java. 
The program accepts 3–5 user-defined DNA sequences as input, detects overlapping regions between them, and merges them step by step to produce a final assembled sequence.

This project demonstrates fundamental concepts of sequence assembly and string-based algorithm implementation in bioinformatics.

---

## Bioinformatics Background
Sequence assembly is an important process in genomics where short DNA fragments are combined to reconstruct the original sequence. In real sequencing experiments, DNA is broken into smaller fragments that must be computationally assembled.

This program demonstrates a simplified approach inspired by the **Overlap–Layout–Consensus (OLC)** assembly strategy used in genome assembly algorithms.

The program detects overlaps between the end of one sequence and the beginning of another and merges sequences iteratively based on the maximum overlap.

---

## Features
- Accepts **3–5 DNA sequences** as user input
- Detects overlapping regions between sequences
- Uses a **greedy algorithm** to assemble sequences
- Removes redundant sequences
- Generates a **final assembled sequence**
- Displays a **visual alignment of sequence fragments**

---

## Technologies Used
- Java
- String manipulation methods (`substring`, `equals`, `contains`, `indexOf`)
- Greedy algorithm approach

---

## Algorithm Workflow
1. Accept multiple DNA sequences from the user.
2. Compare each sequence with every other sequence to detect overlaps.
3. Identify the pair of sequences with the **maximum overlap**.
4. Merge the sequences based on the overlapping region.
5. Repeat the process until only **one final sequence** remains.
6. Display the assembled sequence and visual alignment of fragments.

---

## How to Run the Program

### Compile the program
```
javac SequenceAssembly.java
```

### Run the program
```
java SequenceAssembly
```

---

## Example Input
```
ATGCG
CGTAA
TAACG
```

---

## Example Output
```
========== FINAL ASSEMBLED SEQUENCE ==========
ATGCGTAACG

Total Length: 10
```

The program merges sequences based on detected overlaps to reconstruct the final sequence.

---

## Applications
This simplified implementation helps demonstrate:

- Basic principles of **DNA sequence assembly**
- Concepts used in **genome assembly algorithms**
- Practical use of **string operations in bioinformatics**
- Algorithmic thinking for biological data analysis

---

