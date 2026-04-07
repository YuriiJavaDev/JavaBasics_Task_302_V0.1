### You're creating a system for a university admissions office that tracks the journey of each new student from a simple applicant to a full-fledged student.

#### - Start with a Person class with a Person(String humanName) constructor, which prints "Person created: [person's name]" when the object is created.

#### - Next, create a Student class that will inherit from Person. When a student enrolls, they are first registered as a person and then as a student. Therefore, in the Student(String studentName) constructor, call the parent constructor with super(studentName) as the very first action. Then, add the printout "Student created: [student's name]".

#### - In your main method, create a Student object, for example, named "Betty." Before running the code, consider the order and what exactly will be printed. This example clearly demonstrates how constructors in the inheritance hierarchy work together to ensure proper object initialization at each level.

```java
public class Solution {
    public static void main(String[] args) {
        // Create a Student object.
        // Order of output:
        // 1) The Person constructor is executed first (via super), then
        // 2) The Student constructor.
        Student elena = new Student("Betty");
    }
}
```
