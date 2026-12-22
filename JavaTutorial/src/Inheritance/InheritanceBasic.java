package Inheritance;
class Parent{
    private void show(){
        System.out.println("I am in Parent class");
    }
}
class Child extends Parent{
    void display(){
        System.out.println("I am in Child class");
    }
}
class Animal{
    void eat(){
        System.out.println("Eating...");
    }
    void sleep(){
        System.out.println("Sleeping...");
    }
}
abstract class AnimalAbstract{
    abstract void sound();
    void eat(){
        System.out.println("Eating...");
    }
}
// Multilevel Inheritance Example Start

// Hierarchical Inheritance Example Start
class Employee{
    void company(){
        System.out.println("Company: ABC Pvt Ltd");
    }
}
class Developer extends Employee{
    void coding(){
        System.out.println("Coding...");
    }
}
class Tester extends Employee{
    void testing(){
        System.out.println("Testing...");
    }
}
// Hierarchical Inheritance Example End
class Country{
    void countryName(){
        System.out.println("India");
    }
}
class State extends Country{
    void stateName(){
        System.out.println("Maharashtra");
    }
}
class City extends State{
    void cityName(){
        System.out.println("Mumbai");
    }
}
// Multilevel Inheritance Example End

// Multiple Inheritance Example Start
class Father{
    void hieght(){
        System.out.println("Father's height: 6 feet");
    }
}
class Mother{
    void eyes(){
        System.out.println("Mother's eyes: Brown");
    }
}
// class Child extends Father, Mother{ // This line will cause a compilation error because Java does not support multiple inheritance through classes.
//     void features(){
//         System.out.println("Child's features: Inherited from parents");
//     }
// }
// Multiple Inheritance Example End
public class InheritanceBasic {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
         //obj.show(); // This line will cause a compilation error because the show() method in Parent class is private and cannot be accessed by Child class.
        Animal animal = new Animal();
        animal.eat();
        animal.sleep();

        //AnimalAbstract animalabstract = new AnimalAbstrct();// This line will cause a compilation error because we cannot instantiate an abstract class directly.

        // Hierarchical Inheritance Example
        Developer d = new Developer();
        Tester t = new Tester();
        d.company();
        d.coding();
        t.company();
        t.testing();
    }
}

// What is Inheritance in Java?
// Inheritance in Java is an important concept of Object-Oriented Programming (OOP) in which one class acquires the properties (variables) and behaviors (methods) of another class.
// In simple words, inheritance allows one class to reuse the code of another class.
// It is achieved using the extends keyword.

//"Inheritance is an OOP concept in Java that allows one class to acquire the properties and methods of another class using the extends keyword. It promotes code reusability, method overriding, and better code organization."
//Remember: Inheritance represents an IS-A relationship.
//Ex. Dog IS-A Animal.

//2. Why do we use Inheritance in Java?
//Answer: We use inheritance in Java to:
    // Reuse existing code.
    // Reduce code duplication.
    // Achieve method overriding.
    // Make code easier to maintain.
    // Establish an IS-A relationship between classes.

//3. What are the advantages of Inheritance?
//Answer: The main advantages are:
    // Code Reusability: We can reuse parent class methods and variables.
    // Less Code: Reduces duplicate code.
    // Method Overriding: Child classes can provide their own implementation of parent methods.
    // Easy Maintenance: Makes code easier to manage.
    // Extensibility: We can add new functionality to existing classes.

//4. What are the disadvantages of Inheritance?
    // Answer: The disadvantages of inheritance are:
    // Tight Coupling: Child classes depend on parent classes.
    // Complexity: Deep inheritance hierarchies can make code difficult to understand.
    // Less Flexibility: Changes in the parent class may affect child classes.
    // Unnecessary Inheritance: Incorrect inheritance can make code difficult to maintain.
    // Multiple Inheritance Limitation: Java does not support multiple inheritance through classes.

// 5. Which keyword is used to achieve Inheritance in Java?
// Answer: The extends keyword is used to achieve inheritance between classes.

// 6. What is a Parent Class (Superclass)?
// Answer: A parent class, also known as a superclass or base class, is a class whose variables and methods can be inherited by another class.

