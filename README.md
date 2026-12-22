# Cellular automaton

I built a 20 × 20 simulation of Conway’s Game of Life to test how small patterns evolve when every cell updates at the same time.

![A three-cell line flips orientation and returns after two updates](figure.svg)

## Explore

Open `index.html` in a browser. Click or tap a cell to toggle it. With the grid focused, use the arrow keys and space bar. Step forward one generation at a time or run the grid until generation 100. The simulation stops early if every cell dies. At generation 100, choose **Replay** to run the original pattern again.

- **Glider** places five cells near the center. Advance four times. The pattern moves one row down and one column right.
- **Seed 100** picks exactly 100 distinct live cells.
- **Clear** resets the board. Draw three adjacent cells in a straight line and step twice to reproduce the illustration.

## Why use a second grid?

A live cell survives with two or three live neighbors. A dead cell becomes live with three. The next state uses only the previous generation. Updating the same grid while counting would let cells read their neighbors’ future states. Cells beyond the edges stay dead.

Run `java Life.java` with JDK 17+ to check a stable block, a period-two oscillator, a moving glider and an edge case. The Java program also prints the live population for a deterministic 100-cell seed. The browser and Java examples use different random generators.
