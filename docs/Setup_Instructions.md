# Setup Instructions

## Environment
- JDK: Java 26 (the source also compiles on Java 17+).
- IDE: IntelliJ IDEA.
- Build: plain Java; no external libraries or Maven dependencies are required.

## IntelliJ setup
1. Open the project root folder `MediTrack`.
2. Select JDK 26 as the Project SDK.
3. Ensure `src/main/java` is marked as Sources Root.
4. Run `com.airtribe.meditrack.Main`.
5. For persisted data, pass `--loadData` as a program argument. The application saves CSV files under `data/` when menu option 10 or Exit is selected.

## Command-line setup
From the project root:

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.airtribe.meditrack.Main
java -cp out com.airtribe.meditrack.test.TestRunner
```

On Windows PowerShell, compile from IntelliJ or use `Get-ChildItem -Recurse src/main/java -Filter *.java` to supply source paths to `javac`.

## Screenshots to capture before submission
Capture your own screenshots showing (1) Project SDK set to 26, (2) successful application launch, (3) doctor/patient registration and listing, (4) appointment booking and duplicate-slot rejection, (5) bill generation, and (6) TestRunner output. Screenshots must reflect your actual local run.