// 7. What is a Child Class (Subclass)?
// Answer: A child class, also known as a subclass or derived class, is a class that inherits the properties and methods of another class using the extends keyword.

//8. Can a child class access the parent class variables?
// Answer: Yes, a child class can access the accessible variables of its parent class.
// However, private variables cannot be accessed directly.

//9. Can a child class access the parent class methods?
//Answer: Yes, a child class can access the accessible methods of its parent class.

//10. Can a child class access private members of the parent class?
//Answer: No, a child class cannot directly access private variables or methods of its parent class.
//However, it can access private data indirectly through public or protected getter and setter methods provided by the parent class.

//11. Can a child class access protected members of the parent class?
//Answer: Yes, a child class can access protected variables and methods of its parent class.
//Note: Protected members are accessible within the same package and also in subclasses in other packages, subject to Java's protected-access rules.

// 12. Can a child class access default members of the parent class?
// Answer: Yes, but only if the child class is in the same package as the parent class.
// Default members are also called package-private members.

//13 Can a child class access public members of the parent class?
//Yes. A child class can access all public variables and methods of its parent class.

//14. Can we create an object of a parent class?
//Yes. We can create an object of a parent class if it is not an abstract class.

//Important: Abstract class mein normal methods bhi ho sakte hain. Sirf ek abstract method hone par bhi us class ka direct object nahi bana sakte.

//**** Phir Abstract Class ko use kaise karte hain?
//Hum abstract class ko inherit karke uski child class ka object bana sakte hain. */

// "Yes, we can create an object of a parent class if it is a concrete (non-abstract) class because all required method implementations are available. But we cannot create an object of an abstract class because it may contain incomplete methods (abstract methods) that must be implemented by its child class."
// ** Important Abstract class ka reference banana allowed hai:
// Animal a = new Dog(); // Valid

//--------------------------------------------------------------------------
// Level 2: Inheritance Types & Concepts in Java
//--------------------------------------------------------------------------
//1. How many types of Inheritance are supported by Java?
    // Single Inheritance
    // Multilevel Inheritance
    // Hierarchical Inheritance
    // Multiple Inheritance
    // Hybrid Inheritance
//Important: Java classes ke through directly sirf 3 types support karta hai:
    // Single
    // Multilevel
    // Hierarchical

//2. What is Single Inheritance in Java?
//Answer: Single inheritance is a type of inheritance in which a child class inherits from only one parent class. It represents a one-to-one relationship between the parent and child classes.

//3. What is Multilevel Inheritance in Java?
//Answer: Multilevel inheritance is a type of inheritance in which a child class inherits from a parent class, and then another child class inherits from that child class. It represents a chain of inheritance where classes are derived from other derived classes.

//4. What is Hierarchical Inheritance in Java?
//Answer: Hierarchical inheritance is a type of inheritance in which multiple child classes inherit from a single parent class. It represents a one-to-many relationship between the parent class and its child classes.

//5 Why does Java not support Multiple Inheritance through classes?
// Answer: Java does not support multiple inheritance through classes to avoid ambiguity and complexity that can arise when a child class inherits from multiple parent classes that may have methods with the same signature. This can lead to the "Diamond Problem," where it becomes unclear which method implementation should be inherited by the child class. Instead, Java supports multiple inheritance through interfaces, allowing a class to implement multiple interfaces without ambiguity.

//6 10. Can a class implement multiple interfaces?
//Answer: Yes, a class can implement multiple interfaces in Java. This allows a class to inherit the abstract methods from multiple interfaces and provide implementations for them. It enables multiple inheritance of type, allowing a class to have behaviors defined by multiple interfaces without the ambiguity associated with multiple inheritance through classes.

interface GPS{
    void location();
}
interface Bluetooth{
    void connect();
}
interface Wifi{
    void internet();
}
class Car implements GPS, Bluetooth, Wifi{
    public void location(){
        System.out.println("Car location: GPS coordinates");
    }
    public void connect(){
        System.out.println("Car connected via Bluetooth");
    }
    public void internet(){
        System.out.println("Car connected to the internet via Wi-Fi");
    }
}

