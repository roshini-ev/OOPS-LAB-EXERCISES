# OOPS LAB EXERCISES

A collection of Java programming experiments and solutions with original testcase output screenshots and Docker-based execution support.

## Overview

- **Programming Language:** Java
- **Java Version:** 21
- **Docker Support:** Single reusable Java 21 Docker image for all experiments
- **Total Experiments:** 15

## Experiments Index

| # | Program Title | Documentation |
| :--- | :--- | :--- |
| 1 | Sum of 1 to N | [EXPERIMENT 1](./EXPERIMENT-1/README.md) |
| 2 | Prime Number Checker and Range Finder | [EXPERIMENT 2](./EXPERIMENT-2/README.md) |
| 3 | Fibonacci Series with Recursive Call Counter | [EXPERIMENT 3](./EXPERIMENT-3/README.md) |
| 4 | Car Management System | [EXPERIMENT 4](./EXPERIMENT-4/README.md) |
| 5 | Shape Area Calculator | [EXPERIMENT 5](./EXPERIMENT-5/README.md) |
| 6 | Bank Account Operations | [EXPERIMENT 6](./EXPERIMENT-6/README.md) |
| 7 | Division with Exception Handling | [EXPERIMENT 7](./EXPERIMENT-7/README.md) |
| 8 | Multithreaded Race Simulation | [EXPERIMENT 8](./EXPERIMENT-8/README.md) |
| 9 | Binary Tree Traversals (DFS and BFS) | [EXPERIMENT 9](./EXPERIMENT-9/README.md) |
| 10 | Swing Temperature Converter GUI | [EXPERIMENT 10](./EXPERIMENT-10/README.md) |
| 11 | Java RMI Client-Server Task Processor | [EXPERIMENT 11](./EXPERIMENT-11/README.md) |
| 12 | JDBC MySQL Student Records Query | [EXPERIMENT 12](./EXPERIMENT-12/README.md) |
| 13 | JavaFX Media Player | [EXPERIMENT 13](./EXPERIMENT-13/README.md) |
| 14 | JavaFX Real-Time Weather Data Visualizer | [EXPERIMENT 14](./EXPERIMENT-14/README.md) |
| 15 | TCP Socket Client-Server & Local IP Address Lookup | [EXPERIMENT 15](./EXPERIMENT-15/README.md) |

## Running Locally (Java 21)

Navigate into any experiment folder, compile `Main.java`, and run `Main`:

```bash
cd EXPERIMENT-1
javac Main.java
java Main
```

## Docker Setup

The same Docker image can compile and execute every experiment in the repository without needing Java installed locally.

### Build the Docker Image

```bash
docker build -t oops-lab-exercises .
```

### Execute an Experiment

```bash
docker run --rm -it oops-lab-exercises EXPERIMENT-1
```

Replace `EXPERIMENT-1` with the folder name of the experiment you want to execute (for example, `EXPERIMENT-2` through `EXPERIMENT-15`). If no argument is supplied, the container defaults to `EXPERIMENT-1`.

> **Note:** GUI/external-dependency experiments (`EXPERIMENT-10` Swing GUI, `EXPERIMENT-12` MySQL JDBC, `EXPERIMENT-13` & `EXPERIMENT-14` JavaFX) require their respective display server, JDBC driver, or JavaFX modules at runtime.

## Repository Structure

```text
OOPS-LAB-EXERCISES/
├── EXPERIMENT-1/
│   ├── Main.java
│   └── README.md
├── ...
├── EXPERIMENT-15/
│   ├── Main.java
│   └── README.md
├── Dockerfile
├── .dockerignore
├── .gitignore
└── README.md
```
