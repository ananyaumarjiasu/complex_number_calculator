# complex_number_calculator
Java OOP micro-project: Complex Number Calculator using objects as parameters, method overloading and returning objects.

# Complex Number Calculator (Statement 15)

## Student
| Name | USN | GitHub username |
|---|---|---|
|Ananya S Umarji |2BL25CS016 |ananyaumarjiasu |

## Problem statement
Add, subtract, multiply and divide complex numbers by passing objects to methods and returning new objects.

## OOP concepts
| Concept | File / class |
|---|---|
| Encapsulation, constructor overloading | src/Complex.java |
| Method overloading | Complex.add() |
| Objects as parameters and return values | src/Complex.java |
| Method overriding | Complex.toString() |
| Exception handling | Complex.java, Main.java |

## Compile and run
    javac -d out src/*.java
    java -cp out Main

## Sample input and output
No keyboard input. a = 4 + 2i and b = 1 - 1i.

```
a = 4.0 + 2.0i
b = 1.0 - 1.0i
a + b = 5.0 + 1.0i
a + 5 = 9.0 + 2.0i
a - b = 3.0 + 3.0i
a * b = 6.0 - 2.0i
a / b = 1.0 + 3.0i
Error: Cannot divide by zero
```

## Acknowledgement
Claude (AI assistant by Anthropic) was used for help with the code and report.
