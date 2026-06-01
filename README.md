# Pirate Code - Recursive Character Counter

This is a simple Java program for the Programming Fundamental course (Labwork 06, Part A). The program uses recursion to count the number of occurrences of a specific character within a given string.

## Student Information
- **Course**: ES234211 - Programming Fundamental
- **Semester**: Genap, 2025/2026
- **Student ID**: 5026251219
- **Full Name**: Naufal Dzaki Al Thaafah
- **Class**: C

## Description
The program reads input from a text file named `pirateCode.txt`. The first line of the input contains the number of test cases `T`. For each test case, it reads:
1. A word (string)
2. A target character to search for in the word

It then utilizes a recursive method `pirateCode(String kata, char target)` to calculate how many times `target` appears in `kata` and prints the result for each test case.

## Files
- `Main.java`: Contains the main logic and the recursive method for counting characters.
- `pirateCode.txt`: The input file used by the program.

## Example Input (`pirateCode.txt`)
```text
3
banana
a
programming
g
hello
z
```

## Example Output
```text
3
2
0
```

## How to Run
1. Ensure you have Java installed on your system.
2. Compile the Java file:
   ```bash
   javac Main.java
   ```
3. Run the compiled Java program (ensure `pirateCode.txt` is in the same directory/classpath):
   ```bash
   java Main
   ```