//7  Can one child class have multiple parent classes in Java?
//Answer: No, a child class cannot have multiple parent classes in Java. Java supports single inheritance for classes, meaning a class can inherit from only one parent class. However, a class can implement multiple interfaces, allowing it to inherit behaviors from multiple sources without the ambiguity associated with multiple inheritance through classes.
class A{

}
class B{

}
// class C extends A, B{ // This line will cause a compilation error because Java does not support multiple inheritance through classes.
//     void display(){
//         System.out.println("I am in class C");
//     }
// }

//8 Can one parent class have multiple child classes?
//Answer: Yes, a parent class can have multiple child classes in Java. This is known as hierarchical inheritance, where multiple child classes inherit from a single parent class. Each child class can have its own unique properties and behaviors while still inheriting the common properties and methods from the parent class.

class shape{
    void draw(){
        System.out.println("Drawing a shape");
    }
}
class Circle extends shape{
    void draw(){
        System.out.println("Drawing a circle");
    }
}
class Square extends shape{
    void draw(){
        System.out.println("Drawing a square");
    }
}
class Triangle extends shape{
    void draw(){
        System.out.println("Drawing a triangle");
    }
}
// 9 Can a child class become a parent class for another class?
//Answer: Yes, a child class can become a parent class for another class in Java. This is known as multilevel inheritance, where a class can inherit from a parent class and then serve as a parent class for another child class. This allows for the creation of a chain of inheritance, where properties and methods can be passed down through multiple levels of classes.

//10 Can an interface extend multiple interfaces?
// Yes
interface Readable{
    void read();
}
interface Writeable{
    void write();
}
interface Document extends Readable, Writeable{
    void save();
}
class File implements Document {

    public void read() {
        System.out.println("Reading file");
    }

    public void write() {
        System.out.println("Writing file");
    }

    public void save() {
        System.out.println("Saving file");
    }
}

// Can an interface extend a class?
// No

// Can an abstract class extend another abstract class?
// Yes

//Can a concrete class extend an abstract class?
// Yes
abstract class Bank{
    abstract void interestRate();
}
class SBI extends  Bank{
    void interestRate(){
        System.out.println("Interest rate is 7%");
    }
}
//Can an abstract class extend a concrete class?
//Yes

//------------------------------------------------
// Level 3: Constructor & Inheritance in Java
//------------------------------------------------
// Constructor inherit nahi hota, lekin child class ka object create hone par parent class ka constructor execute hota hai.

//1. Are constructors inherited in Java?
// NO

//2. What is the role of the super() keyword?
//super() ka use child class ke constructor se parent class ke constructor ko call karne ke liye hota hai.

//3. What is the difference between this() and super()?
//Dono constructors ko call karne ke liye use hote hain, lekin inka purpose different hai.

//this()                                                   super()
//Same class ka constructor call karta hai.                Parent class ka constructor call karta hai.
//Constructor chaining within the same class.              Constructor chaining between parent and child.
//Current class ke doosre constructor ko call karta hai.   Parent class ke constructor ko call karta hai.

//4. Why is super() used in a child class constructor?
//super() ka use parent class ke constructor ko execute karne ke liye hota hai.
//Isse parent class ki initialization pehle ho jaati hai, phir child class ki initialization hoti hai.

// 5. Is calling super() mandatory?
// No, explicitly super() likhna mandatory nahi hai.
// Agar hum constructor mein super() nahi likhte, toh Java automatically no-argument super() insert kar deta hai, provided parent class mein accessible no-argument constructor available ho.

//6. Does Java automatically call the parent class constructor?
//Agar child constructor mein explicitly this() ya super() nahi likha hai, toh Java automatically super() call karta hai.

//7. What happens if the parent class has only a parameterized constructor?
// Agar parent class mein sirf parameterized constructor hai aur default constructor nahi hai, toh child class mein automatically super() call hone par compile-time error aayega.

//8. Can a child class call a parameterized parent constructor?
//Bilkul! Child class super() ke andar arguments pass karke parent ka parameterized constructor call kar sakti hai.

//9. Can we call this() and super() together in the same constructor?
//Ek constructor mein directly this() aur super() dono call nahi kar sakte.

