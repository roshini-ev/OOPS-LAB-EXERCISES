# EXPERIMENT 15: TCP Socket Client-Server & Local IP Address Lookup

## Problem Statement

Write a Java networking application consisting of:
1. A TCP `Server` listening on port `5000` using `ServerSocket`, accepting client connections, reading a message from the client, and replying with `"Welcome Client"`.
2. A TCP `Client` connecting to the server (`localhost` or a specified host) on port `5000`, reading a message from standard input via `Scanner`, sending it to the server, displaying the server's reply, and handling `UnknownHostException` and `ConnectException`.
3. An `IpAddress` utility using `InetAddress.getLocalHost()` to display the local host name and IP address.

## Source Code

The Java implementation is available in `Main.java`.

## Testcase Outputs

### Testcase 1

![Testcase 1](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc01.jpg)

### Testcase 2

![Testcase 2](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc02.jpg)

### Testcase 3

![Testcase 3](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc03.jpg)

### Testcase 4

![Testcase 4](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc04.jpg)

### Testcase 5

![Testcase 5](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc05.jpg)

### Testcase 6

![Testcase 6](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc06.jpg)

### Testcase 7

![Testcase 7](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc07.jpg)

### Testcase 8

![Testcase 8](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc08.jpg)

### Testcase 9

![Testcase 9](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc09.jpg)

### Testcase 10

![Testcase 10](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc10.jpg)

### Testcase 11

![Testcase 11](https://github.com/roshini-ev/OOPS-LAB-EXERCISES/releases/download/screenshots/q15_tc11.jpg)
