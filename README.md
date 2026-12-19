# MediTrack — Clinic & Appointment Management System

A menu-driven Core Java application demonstrating object-oriented design, collections, generics, validation, exceptions, CSV persistence, streams/lambdas, design patterns and basic concurrency. It uses no external dependencies and is compatible with Java 17+ (including Java 26).

## Run in IntelliJ IDEA
1. Open the `MediTrack` folder in IntelliJ IDEA.
2. Set Project SDK to JDK 26 (File → Project Structure → Project).
3. Mark `src/main/java` as **Sources Root** if IntelliJ does not detect it automatically.
4. Open `com.airtribe.meditrack.Main` and run `main()`.
5. Use the console menu. Choose **10** or **0** to save data in the `data/` directory.
6. To load saved CSV data on startup, add `--loadData` to Run → Edit Configurations → Program arguments.

## Manual test runner
Run `com.airtribe.meditrack.test.TestRunner`. It checks inheritance, deep cloning, immutable bill summary and appointment conflict prevention. No JUnit dependency is required.

## Main features
- Register and list doctors and patients.
- Search doctors by name, ID or specialization; search patients by name or ID.
- Book and cancel appointments; prevents booking the same doctor at the exact same date/time twice.
- Generate standard or discounted bills with tax and immutable summaries.
- Save/load doctors, patients and appointments as CSV.
- Demo records are added when the application starts with empty in-memory stores.

## Project structure
`src/main/java/com/airtribe/meditrack/` contains `Main.java` and the `constants`, `entity`, `service`, `util`, `exception`, `interfaces` and `test` packages. See `docs/` for supporting reports.

## Important scope note
This is the assignment's Core Java console application, not a Spring Boot/web application. Appointment conflict prevention currently checks exact start-time collisions for a doctor. It does not implement clinic opening hours, overlapping-duration calculations, authentication or real payment processing.
