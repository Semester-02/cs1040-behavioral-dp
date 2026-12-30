# CS1040 — Behavioral Design Patterns

Java implementations of the eleven Gang of Four (GoF) behavioral design patterns from the **CS1040 — Program Construction** lecture series (Semester 02, Department of Computer Science and Engineering, University of Moratuwa).

## Patterns

| Pattern | Source File | Domain Example |
|---|---|---|
| Chain of Responsibility | [`CoRMachine.java`](CoRMachine.java) | Freezing, liquid, and boiling temperature controller chain |
| Command | [`CommandTest2.java`](CommandTest2.java) | Universal remote issuing commands to light bulb and television |
| Interpreter | [`ExpressionEvaluator1.java`](ExpressionEvaluator1.java) | Boolean AST evaluator for HDMI / VGA video output rules |
| Iterator | [`CollectionIterator.java`](CollectionIterator.java) | Uniform iteration across `NumberBox` and `StringBucket` |
| Mediator | [`AutonomousNavigator.java`](AutonomousNavigator.java) | IMU sensor fusion mediator coordinating sensors and filters |
| Memento | [`DataCommModule.java`](DataCommModule.java) | Memory-mapped I/O buffer journal and state restore |
| Observer | [`MultiCameraSystem.java`](MultiCameraSystem.java) | Asynchronous multi-camera capture triggered by `ImageProcessor` |
| State | [`AlertingSystem.java`](AlertingSystem.java) | Context-switched vibration, audible, and visual alerts |
| Strategy | [`CacheManager.java`](CacheManager.java) | Runtime-swappable FIFO and FILO web cache eviction policies |
| Template Method | [`Shipper.java`](Shipper.java) | Shipping container manifest sorted by deadline or weight |
| Visitor | [`VisitorTester.java`](VisitorTester.java) | Double-dispatch special operation on library `Element` objects |

## Overview

```mermaid
flowchart LR
    B[Behavioral Design Patterns] --> G1["Request & Dispatch<br/>Chain of Responsibility, Command, Mediator, Observer"]
    B --> G2["Algorithms & State<br/>State, Strategy, Template Method, Visitor"]
    B --> G3["Traversal & Language<br/>Interpreter, Iterator, Memento"]
```

## Build and Run

Requires JDK 17 or later:

```bash
javac -d out *.java
java -cp out CoRMachine
```

Replace `CoRMachine` with any main class name from the table above.
