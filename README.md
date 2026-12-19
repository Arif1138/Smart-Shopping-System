# Shopping Mall Simulator (Java)

A Java-based object-oriented shopping simulation demonstrating **abstract classes**, **interfaces**, **inheritance**, **polymorphism**, and dynamic `ArrayList` management.

## Project Overview

This repository contains the `ShoppingMallSimulator` package, modeling food and clothing items with different VAT rates, markup multipliers, vegan ingredient info, and washing instructions.

## Class Structure

- **`Item` (Abstract Base Class):** Holds `vat` and `basePrice`, and defines abstract `calculatePrice()`.
- **`Food` (Abstract Subclass):** Extends `Item` with `8%` VAT (`setVat(0.08)`).
  - **`Dairy`:** Extends `Food` (default price `8.0`, multiplier `1.30`).
  - **`Fruit`:** Extends `Food`, implements `Vegan` and `Washable` (default price `6.0`, multiplier `1.20`).
  - **`Vegetable`:** Extends `Food`, implements `Washable` and `Vegan` (default price `10.0`, multiplier `1.25`).
- **`Clothing` (Abstract Subclass):** Extends `Item`, implements `Washable`, with `18%` VAT (`setVat(0.18)`).
  - **`Top`:** Extends `Clothing` (default price `20.0`, multiplier `1.20`).
  - **`Trousers`:** Extends `Clothing` (default price `40.0`, multiplier `1.20`).
  - **`Underware`:** Extends `Clothing` (default price `30.0`, multiplier `1.45`).
- **`Vegan` (Interface):** Declares `madeOf()`.
- **`Washable` (Interface):** Declares `howToWash()`.
- **`ShoppingMall`:** Manages the static `ArrayList<Item>` collection with item helper methods and `bill()`.
- **`Test`:** Entry-point class demonstrating item additions, `printContent()`, `printWashingInstructions()`, and `bill()`.

## Build & Run

Compile and run from the repository root (requires JDK 8+):

```bash
javac -encoding UTF-8 -d out src/ShoppingMallSimulator/*.java
java -cp out ShoppingMallSimulator.Test
```

> **Note on original source behavior:** The original `ShoppingMall.java` declares `private static ArrayList<Item> items;` without initializing it (`new ArrayList<>()`). The source files are preserved verbatim without altering the original logic.
