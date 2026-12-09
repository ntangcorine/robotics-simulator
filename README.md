# Robotics Factory Simulator (`robotics-simulator`)

Java Swing and JGraphT factory robotics simulation coursework (`INF112`, Telecom Paris, team 25: Sokunthy & Corine).

## Status and provenance

- **Status:** Curated with all source variants preserved; `robotsim4` and `robotsim1` compile cleanly on JDK 23, `robotsim4` headless verification and Swing `CanvasViewer` launch pass.
- **Git baseline:** Preserved from `C:\Users\ntang\Desktop\team-25-sokunthy-et-corine` (8 commits on `main`, `origin` remote: `https://gitlab.telecom-paris.fr/inf112/students-projects/2024-2025/team-25-sokunthy-et-corine/`).
- **Intake preservation:** All 6 source locations are preserved individually under `STAGING/intake/`:
  - `0070b2372a59` — `C:\Users\ntang\Desktop\team-25-sokunthy-et-corine` (Git baseline)
  - `1de1bc51312a` — `C:\Users\ntang\team-25-sokunthy-et-corine` (earlier 6-commit checkout + checkpoint)
  - `d98d9799592d` — `C:\Users\ntang\Desktop\Ecole\Telecom Paris\Java` (course PDFs + expanded `robotsim-recup`)
  - `45c0e2fb6bb7` — `C:\Users\ntang\Downloads\robotsim1`
  - `d6bd24d32d1a` — `C:\Users\ntang\Downloads\robotsim3`
  - `af163a0e5602` — `C:\Users\ntang\Downloads\robotsim4`

## Repository structure (preserved variants)

- `robotsim4/` — Latest variant (extracted cleanly from `robotsim4.zip` / `Downloads/robotsim4`) with `Door` support, `GraphPathFinderJGraphT` (JGraphT 1.5.2 + JHeaps 0.14), `CanvasViewer` GUI (`libs/canvas-viewer.jar`), and `HeadlessVerification`.
- `robotsim3/` — Earlier JGraphT variant (preserved unmodified).
- `robotsim1/` — Earlier `CanvasViewer` variant without JGraphT (preserved unmodified; compiles cleanly).
- `robotsim-recup/` — Minimal early 11-class variant (preserved unmodified).
- `robotsim/` — Original `robotsim` folder (previously an uninitialized `160000` gitlink pointing to `bf32ede67c46acedba822a92858282fe99b5c6a1` without `.gitmodules`; converted to normal tracked directory in the curated commit while preserving Git history).

## Supported runtime and dependencies

- **Runtime:** Java JDK 17+ (verified with Oracle JDK `23.0.2`).
- **Bundled libraries (`robotsim4/libs/`):** `canvas-viewer.jar`, `jgrapht-core-1.5.2.jar`, `jheaps-0.14.jar`.

## Build and verification (`robotsim4`, Windows PowerShell)

Compile into a separate validation output directory:

```powershell
$out = "..\..\..\VALIDATION\robotics-build-check"
New-Item -ItemType Directory -Force -Path $out | Out-Null
$sources = Get-ChildItem -Recurse robotsim4\src -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -cp "robotsim4\libs\*" -d $out @sources
```

Run headless verification (validates 20x20 graph bounds, unique room/robot/charging-station/conveyor registration, `Chargingstation` capacity/status, Dijkstra shortest path, and `Robot.behave()` stepping to target):

```powershell
java -cp "$out;robotsim4\libs\*" simulation.HeadlessVerification
```

Run the interactive desktop GUI (`FactoryViewer` / `CanvasViewer`, requires desktop display):

```powershell
java -cp "$out;robotsim4\libs\*" simulation.SimulatorApplication
```

## Curated fixes and known limitations

- `robotsim4/src/robotsim/Factory.java`: fixed self-comparison typos in `checkCsid` and `checkCvid` (`cs.getName().equals(ch.getName())`, `cv.getName().equals(ch.getName())`).
- `robotsim4/src/robotsim/Robot.java`: `behave()` now passes `this` instead of `getCurrentComponent()` to `pathFinder.findPath(...)` so paths start at the robot's coordinates rather than the enclosing room's origin (or `null` outside rooms).
- `robotsim4/src/simulation/SimulatorApplication.java` constructs `GraphPathFinderJGraphT(myfact, 20, 20)` on a 50x50 factory before adding components (so conveyor `cv` at `(35, 25)` lies outside the 20x20 pathfinder grid).
- `robotsim3/robotsim/robotsim/src/simulation/TestRobotSim.java` fails to compile (`cannot find symbol: variable l`); preserved untouched as an archival variant.
- `FactoryViewer.setupMenuBar()` creates a local `CanvasViewer` shadowing `this.viewer`; left untouched to preserve original UI structure.
- No software license has been assigned; keep repository PRIVATE and obtain collaborator consent before publishing.
