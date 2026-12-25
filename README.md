# Java Programming Practice

A collection of Java programming questions and solutions with original testcase output screenshots and Docker-based execution support.

## Overview

- **Programming Language:** Java
- **Java Version:** 21
- **Docker Support:** Single reusable Java 21 Docker image for all questions
- **Total Programming Questions:** 14

## Questions Index

| # | Program Title | Documentation |
| :--- | :--- | :--- |
| 01 | Sum of 1 to N | [Question-01](./Question-01/README.md) |
| 02 | Prime Number Checker and Range Finder | [Question-02](./Question-02/README.md) |
| 03 | Fibonacci Series with Recursive Call Counter | [Question-03](./Question-03/README.md) |
| 04 | Car Management System | [Question-04](./Question-04/README.md) |
| 05 | Shape Area Calculator | [Question-05](./Question-05/README.md) |
| 06 | Bank Account Operations | [Question-06](./Question-06/README.md) |
| 07 | Division with Exception Handling | [Question-07](./Question-07/README.md) |
| 08 | Multithreaded Race Simulation | [Question-08](./Question-08/README.md) |
| 09 | Binary Tree Traversals (DFS and BFS) | [Question-09](./Question-09/README.md) |
| 10 | Swing Temperature Converter GUI | [Question-10](./Question-10/README.md) |
| 11 | Java RMI Client-Server Task Processor | [Question-11](./Question-11/README.md) |
| 12 | JDBC MySQL Student Records Query | [Question-12](./Question-12/README.md) |
| 13 | JavaFX Media Player | [Question-13](./Question-13/README.md) |
| 14 | JavaFX Real-Time Weather Data Visualizer | [Question-14](./Question-14/README.md) |

## Running Locally (Java 21)

Navigate into any question folder, compile `Main.java`, and run `Main`:

```bash
cd Question-01
javac Main.java
java Main
```

## Docker Setup

The same Docker image can compile and execute every program in the repository without needing Java installed locally.

### Build the Docker Image

```bash
docker build -t java-programming-practice .
```

### Execute a Program

```bash
docker run --rm -it java-programming-practice Question-01
```

Replace `Question-01` with the folder name of the program you want to execute (for example, `Question-02` through `Question-14`). If no argument is supplied, the container defaults to `Question-01`.

> **Note:** GUI/external-dependency programs (`Question-10` Swing GUI, `Question-12` MySQL JDBC, `Question-13` & `Question-14` JavaFX) require their respective display server, JDBC driver, or JavaFX modules at runtime.

## Repository Structure

```text
Java-Programming-Practice/
├── Question-01/
│   ├── Main.java
│   └── README.md
├── ...
├── Question-14/
│   ├── Main.java
│   └── README.md
├── Dockerfile
├── .dockerignore
├── .gitignore
└── README.md
```
