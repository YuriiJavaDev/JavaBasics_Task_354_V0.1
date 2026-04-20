# Universal Control Panel: Interface Collision (JavaBasics_Task_354_V0.1)

## 📖 Description
In modular systems, different interfaces may occasionally define methods with identical signatures. This project explores how Java handles **Interface Method Collisions**. By implementing both `InterfaceA` and `InterfaceB`, which both declare a `doAction()` method, the `MultiAction` class provides a single unified implementation that satisfies both contracts simultaneously. This demonstrates the efficiency of Java's type system in resolving overlapping behavioral requirements.

## 📋 Requirements Compliance
- **Independent Contracts**: Created `InterfaceA` and `InterfaceB` with identical `doAction()` method signatures.
- **Unified Implementation**: Developed the `MultiAction` class to fulfill both interfaces with a single method body.
- **Contract Synchronization**: Proven that a single action can satisfy multiple distinct architectural protocols.
- **Clean Execution**: Verified that the combined implementation produces consistent output regardless of the interface context.

## 🚀 Architectural Stack
- Java 8+ (Interface Inheritance, Method Overriding, Contract Resolution)

## 🏗️ Implementation Details
- **InterfaceA**: The first control protocol requiring an action.
- **InterfaceB**: The second control protocol with an identical action requirement.
- **MultiAction**: The concrete class that merges both protocols into one execution.
- **RemoteLauncherApp**: The entry point for testing the unified action.

## 📋 Expected result
```text
Action performed for both interfaces.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_354/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── RemoteLauncherApp.java
    │                 └── remote/
    │                     ├── contracts/
    │                     │   ├── InterfaceA.java
    │                     │   └── InterfaceB.java
    │                     └── modules/
    │                         └── MultiAction.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.remote.modules.MultiAction;

public class RemoteLauncherApp {

    public static void main(String[] args) {

        MultiAction action = new MultiAction();

        action.doAction();
    }
}
```
```java
package com.yurii.pavlenko.remote.contracts;

public interface InterfaceA {
    void doAction();
}
```
```java
package com.yurii.pavlenko.remote.contracts;

public interface InterfaceB {
    void doAction();
}
```
```java
package com.yurii.pavlenko.remote.modules;

import com.yurii.pavlenko.remote.contracts.InterfaceA;
import com.yurii.pavlenko.remote.contracts.InterfaceB;

public class MultiAction implements InterfaceA, InterfaceB {

    @Override
    public void doAction() {
        System.out.println("Action performed for both interfaces.");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
