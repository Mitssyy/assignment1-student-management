# Assignment 1: Object-Oriented Student Management System

## Project Overview

This is a Java console program that manages students and a course. It stores student data, adds students to a course and calculates statistics.

| File | Purpose |
|---|---|
| `src/Student.java` | Describes one student |
| `src/Course.java` | Describes a course and its students |
| `src/Main.java` | Driver program that creates objects and prints results |

The project uses variables and data types, conditions, loops, arrays, classes and objects, constructors, methods and encapsulation.

## Class Descriptions

### Student

**Private fields:** `name`, `id`, `major`, `gpa`, `credits`.

**Constructor:** accepts `name`, `id` and `major`. It sets `gpa` to 0.0 and `credits` to 0.

**Methods:**
- Getters and setters for all fields
- `addCredits(int c)` increases the credits
- `updateGPA(double newGPA)` sets the GPA
- `isHonors()` returns `true` if the GPA is 3.5 or higher
- `toString()` returns the student as text

### Course

**Private fields:** `courseName`, `instructor`, `students[]`.

**Constructor:** accepts the course name, the instructor and the array size.

**Methods:**
- `addStudent(Student s, int index)` puts a student into the array
- `courseAverageGPA()` calculates the average GPA
- `highestCreditStudent()` returns the student with the most credits
- `toString()` returns a course summary

**Composition:** a `Course` object contains an array of `Student` objects. The course uses their methods to get GPA and credits.

### Main

`Main` creates five students, sets their GPA and credits, and adds them to a course. It also has three static methods:
- `getTopStudent(Student[] arr)` finds the student with the highest GPA
- `countHonors(Student[] arr)` counts honors students
- `totalCredits(Student[] arr)` sums all credits

## How to Compile and Run

```bash
cd src
javac *.java
java Main
```

## Screenshots

![img.png](docs/screenshots/output.png)

## Reflection

In this assignment I learned how to create classes and objects in Java and how to work with arrays of objects. I practiced using loops and conditions to find the top student, count honors students and sum credits. One challenge was the structure of the code: a method cannot be declared inside another method, so the static methods had to be placed outside `main` but inside the `Main` class.

Encapsulation keeps the data of each object protected, because the fields are private and other classes work with them through methods. OOP makes the program easier to read and change, since each class has its own responsibility.
