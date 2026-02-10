# Stock Exchange Simulator (Java)

A simplified stock exchange simulation implemented in Java. The project models core exchange mechanics such as order entry, an order book per product, quote handling, and deterministic matching based on price priority.

## Key Features
- **Order book by side (BUY/SELL)** using a `TreeMap<Price, List<Tradable>>` to maintain price levels (BUY side sorted descending, SELL side ascending).
- **Order and quote workflows** with validation and DTO-style snapshots (`TradableDTO`) for user-facing updates.
- **Market data publishing** via a publisher/observer-style component that tracks and broadcasts top-of-book updates.
- **Centralized managers** (e.g., product and user managers) for routing, state tracking, and updates.

## Repository Structure
```
src/
  prices/                 # Exchange engine, order book, pricing, users, and publisher/tracker components
```

## Build / Run
From the repository root:

```bash
# Compile
javac -d out $(find src -name "*.java")

# Run (entry point is in src/prices/Main.java)
java -cp out prices.Main
```

## Notes
This project was created for a university course. If you plan to make the repository public, review your course policy and remove any instructor-provided materials if required.
