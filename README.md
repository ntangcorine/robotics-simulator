# Robotics Factory Simulator

Object-oriented Java Swing and JGraphT factory simulation modeling autonomous mobile robots, rooms, doors, production machines, conveyors, and charging stations (`INF112`, Telecom Paris, Team 25 — Sokunthy & Corine).

## Features & Architecture

- **Factory Model (`robotsim4/src/robotsim/`)**:
  - Spatial component hierarchy (`Component`, `Room`, `Door`, `Productionmachine`, `ProductionArea`, `Conveyor`, `Chargingstation`, `Robot`).
  - Duplicate-name/ID registration guards and coordinate overlap collision detection.
- **Graph Pathfinding (`GraphPathFinderJGraphT`, `DijkstraPathFinder`, `SimplePathFinder`)**:
  - Builds a 2D grid graph over obstacle-free factory cells using `jgrapht-core-1.5.2` and `jheaps-0.14`, computing shortest paths via Dijkstra (`DijkstraShortestPath`).
  - Supports queued multi-target robot navigation (`targetQueue` in `Robot.behave()`).
- **Interactive Visualization (`FactoryViewer`, `SimulatorController`)**:
  - Swing GUI powered by `canvas-viewer.jar` with animation start/stop controls.
- **Preserved Iterative Milestones**: Earlier project snapshots (`robotsim-recup/`, `robotsim1/`, `robotsim3/`, `robotsim/`) are preserved alongside the primary `robotsim4/` implementation.

## Requirements

- Java JDK 17+ (verified with JDK 23)
- Bundled JARs in `robotsim4/libs/`: `canvas-viewer.jar`, `jgrapht-core-1.5.2.jar`, `jheaps-0.14.jar`

## Build & Run (`robotsim4`)

**Windows PowerShell:**
```powershell
New-Item -ItemType Directory -Force -Path build | Out-Null
$sources = Get-ChildItem -Recurse robotsim4\src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -cp "robotsim4\libs\*" -d build @sources
java -cp "build;robotsim4\libs\*" simulation.HeadlessVerification
java -cp "build;robotsim4\libs\*" simulation.SimulatorApplication
```

**macOS / Linux:**
```bash
mkdir -p build
javac -encoding UTF-8 -cp "robotsim4/libs/*" -d build $(find robotsim4/src -name "*.java")
java -cp "build:robotsim4/libs/*" simulation.HeadlessVerification
java -cp "build:robotsim4/libs/*" simulation.SimulatorApplication
```

## Verification & Known Fixes

- `simulation.HeadlessVerification` passes on JDK 23: verifies 20x20 graph bounds, unique component registration, `Chargingstation` state, Dijkstra shortest path (`9` steps), and `Robot.behave()` arrival at target `(6, 4)`.
- Swing `FactoryViewer` / `CanvasViewer` instantiation verified.
- Fixed `Factory.checkCsid` / `checkCvid` duplicate-check bugs and updated `Robot.behave()` to route from the robot's current coordinates.
