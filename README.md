# HW4

Assignment #4 of Intro to Software Engineering (Tel Aviv University, 2027A).
The full instructions are in the assignment document on Moodle.

All the code is under `src/il/ac/tau/cs/software1/`:

| Package | What is it |
| --- | --- |
| `starfleet.model` | Parts A and B: the model of Starfleet Command (crew members, ships, `StarfleetManager`, `Fleet`) |
| `starfleet.view` | Part B: the view. The window is given; you complete `ShipsTableModel` |
| `starfleet.controller` | Part B: the controller, `StarfleetController` |
| `starfleet` | The programs: `StarfleetApplication` (the window) and `StarfleetManagerTester` (prints the official report) |
| `riddles` (`first`, `second`, `third`, `fourth`) | Part C: four Java riddles. A riddle does not compile until you solve it |

And next to it:

| Path | What is it |
| --- | --- |
| `resources/starfleet/` | The expected output of `StarfleetManagerTester` |
| `test/` | JUnit sanity tests. You are welcome to add tests of your own, and in Question 10 you have to |
| `.github/workflows/tests.yml` | Runs the tests on GitHub after every push. Do not change it |
| `details.txt` | Your TAU username goes here |
