package com.yurii.pavlenko.person.student;

import com.yurii.pavlenko.person.Person;

/**
 * Subclass representing a student, inheriting from Person.
 */
public class Student extends Person {

    /**
     * Constructs a Student by explicitly calling the parent constructor first.
     * @param studentName the name of the student.
     */
    public Student(String studentName) {
        // Must be the first statement to initialize the 'Person' part of the object
        super(studentName);

        // Subsequent initialization for the 'Student' part
        System.out.println("Student created: " + studentName);
    }
}