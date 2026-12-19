# JVM Report

## JDK, JRE and JVM
- **JDK (Java Development Kit):** development kit containing tools such as `javac`, the runtime and libraries.
- **JRE (Java Runtime Environment):** runtime components needed to execute Java applications (conceptually the JVM plus core libraries; modern JDK distributions package these components together).
- **JVM (Java Virtual Machine):** executes Java bytecode and provides runtime services such as class loading, memory management, verification and execution.

## Class loading
The class loader subsystem loads class definitions when required. Loading, linking (verification, preparation and resolution) and initialization make classes available to the running application. The JVM uses parent delegation in the standard class-loader hierarchy.

## Runtime data areas
- **Heap:** shared memory where objects and arrays are allocated; garbage collection reclaims unreachable objects.
- **Java stacks:** each thread has stack frames for method calls, local variables and partial results.
- **Method area:** shared runtime area holding per-class structures, runtime constant-pool information and method metadata (the HotSpot implementation uses Metaspace for class metadata).
- **PC register:** each JVM thread has a program-counter register tracking the current bytecode instruction; its value is undefined while executing a native method.
- **Native method stacks:** support native method execution.

## Execution engine
The execution engine interprets bytecode and may use a Just-In-Time (JIT) compiler to compile frequently executed code into native machine code. Garbage collection manages heap memory.

## JIT compiler vs interpreter
The interpreter executes bytecode instruction by instruction, which supports quick startup. The JIT compiler identifies frequently executed (“hot”) code and compiles it to native code to improve performance after warm-up. Modern JVMs combine both approaches.

## Write once, run anywhere
Java source is compiled to platform-independent bytecode. A compatible JVM for each operating system executes that bytecode, providing portability (subject to compatible Java versions and platform-dependent native integrations).
