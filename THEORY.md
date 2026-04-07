## Problems and limitations of inheritance.

### 1. Inheritance Limitations in Java

**Only Single Class Inheritance.** In Java, a class can inherit from only one other class. This is called **single inheritance**. For example, you can:

```java
class Animal { }
    class Dog extends Animal { }
```

But you can't:

```java
class Animal { }
class Robot { }
    // **ERROR!** Java doesn't support multiple class inheritance
    class RoboDog extends Animal, Robot { }
```

If you try to declare such a class, the compiler will report: **"class RoboDog cannot extend multiple classes"**. Why is that? Because multiple inheritance leads to ambiguities: if both parents have a method with the same signature, which one should you use? This is the famous "diamond problem."

You can implement as many interfaces as you like in Java, but we haven't covered them yet. We'll talk about them later.

Constructors are not inherited. Even if you have a parent class with a convenient constructor, this constructor won't automatically appear in the child class. You must explicitly call the parent's constructor using super(...) in the child class's constructor.

Private members are not inherited. All private fields and methods of the parent are not accessible in the child class. They exist "inside" the object, but they can't be accessed directly.

### 2. Problems of Fragile Hierarchy

Tight Coupling Between Classes. When you create a class hierarchy, subclasses become tightly coupled to the parent class. If you change the base class, it can affect (or even break) all its subclasses. Imagine you have an Animal class that inherits Dog, Cat, Bird, and a dozen others. If you change the structure of Animal (for example, by adding a new required parameter to the constructor), you'll have to go through all the child classes and update their code. This is especially painful in large projects.

The "Broken" Inheritance Problem. Sometimes, a subclass can accidentally change the behavior expected by its base class. For example, a parent class calls its method within another method, and the subclass overrides that method and changes its logic. As a result, the parent class starts to behave differently than expected.

```java
class Animal {
    void makeSound() {
    System.out.println("Some sound");
    }
    void sleep() {
    System.out.println("Animal is going to sleep...");
    makeSound(); // The parent calls its own method
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
    System.out.println("Woof!");
    }
}

public class Main {
    public static void main(String[] args) {
    Animal a = new Dog();
    a.sleep();
    }
}
```

**What will the program output?**

```
Animal is going to sleep...
Woof!
```

The parent class expected **makeSound()** to be its own implementation, but in fact, the subclass's version is called! This can lead to unexpected bugs if the subclass overrides the method with different logic.

### 3. Fragile Base Class Problem

This is a real problem in large projects. If you change a base class (for example, adding a field or changing a method implementation), you risk breaking the behavior of all subclasses. Sometimes this isn't immediately apparent, and finding such a bug can take hours or even days.

Illustration: Let's say you have a Shape class with a draw() method. You decide to add a new drawShadow() method to Shape, which calls draw(). But one of the subclasses (Circle) overrides draw(), and now calling drawShadow() on Circle may cause unexpected behavior.

### 4. Tight Coupling and Difficulty in Refactoring

When classes are coupled through inheritance, a change in one class can affect the entire chain of dependencies. This makes the code less flexible and makes refactoring and extension difficult. Sometimes, entire hierarchies have to be rewritten to add new functionality.

**Real-World Example**

```java
class Vehicle { /* ... */ }
    class Car extends Vehicle { /* ... */ }
    class Bicycle extends Vehicle { /* ... */ }
    class Bus extends Vehicle { /* ... */ }
```

Suddenly a requirement comes in: "Let's add an electric scooter!" But an electric scooter is both a means of transportation and a gadget. What to do? If you start expanding the hierarchy to accommodate all the new entities, it will quickly become unmanageable.

### 5. The Problem of Reusing Code Without Logical Relationships

Very often, novice (and not only) programmers use inheritance to reuse code, even if there is no "is-a" relationship between classes. This leads to incorrect design.

**Example of Incorrect Inheritance**

```java
class DatabaseUtils {
    void connect() { /* ... */ }
    void disconnect() { /* ... */ }
}

    class User extends DatabaseUtils { // User is not a database utility!
    String name;
    }
```

A better approach is to use composition: make **DatabaseUtils** a separate class and call its methods from the right places, rather than inheriting from it.

### 6. Alternatives to Inheritance

#### Composition (**has-a**)

If an object "contains" another object, use composition. For example, the **Car** class might have an **Engine** field:

```java
class Engine { /* ... */ }

    class Car {
    private Engine engine;
    // ...
    }
```

#### Delegation

Instead of extending a class, delegate the task to another object. This maintains flexibility and reduces coupling between components.

#### Interfaces

In Java, a class can implement any number of interfaces. This allows for flexible combinations of behavior without a rigid hierarchy. We'll return to interfaces later.

#### When should you use inheritance?

Use inheritance only if there is a clear "is-a" relationship between classes:

- Cat is an animal (**Cat extends Animal**)
- Circle is a shape (**Circle extends Shape**)
- Administrator is a user (**Admin extends** **User**)

Don't use inheritance just for code reuse—that's what composition and delegation are for.

### 7. Some Practical Examples

#### Example: Overly Complex Hierarchy

```java
class Animal { }
    class Mammal extends Animal { }
        class Cat extends Mammal { }
            class PersianCat extends Cat { }
                class SuperPersianCat extends PersianCat { }
```

If your hierarchy goes deeper than three levels, consider whether it's time to stop. Hierarchies that are too deep make code difficult to understand and maintain.

#### Example: Flat Hierarchy

```java
class Animal { }
    class Cat extends Animal { }
    class Dog extends Animal { }
    class Bird extends Animal { }
    class Fish extends Animal { }
    class Spider extends Animal { }
    class Platypus extends Animal { }
    class Dragon extends Animal { }
```

If you have dozens of subclasses, each differing in only one method, you might want to use interfaces or composition.

### 8. Common Mistakes When Using Inheritance

**Error #1: Inheritance without an "is-a" relationship.**

If the subclass isn't actually a type of the parent, the architecture becomes unnatural and quickly gets out of control. For example, the **User** class should not inherit from **DatabaseUtils**, even if it seems "convenient."

**Error #2: Overriding Methods with a Changed Contract.**

If you override a method and change its logic so that it no longer meets the parent's expectations, this will lead to unexpected errors. For example, if the base class expects the **draw()** method to draw a shape, but in a subclass it suddenly starts performing dangerous side effects, this is a disaster.

**Error #3: Deep or Overly Flat Hierarchies.**

A hierarchy that is too deep makes code difficult to understand; one that is too flat leads to duplication.

**Error #4: Trying to circumvent language limitations.**

Attempts to implement multiple inheritance using hacks (copy-paste, "utility" superclasses), which leads to chaos.

**Error #5: Blindly using inheritance for code reuse.**

This often leads to unexpected relationships between classes, complicating testing and maintenance. Use composition and delegation.
