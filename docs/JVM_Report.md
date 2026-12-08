
# JVM Architecture and Java Fundamentals

## 1. Introduction

Java is a high-level, object-oriented programming language.
It follows the principle of Write Once, Run Anywhere (WORA).

Java source code is compiled into platform-independent bytecode.
The Java Virtual Machine (JVM) executes this bytecode on
different operating systems.

## 2. JDK, JRE and JVM

### JDK (Java Development Kit)
The JDK provides tools required to develop Java applications.
It includes the Java compiler (javac), runtime components,
debugging tools and other development utilities.

### JRE (Java Runtime Environment)
The JRE provides the runtime components and libraries
required to execute Java applications.

### JVM (Java Virtual Machine)
The JVM is responsible for loading, verifying and executing
Java bytecode. It also manages runtime memory and garbage
collection.

## 3. Class Loader Subsystem

The Class Loader loads compiled .class files into the JVM.

The main built-in class loaders are:

1. Bootstrap Class Loader:
   Loads fundamental Java classes.

2. Platform Class Loader:
   Loads platform classes and modules.

3. Application Class Loader:
   Loads application classes from the classpath or module path.

### Class Loading Process

The process consists of three main stages:

1. Loading:
   Reads class bytecode and creates its runtime representation.

2. Linking:
    - Verification: Checks bytecode validity and safety.
    - Preparation: Allocates and initializes static fields
      to their default values.
    - Resolution: Converts symbolic references into direct references.

3. Initialization:
   Executes static field initializers and static initialization
   blocks in the appropriate order.

## 4. Runtime Data Areas

The JVM uses several runtime memory areas.

### Heap
- Stores objects and arrays.
- Shared among JVM threads.
- Managed by the garbage collector.

### Java Stack
- Each thread has its own JVM stack.
- Stores method frames.
- Frames contain local variables, operand stacks and
  method-related information.

### Method Area
- A logical runtime area shared among threads.
- Stores class-level structures, runtime constant pools,
  method information and field information.
- In HotSpot JVM, class metadata is commonly implemented
  using Metaspace.

### PC Register
- Each JVM thread has its own PC register.
- Tracks the current JVM instruction being executed.
- Its value is undefined while executing certain native methods.

### Native Method Stack
- Supports execution of native methods.
- Native methods may use platform-specific code.

## 5. Execution Engine

The execution engine executes Java bytecode.

Its main components are:

### Interpreter
Executes bytecode instructions individually.

### JIT Compiler
The Just-In-Time compiler identifies frequently executed
code and compiles it into native machine code to improve
execution performance.

### Garbage Collector
Automatically reclaims heap memory occupied by objects
that are no longer reachable.

## 6. JIT Compiler vs Interpreter

| Interpreter | JIT Compiler |
|---|---|
| Executes bytecode instructions | Compiles selected code into native code |
| Starts execution quickly | Requires compilation overhead |
| Repeated execution may be slower | Improves performance for hot code |
| No upfront native compilation | Optimizes frequently executed code |

Modern JVM implementations commonly combine both approaches.

## 7. Write Once, Run Anywhere (WORA)

Java supports platform independence through bytecode.

The same compiled Java bytecode can execute on different
operating systems using compatible JVM implementations.

For example:
- Windows JVM
- Linux JVM
- macOS JVM

The source code generally does not need to be rewritten
for each platform.

The target JVM must support the class-file version and
any required platform dependencies must be available.

## 8. Conclusion

The JVM provides a runtime environment for Java applications.
Its class loader, runtime memory areas and execution engine
work together to load and execute Java bytecode.

Understanding these components helps developers write
efficient, portable and maintainable Java applications.
