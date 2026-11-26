# Triangle Program – Test Case Document
**Course:** Software Testing Methodologies  
**Assignment:** Lab Worksheet 1  
**Program Under Test:** Triangle.java  

---

## Test Case Design Methodology

Two techniques applied:
1. **Equivalence Partitioning (EP)** – groups inputs into classes where the program behaves identically
2. **Boundary Value Analysis (BVA)** – tests at the edges of each equivalence class

---

## Equivalence Classes

| Class ID | Condition | Type |
|----------|-----------|------|
| EC1 | All three sides equal (a=b=c), valid triangle | Valid – Equilateral |
| EC2 | Exactly two sides equal, valid triangle | Valid – Isosceles |
| EC3 | All sides different, valid triangle | Valid – Scalene |
| EC4 | Sum of two sides = third side (degenerate) | Invalid |
| EC5 | Sum of two sides < third side | Invalid |
| EC6 | Any side ≤ 0 | Invalid |

---

## Test Case Table

| TC ID | Description | Input (a, b, c) | Expected Output | Actual Output | Pass/Fail | EC / BVA |
|-------|-------------|-----------------|-----------------|---------------|-----------|----------|
| TC01 | Standard equilateral | 3, 3, 3 | Equilateral Triangle | Equilateral Triangle | Pass | EC1 |
| TC02 | Equilateral minimum sides | 1, 1, 1 | Equilateral Triangle | Equilateral Triangle | Pass | EC1 / BVA |
| TC03 | Equilateral large sides | 1000, 1000, 1000 | Equilateral Triangle | Equilateral Triangle | Pass | EC1 / BVA |
| TC04 | Isosceles – a=b | 5, 5, 8 | Isosceles Triangle | Isosceles Triangle | Pass | EC2 |
| TC05 | Isosceles – b=c | 8, 5, 5 | Isosceles Triangle | Isosceles Triangle | Pass | EC2 |
| TC06 | Isosceles – a=c | 5, 8, 5 | Isosceles Triangle | Isosceles Triangle | Pass | EC2 |
| TC07 | Isosceles small sides | 2, 2, 3 | Isosceles Triangle | Isosceles Triangle | Pass | EC2 |
| TC08 | Isosceles large difference | 10, 10, 1 | Isosceles Triangle | Isosceles Triangle | Pass | EC2 |
| TC09 | Isosceles near-right | 5, 5, 7 | Isosceles Triangle | Isosceles Triangle | Pass | EC2 |
| TC10 | Scalene basic | 3, 4, 5 | Scalene Triangle | Scalene Triangle | Pass | EC3 |
| TC11 | Scalene all different | 5, 7, 9 | Scalene Triangle | Scalene Triangle | Pass | EC3 |
| TC12 | Scalene right-angled 3-4-5 | 3, 4, 5 | Scalene Triangle | Scalene Triangle | Pass | EC3 |
| TC13 | Scalene right-angled 5-12-13 | 5, 12, 13 | Scalene Triangle | Scalene Triangle | Pass | EC3 |
| TC14 | Scalene large sides | 100, 150, 200 | Scalene Triangle | Scalene Triangle | Pass | EC3 |
| TC15 | Invalid – a+b=c (degenerate) | 1, 2, 3 | Invalid Triangle | Invalid Triangle | Pass | EC4 / BVA |
| TC16 | Invalid – a+b<c | 1, 2, 4 | Invalid Triangle | Invalid Triangle | Pass | EC5 |
| TC17 | Invalid – b+c=a | 3, 1, 2 | Invalid Triangle | Invalid Triangle | Pass | EC4 / BVA |
| TC18 | Invalid – a+c=b | 2, 3, 1 | Invalid Triangle | Invalid Triangle | Pass | EC4 / BVA |
| TC19 | Invalid – sum barely fails | 1, 1, 3 | Invalid Triangle | Invalid Triangle | Pass | EC5 / BVA |
| TC20 | Invalid – very large third side | 2, 3, 100 | Invalid Triangle | Invalid Triangle | Pass | EC5 |
| TC21 | Invalid – 5,1,1 fails inequality | 5, 1, 1 | Invalid Triangle | Invalid Triangle | Pass | EC5 |
| TC22 | Invalid – side a = 0 | 0, 3, 4 | Invalid Triangle | Invalid Triangle | Pass | EC6 / BVA |
| TC23 | Invalid – side b = 0 | 3, 0, 4 | Invalid Triangle | Invalid Triangle | Pass | EC6 / BVA |
| TC24 | Invalid – side c = 0 | 3, 4, 0 | Invalid Triangle | Invalid Triangle | Pass | EC6 / BVA |
| TC25 | Invalid – side a negative | -1, 3, 4 | Invalid Triangle | Invalid Triangle | Pass | EC6 |
| TC26 | Invalid – side b negative | 3, -1, 4 | Invalid Triangle | Invalid Triangle | Pass | EC6 |
| TC27 | Invalid – side c negative | 3, 4, -1 | Invalid Triangle | Invalid Triangle | Pass | EC6 |
| TC28 | Invalid – all negative | -3, -4, -5 | Invalid Triangle | Invalid Triangle | Pass | EC6 |
| TC29 | Invalid – all zero | 0, 0, 0 | Invalid Triangle | Invalid Triangle | Pass | EC6 / BVA |

---

## Summary

| Triangle Type | Test Cases | Result |
|---------------|-----------|--------|
| Equilateral | TC01–TC03 | All Pass |
| Isosceles | TC04–TC09 | All Pass |
| Scalene | TC10–TC14 | All Pass |
| Invalid (inequality) | TC15–TC21 | All Pass |
| Invalid (non-positive) | TC22–TC29 | All Pass |
| **Total** | **29** | **29 Pass, 0 Fail** |
