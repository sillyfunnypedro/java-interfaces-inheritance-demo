# Java Interfaces & Inheritance Demo

A teaching demo illustrating **interfaces**, **abstract classes**, **inheritance**, and **enums with custom `toString()`** using an automobile theme.

## Structure

```
src/
├── Automobile.java          ← Interface (the contract)
├── AbstractAutomobile.java  ← Abstract class (shared implementation)
├── Car.java                 ← Concrete subclass
├── Motorbike.java           ← Concrete subclass
├── Truck.java               ← Concrete subclass
├── FuelType.java            ← Enum with fields, constructor, and toString()
└── Main.java                ← Driver showing polymorphism
```

## Concepts Demonstrated

- **Interface** — defines the contract all vehicles must fulfill
- **Abstract class** — implements common behavior, leaves specifics to subclasses
- **Concrete classes** — each provides its own wheel count, fuel type, and extras
- **Polymorphism** — `Main` stores everything as `Automobile[]` and calls the same methods
- **Enum with toString()** — `FuelType` shows fields, constructors, and custom string representation

## Build & Run

```bash
javac src/*.java -d out
java -cp out Main
```

## Sample Output

```
=== Fleet Overview ===
2024 Toyota Camry (Car, 4-door)
  Wheels: 4
  Fuel:   Gasoline (octane 87, emits CO2)

=== FuelType Enum Demo (toString) ===
  GASOLINE -> toString(): Gasoline (octane 87, emits CO2)
  ELECTRIC -> toString(): Electric (zero-emission)
```
