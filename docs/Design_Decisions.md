# Design Decisions

1. **Inheritance:** `Person` stores shared identity/contact information; `Doctor` and `Patient` extend it and add their own attributes.
2. **Abstraction:** `MedicalEntity` is an abstract base type with a display-label contract. `Payable` and `Searchable<T>` are interfaces.
3. **Encapsulation and validation:** fields are private; constructors/setters validate values through `Validator` where appropriate.
4. **Collections and generics:** `DataStore<T>` provides typed in-memory storage using a `ConcurrentHashMap`.
5. **Enums:** `AppointmentStatus` avoids fragile status strings in domain logic.
6. **Immutability:** `BillSummary` is final, has final fields and no setters.
7. **Cloning:** `Patient.clone()` copies the nested medical-notes list; `Appointment.clone()` creates copies of doctor and patient objects.
8. **Equality:** `Person.equals()` and `hashCode()` use the stable person ID.
9. **Exceptions:** missing appointments use `AppointmentNotFoundException`; invalid input raises `IllegalArgumentException`.
10. **Patterns:** singleton-style `IdGenerator`, factory `BillFactory`, strategy `BillingStrategy`, and observer `AppointmentObserver`/`ConsoleReminder`.
11. **Persistence:** CSV is used for simple file persistence. Commas and newlines in text fields are replaced before writing; this deliberately keeps the example parser simple rather than implementing full RFC 4180 quoting.
12. **Concurrency:** `AtomicInteger` makes ID allocation atomic; `ConcurrentHashMap` supports concurrent store access; `ConcurrencyDemo` shows a daemon `TimerTask`.
13. **Appointment rule:** a doctor cannot have two non-cancelled appointments at the exact same start time. Duration/overlap and business-hour rules are outside this assignment implementation.
