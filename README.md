# Conway's Game of Life — Java

![CI](https://github.com/xjapn03/conways-game-of-life/actions/workflows/ci.yml/badge.svg)
![License](https://img.shields.io/badge/License-MIT-green.svg)
![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3-C71A36?logo=apachemaven&logoColor=white)

A console implementation of **Conway's Game of Life** in Java 17. Configurable grid, generations and speed, five neighborhood strategies and deterministic or random initial populations.

## Overview

Each generation is computed from the previous one with the classic **B3/S23** rules:

- A live cell with **2 or 3** live neighbors survives.
- A dead cell with exactly **3** live neighbors becomes alive.
- Every other cell dies or stays dead.

The interesting part is that the neighborhood is pluggable: the same engine can run with different neighbor sets.

## Neighborhoods

| `n` | Neighborhood | Neighbors |
|---|---|---|
| `1` | Von Neumann | 4 (up, down, left, right) |
| `2` | Moore | 8 (including diagonals) |
| `3` | Moore | 8 (same as `2`, kept for the assignment) |
| `4` | Hexagonal | 6 (offset by row parity) |
| `5` | Custom | 4 at distance 2 |

## CLI parameters

The program reads `key=value` arguments:

| Param | Meaning | Allowed values |
|---|---|---|
| `w` | Grid width | `10`, `20`, `40`, `80` |
| `h` | Grid height | `10`, `20`, `40` |
| `g` | Generations | `0` (infinite) or a positive integer |
| `s` | Delay per generation (ms) | `250`–`1000` |
| `p` | Initial population | `rnd` or rows of `0`/`1` separated by `#` |
| `n` | Neighborhood type | `1`–`5` |

Example:

```bash
java -jar target/conways-game-of-life-1.0-SNAPSHOT.jar w=20 h=10 g=5 s=300 p="rnd" n=1
```

Fixed population example (`#` separates rows):

```bash
java -jar target/conways-game-of-life-1.0-SNAPSHOT.jar w=10 h=10 g=5 s=300 p="0100000000#0010000000#0111000000" n=3
```

## How it works

```mermaid
flowchart TD
    A["Parse and validate CLI args"] --> B["Build Grid (random or fixed)"]
    B --> C["Pick Neighborhood strategy"]
    C --> D["Render generation"]
    D --> E["Compute next generation"]
    E --> F{"Generations reached?"}
    F -- "no" --> D
    F -- "yes" --> G["Exit"]
```

```mermaid
classDiagram
    class GameOfLife {
        +main(args)
        -isValidWidth(value)
        -isValidHeight(value)
        -isValidGenerations(value)
        -isValidSpeed(value)
        -isValidPopulation(value)
        -isValidNeighborhood(value)
    }
    class Grid {
        -boolean[][] grid
        +nextGeneration(Neighborhood)
        +printGrid()
    }
    class Neighborhood {
        -int type
        +countNeighbors(grid, x, y, width, height)
    }
    GameOfLife --> Grid
    Grid --> Neighborhood
```

## Run

Requirements: **JDK 17+** and Maven 3.9+.

```bash
mvn -B package
java -jar target/conways-game-of-life-1.0-SNAPSHOT.jar w=20 h=10 g=5 s=300 p="rnd" n=1
```

## Project structure

```
src/main/java/
├── GameOfLife.java     CLI parsing, validation and simulation loop
├── Grid.java           board state and next-generation rules
└── Neighborhood.java   pluggable neighbor strategies
```

## CI/CD

- `.github/workflows/ci.yml` — builds and packages the jar with Java 17 on every push/PR.
- `.github/workflows/release.yml` — on `v*` tags, publishes a GitHub Release with the jar.

## License

MIT — see [LICENSE](./LICENSE).
