
# MediTrack – Java Environment Setup

## 1. Project Information

Project Name: MediTrack
Project Type: Plain Java Application
IDE: IntelliJ IDEA
Programming Language: Java
JDK Version: 27
Build System: IntelliJ (No Maven or Gradle)

## 2. Prerequisites

The following software is required:

- Java Development Kit (JDK) 27
- IntelliJ IDEA
- Git (for version control)

## 3. Java Installation Verification

Open the IntelliJ terminal and execute:

```bash
java -version
```

This command verifies the installed Java runtime.

Execute:

```bash
javac -version
```

This command verifies the Java compiler installation.

## 4. Project Configuration

1. Open IntelliJ IDEA.
2. Select New Project.
3. Enter MediTrack as the project name.
4. Select Java as the programming language.
5. Select IntelliJ as the build system.
6. Select JDK 27.
7. Create the project.

## 5. Package Configuration

Create the following source package:

com.airtribe.meditrack

The application source files are maintained inside
the src directory.

## 6. Running the Application

Open Main.java.

Click the Run button next to the main method.

Alternatively, compile and execute using:

```bash
javac -d out src/com/airtribe/meditrack/Main.java
java -cp out com.airtribe.meditrack.Main
```

## 7. Project Directory Structure

MediTrack/
|
|-- src/
|   |-- com/airtribe/meditrack/
|       |-- Main.java
|
|-- docs/
|   |-- Setup_Instructions.md
|   |-- JVM_Report.md
|
|-- data/

## 8. Screenshots

The following screenshots demonstrate the environment
and project configuration:

1. JDK 27 configuration in IntelliJ IDEA.
2. MediTrack project structure.
3. Java version verification.
4. Java compiler verification.
5. Successful MediTrack application execution.

Screenshots are maintained as supporting project evidence.

## 9. Conclusion

The Java development environment was configured
successfully using JDK 27 and IntelliJ IDEA.

The MediTrack application was created and executed
successfully using both IntelliJ IDEA and command-line
Java tools.
