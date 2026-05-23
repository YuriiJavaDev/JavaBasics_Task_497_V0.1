# Supermarket Inventory: In-Place Collection Transformation (JavaBasics_Task_497_V0.1)

## 📖 Description
While the Stream API is ideal for non-destructive data pipelines, certain scenarios require modifying the elements of an existing mutable collection directly to optimize memory allocation. This project explores the **`List.replaceAll()`** method introduced in Java 8. We simulate a modern supermarket inventory system where lowercase product names ("milk", "cheese", "bread", etc.) must be standardized to uppercase for digital displays. By passing a compact lambda expression to `replaceAll()`, the elements within the `ArrayList` are modified in-place, showcasing efficient state mutation using functional interfaces.

## 📋 Requirements Compliance
- **In-Place Mutation**: Used `List.replaceAll()` to modify the original list elements without creating a secondary collection.
- **Functional Operator**: Applied a lambda expression matching the `UnaryOperator<String>` contract.
- **Data Standardization**: Transformed all text elements to absolute uppercase via `String::toUpperCase`.

## 🚀 Architectural Stack
- Java 17+ (Collections Framework, Functional Interfaces)

## 🏗️ Implementation Details
- **InventoryDisplayApp**: Main execution system managing and modifying the supermarket product registry.

## 📋 Expected result
```text
=== Supermarket Digital Display Board ===
Original Inventory Logs (Pre-process): [milk, cheese, bread, yogurt, apple]
Active Loud Display (Post-process): [MILK, CHEESE, BREAD, YOGURT, APPLE]
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_497/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── InventoryDisplayApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InventoryDisplayApp {

    public static void main(String[] args) {
        List<String> products = new ArrayList<>(Arrays.asList(
                "milk", "cheese", "bread", "yogurt", "apple"
        ));

        System.out.println("=== Supermarket Digital Display Board ===");
        System.out.println("Original Inventory Logs (Pre-process): " + products);
        
        products.replaceAll(String::toUpperCase);
        System.out.println("Active Loud Display (Post-process): " + products);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
