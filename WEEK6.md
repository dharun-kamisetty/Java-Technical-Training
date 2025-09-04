# ⚡ Exception Handling in Java

## 🔹 What is Exception Handling?
- Exceptions are **unexpected events** that disrupt normal program flow.  
- They occur at **runtime** (not compilation).  
- Often caused by **invalid user input**, programming errors, or system failures.  
- Java provides mechanisms to **catch, handle, and define** exceptions.

---

## 🔹 Exception Class Hierarchy

 ### **Throwable** (Root Class)
1. **Error**  
   - Serious issues that cannot usually be handled.  
   - Examples:  
     - `OutOfMemoryError`  
     - `StackOverflowError`  

2. **Exception**  
   - Issues that a programmer can handle.  

   **(a) Checked Exceptions (Compile-time)**  
   - Must be handled with `try-catch` or declared with `throws`.  
   - Examples:  
     - `IOException`  
     - `FileNotFoundException`  
     - `SQLException`  

   **(b) Unchecked Exceptions (Runtime Exceptions)**  
   - Occur during execution.  
   - Caused by logic or invalid inputs.  
   - Examples:  
     - `ArithmeticException`  
     - `NullPointerException`  
     - `ArrayIndexOutOfBoundsException`  
     - `NumberFormatException`  

---

## 🔹 Exception Handling Keywords
- **`try`** → Defines block of code to monitor.  
- **`catch`** → Handles exceptions.  
- **`finally`** → Always executes (used for cleanup).  
- **`throw`** → Used to explicitly throw an exception.  
- **`throws`** → Declares exceptions a method may throw.  

---

## 🔹 Custom Exceptions
You can create your own exceptions by extending `Exception` (checked) or `RuntimeException` (unchecked).  

### Example:
```java
// Custom Exception Example
class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {
    public static void main(String[] args) {
        int age = 15;

        try {
            if (age < 18) {
                throw new AgeException("Age must be 18 or above to vote.");
            }
            System.out.println("Eligible to vote!");
        } catch (AgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}
