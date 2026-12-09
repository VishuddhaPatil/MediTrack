# MediTrack – Hospital Management System

A console-based Hospital Management System developed using **Core Java**. MediTrack helps manage doctors, patients, appointments, billing, and hospital records through a menu-driven interface.

The project demonstrates object-oriented programming, Java Collections, file handling, multithreading, design patterns, and rule-based recommendation features.

## Features

### Doctor Management
- Add, view, update, and remove doctors.
- Search doctors by ID, name, and specialization.
- Manage doctor availability and consultation fees.

### Patient Management
- Register and view patients.
- Search patients by ID, name, and age.
- Update and remove patient records.
- Maintain patient medical history.

### Appointment Management
- Book and view appointments.
- Prevent conflicting appointment bookings.
- Reschedule, cancel, and complete appointments.
- Receive simulated patient and doctor notifications.
- Suggest available appointment slots.

### Billing
- Generate bills for appointments.
- Calculate consultation fees, 18% tax, and total amounts.
- Generate immutable bill summaries.

### Smart Recommendations
- Recommend doctors based on specialization.
- Filter doctors by consultation budget.
- Sort recommendations by consultation fee.
- Suggest available appointment slots using existing bookings.

### Data Persistence
- Save and load doctors, patients, and appointments using CSV files.
- Serialize and deserialize Java objects.
- Automatically load saved records using the `--loadData` command-line argument.

## Technologies Used

- Java (tested with JDK 27)
- IntelliJ IDEA
- Java Collections Framework
- ArrayList and HashMap
- Streams and Lambda Expressions
- Exception Handling
- File Handling and CSV Persistence
- Object Serialization
- Multithreading and Synchronization
- AtomicInteger
- Java TimerTask
- Git and GitHub

## Java Concepts Demonstrated

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields and public getters/setters |
| Inheritance | Person → Doctor and Patient |
| Abstraction | MedicalEntity |
| Polymorphism | Method overriding and overloading |
| Interfaces | Payable and Searchable |
| Generics | DataStore<T> |
| Enums | Specialization and AppointmentStatus |
| Cloning | Shallow and deep copying |
| Immutability | BillSummary |
| Static Members | Static blocks and ID generation |
| Exception Handling | Custom exceptions and exception chaining |
| File Handling | CSV read/write and serialization |
| Multithreading | Synchronization and AtomicInteger |

## Design Patterns

MediTrack demonstrates the following design patterns:

- **Singleton:** HospitalConfiguration
- **Factory:** PersonFactory
- **Strategy:** Doctor recommendation strategies
- **Template Method:** Appointment workflows
- **Observer:** Appointment notifications

## Project Structure

```text
MediTrack/
│
├── src/
│   └── com/airtribe/meditrack/
│       ├── constants/
│       ├── entity/
│       ├── exception/
│       ├── factory/
│       ├── interfaces/
│       ├── service/
│       ├── strategy/
│       ├── test/
│       ├── util/
│       └── Main.java
│
├── data/
│   ├── doctors.csv
│   ├── patients.csv
│   └── appointments.csv
│
├── docs/
│   ├── JVM_Report.md
│   ├── Setup_Instructions.md
│   └── screenshots/
│
├── .gitignore
└── README.md
```

**Note:** The `data/` directory contains local application records and is excluded from GitHub to avoid publishing sample patient information. The application can create data files when records are saved.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or later.
- IntelliJ IDEA or another Java IDE.
- Git (optional, for cloning the repository).

### 1. Clone the repository

```bash
git clone https://github.com/VishuddhaPatil/MediTrack.git
```

### 2. Open the project

Open the cloned `MediTrack` folder in IntelliJ IDEA.

Ensure that the JDK is configured correctly.

### 3. Compile the project

Open PowerShell or a terminal in the project root directory and run:

```powershell
javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

### 4. Run the application

To start MediTrack normally:

```bash
java -cp out com.airtribe.meditrack.Main
```

To start MediTrack and load previously saved CSV records:

```bash
java -cp out com.airtribe.meditrack.Main --loadData
```

### 5. Use the application

Follow the menu displayed in the console to manage doctors, patients, appointments, billing, and recommendations.

Use **Save All Data** before exiting to persist application records.

## Screenshots

### Project Structure

![Project Structure](docs/screenshots/project-structure.png)

### Application Output

![Application Output](docs/screenshots/application-output.png)

### Java Version

![Java Version](docs/screenshots/java-version.png)

### Java Compiler Version

![Java Compiler Version](docs/screenshots/javac-version.png)

### JDK Configuration

![JDK Configuration](docs/screenshots/jdk-configuration.png)

## Documentation

Additional project documentation is available in the `docs/` directory:

- [Setup Instructions](docs/Setup_Instructions.md)
- [JVM Report](docs/JVM_Report.md)

## Testing

The project includes manual test classes covering:

- Doctor and patient management.
- Appointment booking and status changes.
- Cloning and serialization.
- Multithreading and synchronization.
- Analytics using Java Streams.
- Design pattern implementations.
- Doctor recommendations and appointment slot suggestions.

## Author

**Vishuddha Patil**

GitHub: [VishuddhaPatil](https://github.com/VishuddhaPatil)

Repository: [MediTrack – Hospital Management System](https://github.com/VishuddhaPatil/MediTrack)

---

*Built with Java as a practical demonstration of Core Java and object-oriented programming concepts.*