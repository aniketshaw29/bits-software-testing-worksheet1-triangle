# BITS Pilani WILP – Software Testing Methodologies
## Lab Worksheet 1: Triangle Classification Program

**Course:** Software Testing Methodologies (Lab Sheet2-M1)  
**Worksheet:** 1  
**Marks:** 5  

---

## Overview

This repository contains the complete solution for Lab Worksheet 1, which covers test case generation and execution for the classic Triangle classification problem.

---

## Repository Structure

```
├── src/
│   └── Triangle.java          # Main Triangle classification program
├── test/
│   └── TriangleTest.java      # JUnit test cases (29 test cases)
├── TestCases.md               # Test case table (EP + BVA methodology)
└── README.md
```

---

## Triangle Classification Logic

The program classifies a triangle given three integer side lengths:

| Output | Condition |
|--------|-----------|
| `Equilateral Triangle` | All three sides equal |
| `Isosceles Triangle` | Exactly two sides equal |
| `Scalene Triangle` | All three sides different |
| `Invalid Triangle` | Any side ≤ 0, or triangle inequality violated |

---

## Test Case Design

29 test cases designed using:
- **Equivalence Partitioning (EP):** 6 equivalence classes (Equilateral, Isosceles, Scalene, Degenerate, Inequality-fail, Non-positive)
- **Boundary Value Analysis (BVA):** boundary inputs at a+b=c, side=0, side=1, etc.

See [TestCases.md](TestCases.md) for the full test case table.

---

## Running in Eclipse (Task 3)

1. Create a new Java Project in Eclipse
2. Add `src/Triangle.java` to the `src` folder
3. Add JUnit 4 library: Right-click project → Build Path → Add Libraries → JUnit
4. Add `test/TriangleTest.java` to the project
5. Right-click `TriangleTest.java` → Run As → JUnit Test

---

## Running Manually (compile & run)

```bash
# Compile
javac src/Triangle.java

# Run interactively
java -cp src Triangle

# Compile tests (requires junit-4.x.jar in classpath)
javac -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar test/TriangleTest.java src/Triangle.java -d out/

# Run tests
java -cp out:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore TriangleTest
```

---

*All 29 JUnit tests pass. Verified with JUnit 4.13.2 on JDK 21.*
