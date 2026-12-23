# Java Checkers
A desktop checkers game I built for my AP Computer Science A final project from May to June 2024. The game includes a graphical board, a start menu, an instructions screen, and sound effects for moves and captures.

## Run locally
Install a Java Development Kit (JDK), then open a terminal in the folder containing `Runner.java` and run:

```bash
javac *.java
java Runner
```

Keep `move.wav` and `capture.wav` in the project folder and launch the game from that folder so it can find the sound files. Select **Press Play** to start or **Instructions** to view the controls.

## Project files
| File | Role |
| --- | --- |
| `Runner.java` | Application entry point |
| `Checkers.java`, `Game.java`, `Screen.java` | Source files for the game and its graphical interface |
| `Automobile.java`, `SmallCar.java` | Objects used for custom win screen |
| `move.wav`, `capture.wav` | Sound effects for moves and captures |
