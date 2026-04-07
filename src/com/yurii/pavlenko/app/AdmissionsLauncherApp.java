package com.yurii.pavlenko.app;

import com.yurii.pavlenko.person.student.Student;

/**
 * Entry point for demonstrating the admissions registration process.
 */
public class AdmissionsLauncherApp {

    public static void main(String[] args) {
        // Creating the Student object triggers the constructor chain: Person -> Student
        new Student("Betty");
    }
}