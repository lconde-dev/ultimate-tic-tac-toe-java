# ❌⭕ Ultimate Tic-Tac-Toe (Java)

An advanced version of the classic Tic-Tac-Toe built with **Java**. This project implements a "nested" game logic where each cell of a 3x3 board contains another 3x3 board.

## 🧠 Game Logic & Features

- **Nested Board System:** To win the "Big Board", you must win the "Small Boards".
- **Dynamic Rules:** Players are sent to a specific small board based on the opponent's previous move.
- **Magic Move:** Special gameplay mechanic implemented for advanced strategy.
- **Computer Opponent:** Includes an automated AI mode for single-player matches.
- **Persistence & Ranking:** A system to register players and track their victory history.

## 🛠️ Technical Implementation

- **OOP Architecture:** Developed using a clear separation between **Model** (logic) and **Interface** (CLI).
- **Data Structures:** Extensive use of `ArrayList`, `Iterator`, and custom `Comparator` for ranking systems.
- **Algorithms:** Recursive-style logic for checking winners in both small and large grids.
- **UI:** Console-based interface with **ANSI colors** for a better user experience.

## 📊 Design
The project follows a strict UML design to ensure scalability and clean code. You can find the full diagram in the `docs/` folder.

## 🚀 How to Run

1. Clone the repository.
2. Navigate to the `src` folder.
3. Compile and run:
   ```bash
```
   javac Interfaz/OblProg2.java
   java Interfaz.OblProg2

Developed as part of the "Programación 2" course at ORT University.