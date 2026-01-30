# Setup Instructions - LearnTrack Application

## Set up

- **Operating System**: Windows
- **JDK Version Used**: JDK 23 (installed)

---

## Hello World Program

### Step 1: Create HelloWorld.java

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("Java is working correctly!");
        System.out.println("JDK Version: " + System.getProperty("java.version"));
    }
}
```

### Step 2: Compile the Program

Open Command Prompt and navigate to the directory where you saved `HelloWorld.java`, then run:

```bash
javac HelloWorld.java
```

**What Happens:**
- `javac` (Java Compiler) reads your source code
- Converts it to bytecode
- Creates `HelloWorld.class` file

**Expected Result:**
- No output = successful compilation
- `HelloWorld.class` file is created

### Step 3: Run the Program

```bash
java HelloWorld
```

**Expected Output:**
```
Hello, World!
Java is working correctly!
JDK Version: 23
```

---
