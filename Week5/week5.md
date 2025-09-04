# Abstraction - Short Notes

## Definition
- **Abstraction**: Hiding unnecessary implementation details
- Shows only essential features to the user

## Implementation Methods
- **Interfaces**: 100% abstraction
- **Abstract Classes**: Partial abstraction (0-99%)

## Interface vs Abstract Class

| Feature | Interface | Abstract Class |
|---------|-----------|----------------|
| Abstraction | 100% | Partial |
| Multiple Inheritance | ✅ Yes | ❌ No |
| Methods | Abstract (+ default/static in Java 8+) | Abstract + Concrete |
| Variables | Only constants | Any type |

## Interface Attributes

- **All fields are implicitly:**
  - `public`
  - `static` 
  - `final`

- **Syntax:**
```java
interface MyInterface {
    int VALUE = 10; // public static final
}
```

## Abstract Class Syntax
```java
abstract class MyClass {
    abstract void methodName(); // abstract method
}
```

## Key Points
- Interface fields = constants only
- Abstract class must have ≥1 abstract method
- Use interfaces for contracts, abstract classes for shared code