# Admissions Office: Constructor Execution Order (JavaBasics_Task_302_V0.1)

## 📖 Description
In Java, object initialization follows a strict "top-down" approach within an inheritance hierarchy. This project demonstrates this mechanism through a University Admissions scenario. When a `Student` object is instantiated, the `super()` call ensures that the `Person` constructor finishes its execution before the `Student` constructor proceeds. This guarantees that all inherited state is properly established before the subclass adds its own logic, maintaining architectural integrity.

## 📋 Requirements Compliance
- **Hierarchical Initialization**: Explicitly used `super(studentName)` as the first line of the subclass constructor.
- **Traceable Output**: Implemented console logging in both constructors to verify the execution sequence.
- **Inheritance Mapping**: Established a clear relationship where `Student` extends `Person`.
- **Professional Packaging**: Organized code into `person` and `app` packages for modularity.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Constructor Chaining, Object Lifecycle)

## 🏗️ Implementation Details
- **Person**: The foundational class representing the human entity.
- **Student**: The specialized class representing the enrolled student.
- **AdmissionsLauncherApp**: The bootstrap class that initiates student registration.

## 📋 Expected result
```text
Person created: Betty
Student created: Betty
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_302/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── AdmissionsLauncherApp.java
    │                 └── person/
    │                     ├── student/
    │                     │   └── Student.java
    │                     └── Person.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.person.student.Student;

public class AdmissionsLauncherApp {

    public static void main(String[] args) {

        new Student("Betty");
    }
}
```
```java
package com.yurii.pavlenko.person;

public class Person {

    public Person(String humanName) {
        System.out.println("Person created: " + humanName);
    }
}
```
```java
package com.yurii.pavlenko.person.student;

import com.yurii.pavlenko.person.Person;

public class Student extends Person {

    public Student(String studentName) {

        super(studentName);

        System.out.println("Student created: " + studentName);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
