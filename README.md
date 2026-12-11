# Event Horizon — JavaFX Black Hole Simulator

A Java 21 desktop learning project using JavaFX, Maven, and object-oriented programming. The landing screen contains a small hoop launch interaction; the simulator lets users add stars, launch photons, change the black-hole mass, and read a short theory note.

> **Physics note:** the motion is a simplified visual model for an OOP/JavaFX course project. It is not a scientifically accurate general-relativity solver.

## Requirements
- JDK 21
- Maven 3.9+ (Maven downloads JavaFX dependencies on the first run)
- IntelliJ IDEA or another Java IDE

## Run
From the project root:
```bash
mvn clean javafx:run
```
In IntelliJ, open the folder containing `pom.xml` as a Maven project, set Project SDK to JDK 21, then run the Maven goal `javafx:run`.

## OOP concepts demonstrated
- **Abstraction:** `CelestialBody` defines common state and abstract `update` / `render` methods.
- **Inheritance:** `BlackHole`, `Photon`, and `Star` extend `CelestialBody`.
- **Polymorphism:** `SimulatorView` stores objects in `List<CelestialBody>` and calls overridden methods.
- **Encapsulation:** fields are private; validated setters and getters control access.

## Three-person GitHub contribution plan
Use one shared repository. The repository owner creates `main` with `pom.xml`, `.gitignore`, and this README first. Add the three contributors as collaborators. Each person works on their own branch and only stages their assigned folder.

| Contributor | Branch | Responsibility | Files |
|---|---|---|---|
| Member 1 — Physics/OOP | `feat/physics-oop-core` | OOP hierarchy and black-hole/particle model | `src/main/java/com/eventhorizon/core/` |
| Member 2 — Landing screen | `feat/hoop-start-screen` | Animated intro and hoop interaction | `src/main/java/com/eventhorizon/intro/` |
| Member 3 — UI/integration | `feat/simulator-hud-theory` | Simulator screen, controls, theory, app entry | `src/main/java/com/eventhorizon/ui/` |

### Suggested merge order
1. Member 1 PR (core classes)
2. Member 2 PR (landing screen)
3. Member 3 PR (uses the core and intro classes; integrate last)

### Git commands
The owner initializes and pushes the base project:
```bash
git init
git add pom.xml .gitignore README.md
git commit -m "chore: initialize Event Horizon JavaFX project"
git branch -M main
git remote add origin https://github.com/OWNER/REPOSITORY.git
git push -u origin main
```
Each contributor clones the same repository, creates their assigned branch, copies only their assigned folder from the matching contribution package, then:
```bash
git switch -c YOUR-BRANCH
git add src/main/java/com/eventhorizon/YOUR-FOLDER/
git commit -m "feat: describe your contribution"
git push -u origin YOUR-BRANCH
```
Open a Pull Request from that branch into `main`. Do not all work directly on `main`.

## Team member ownership
- **Member 1:** may edit only `core/` (and add tests for core if desired).
- **Member 2:** may edit only `intro/`; the constructor callback `Runnable onEnterSimulator` is the agreed connection to the simulator.
- **Member 3:** owns `ui/` and integration. Coordinate interface changes with Members 1 and 2 before changing their packages.