//Lekin ek important baat:
//this() ke through doosra constructor call kar sakte hain, aur doosra constructor parent ka super() call kar sakta hai.

//10. Why must this() or super() be the first statement in a constructor?
//Java mein traditional constructor syntax ke according this() ya super() first statement honi chahiye.
//Java chahta hai ki parent class ki initialization child class ki initialization se pehle complete ho.
//Isliye parent constructor call pehle hona chahiye.

//11. What is constructor chaining in Inheritance?
//Jab ek constructor doosre constructor ko call karta hai, toh use Constructor Chaining kehte hain.
//Inheritance mein child constructor parent constructor ko call karta hai. Is process ko bhi constructor chaining kehte hain.

// 12. In which order are constructors executed in Multilevel Inheritance?
// Multilevel Inheritance mein constructors top-to-bottom (parent to child) order mein execute hote hain.

// 13. Can a parent class constructor be private?
// Yes
// Java mein parent class ka constructor private ho sakta hai.
// Lekin child class us private constructor ko directly access nahi kar sakti.

//14. Can a child class constructor be private?
// Yes
// Child class ka constructor bhi private ho sakta hai.

//15. What happens when a parent class constructor throws an exception?
//Agar parent class ka constructor exception throw karta hai, toh child class ka constructor normally execute nahi hota.

// 16. Can a constructor be overridden?
// No
// Java mein constructors override nahi ho sakte.
// Aisa kyun?
// Method overriding ke liye inheritance ke through same method signature hona zaroori hai.
// Lekin constructors inherit hi nahi hote.
// Isliye constructor overriding possible nahi hai.

// 17. Can a constructor be overloaded in a child class?
// Yes
// Bilkul! Child class mein multiple constructors bana sakte hain, bas unke parameters different hone chahiye.

// 18. What is the execution order of instance variables and constructors in Inheritance?
// Ye bahut important interview question hai.
// Jab child class ka object create hota hai, toh initialization ka order hota hai:
// Parent class ke instance variables initialize hote hain.
// Parent class ke instance initializer blocks execute hote hain.
// Parent class ka constructor execute hota hai.
// Child class ke instance variables initialize hote hain.
// Child class ke instance initializer blocks execute hote hain.
// Child class ka constructor execute hota hai.


// Level 4: Method Overriding & Inheritance
// What is Method Overriding?


// Why do we need Method Overriding?

// What are the rules of Method Overriding?

// What is the difference between Method Overloading and Method Overriding?

// Can we override a static method?

// What is Method Hiding in Java?

// What is the difference between Method Hiding and Method Overriding?

// Can we override a private method?

// Can we override a final method?

// Can we override a public method with a protected method?

// Can we override a protected method with a public method?

// Can we override a method with a different return type?

// What is Covariant Return Type?

// Can an overridden method throw a checked exception?

// Can an overridden method throw an unchecked exception?

// Can an abstract method be overridden?

// Can a child class override a concrete parent class method?

// What happens if a child class does not override a parent class method?

// Can we call the parent class overridden method from the child class?

// What is the use of super.methodName()?

// Can a child class override a method multiple times in its inheritance hierarchy?

// Which method gets executed when a parent reference holds a child object?

// Level 5: Variable & Field Inheritance
// Are variables inherited in Java?

// Can a child class declare a variable with the same name as its parent class?

// What is Variable Hiding?

// What is the difference between Variable Hiding and Method Overriding?

// Can we access a parent class variable using the super keyword?

// Can we access a parent class static variable using the class name?

// Can a child class modify the parent class instance variable?

// Can a final variable be inherited?

// Can a static variable be inherited?

// What happens when parent and child classes have variables with the same name?

// Which variable is accessed when a parent reference holds a child object?

// Can a child class access a private parent class variable directly?

// Can a child class access a parent class variable using a getter method?

// Level 6: Advanced Inheritance Concepts
// What is the super keyword in Java?

// What is the difference between super and this?

// Can we use super.super in Java?

// Can we use the super keyword inside a static method?

// Can we use the super keyword inside a constructor?

// What is the final keyword's role in Inheritance?

// Can a final class be inherited?

// Can an abstract class be inherited?

// What happens if a parent class is declared final?

// What is the difference between Abstract Class Inheritance and Concrete Class Inheritance?

// What is the IS-A relationship in Java?

// How does Inheritance represent an IS-A relationship?

// What is the difference between IS-A and HAS-A relationships?

// What is Upcasting in Java?

// What is Downcasting in Java?

// What is the difference between Upcasting and Downcasting?

// Why is Downcasting required?

// What is the role of instanceof in Inheritance?

// What is ClassCastException?

// Can we downcast a parent object into a child object?

// What happens if we perform invalid Downcasting?

// What is the difference between Compile-Time Binding and Runtime Binding in Inheritance?

// Level 7: Expert Level – Tricky Interview Questions
// Why does Java use single inheritance for classes?

// What is the Diamond Problem in Inheritance?

// How does Java resolve the Diamond Problem?

// Can two interfaces have methods with the same default method signature?

// How can a class resolve conflicting default methods from two interfaces?

// Can a child class inherit a method from two different interfaces?

// What happens if a parent class and an interface have methods with the same signature?

// What happens if a parent class has a static method and a child class declares the same method?

// Can we reduce the visibility of an overridden method?

// Can we increase the visibility of an overridden method?

// Why is the return type allowed to be covariant in Method Overriding?

// Can a parent class reference access child-specific methods?

// Why can't we access child-specific methods using a parent reference directly?

// What is the difference between Reference Type and Object Type?

// How does Dynamic Method Dispatch work in Inheritance?

// How does JVM decide which overridden method to execute?

// What is the role of Runtime Polymorphism in Inheritance?

// Can Inheritance cause tight coupling?

// Why is Composition sometimes preferred over Inheritance?

// What is the fragile base class problem?

// What is the Liskov Substitution Principle in the context of Inheritance?

// What happens when a child class overrides a method but changes its expected behavior?

// Can we inherit from a class whose constructor is not accessible?

// Can a nested class extend its outer class?

// Can a class extend itself directly or indirectly?

// What is a cyclic inheritance error?

// Can an enum class be inherited?

// Can a record class extend another class?

// Can a sealed class control which classes inherit it?

// What are sealed, non-sealed, and permits in Java Inheritance?

// Level 8: Output-Based Questions (Most Important)
// इन questions में interviewer आपको Java code देगा और output पूछेगा।

// Parent and Child class constructor execution order.

// Multilevel Inheritance constructor execution order.

// Parent and Child class methods with the same name.

// Parent and Child class variables with the same name.

// Method Overriding with Parent reference and Child object.

// Static method hiding output-based question.

// Private method in Parent and Child classes.

// Final method overriding compilation error.

// Parent class parameterized constructor execution.

// Constructor chaining using this() and super().

// Method Overriding with Covariant Return Type.

// Method Overriding with Exception Handling.

// Upcasting and Downcasting output.

// Invalid Downcasting and ClassCastException.

// instanceof with Parent and Child classes.

// Multilevel Inheritance with overridden methods.

// Variable hiding with static and non-static variables.

// Parent class reference calling an overridden method.

// Super keyword accessing parent class variables and methods.

// Abstract class and concrete child class output.

// Multiple interfaces with default methods.

// Parent class static block and child class static block execution.

// Parent and child instance initialization block execution.

// Method Overriding with overloaded methods.

// Dynamic Method Dispatch in Multilevel Inheritance.

// Level 9: Real-World & Scenario-Based Questions
// How would you implement Employee and Manager Inheritance?

// How would you implement Animal and Dog Inheritance?

// How would you design a Vehicle and Car Inheritance hierarchy?

// How would you implement a Banking System using Inheritance?

// How would you implement an Account and SavingsAccount hierarchy?

// How would you reuse common functionality using Inheritance?

// When should you avoid using Inheritance?

// How would you design a hierarchy for different types of users?

// How would you prevent a class from being inherited?

// How would you allow only selected classes to inherit a parent class?

// How would you design a reusable base class?

// How would you handle common functionality in a Multilevel Inheritance hierarchy?

// What problems can occur if a parent class method is changed?

// How would you avoid unnecessary Inheritance in a large application?

// How would you decide between Inheritance and Composition in a real project?