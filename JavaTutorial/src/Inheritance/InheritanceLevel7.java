package Inheritance;

import java.util.ArrayList;

//Example 1: Two interfaces having the same default method
interface Camera{
    default void start(){
        System.out.println("Camera is starting");
    }
}
interface MusicPlayer{
    default void start(){
        System.out.println("Music Player is starting");
    }
}
class Smartphone implements Camera, MusicPlayer{
    @Override
    public void start(){
        //Solution 1: Override the conflicting method
        Camera.super.start();
        MusicPlayer.super.start();
        System.out.println("Smartphone is ready");
        //System.out.println("Smartphone is starting");
    }
}
public class InheritanceLevel7 {
    public static void main(String[] args){
        Smartphone s = new Smartphone();
        s.start();
    }
}
//Question 1. Why does Java use Single Inheritance for classes?
// "Java supports single inheritance for classes because it helps avoid complexity and ambiguity associated with multiple inheritance, especially the Diamond Problem.
// In multiple inheritance, a child class may inherit methods with the same signature from multiple parent classes, creating confusion about which implementation should be executed.
// To avoid this ambiguity, Java allows a class to extend only one class.
// However, Java supports multiple inheritance through interfaces, which provides flexibility while maintaining clarity."

//Question 2. What is the Diamond Problem in Inheritance?
// "The Diamond Problem is an ambiguity problem that occurs in multiple inheritance when a child class inherits the same method from two different parent classes that share a common ancestor.
// The main problem is that the child class may not know which parent's implementation should be executed.
// Java avoids this problem by not supporting multiple inheritance through classes.
// However, Java allows multiple inheritance through interfaces. If two interfaces provide default methods with the same signature, the implementing class must override that method to resolve the conflict."

//Question 3 How does Java resolve the Diamond Problem?
//Java Diamond Problem ko mainly do ways se handle karta hai:
// Classes ke through: Java multiple inheritance of classes allow hi nahi karta.
// Interfaces ke through: Agar multiple interfaces mein same default method ho, toh implementing class ko conflict resolve karna padta hai.
//Solution 1: Override the conflicting method
//Solution 2: Using InterfaceName.super.methodName()
// Suppose hume apni class mein Camera aur MusicPlayer dono ka existing default method use karna hai.
// Toh hum InterfaceName.super.methodName() use kar sakte hain.
// "Java resolves the Diamond Problem in two ways.
// First, Java does not support multiple inheritance through classes, which avoids ambiguity between parent class implementations.
// Second, Java supports multiple inheritance through interfaces. If two interfaces provide conflicting default methods with the same signature, the implementing class must override that method to resolve the conflict.
// Inside the overridden method, we can explicitly invoke a particular interface's default implementation using InterfaceName.super.methodName().
// This gives the developer control over which implementation should be executed."

//Question 4 Can two interfaces have methods with the same default method signature?
// Yes, two interfaces can have default methods with the same method signature in Java.
// Lekin problem tab aati hai jab ek class dono interfaces ko implement karti hai.
// Agar dono interfaces mein same signature ka default method hai, toh implementing class ko method override karke conflict resolve karna padta hai.

// "Yes, two interfaces can have default methods with the same method signature in Java.
// However, if a class implements both interfaces, it must override the conflicting default method to resolve the ambiguity.
// Inside the overridden method, we can call a specific interface's default implementation using InterfaceName.super.methodName().
// On the other hand, if both interfaces contain the same abstract method signature, a single implementation in the implementing class is sufficient to satisfy both interfaces."

//Question 5 How can a class resolve conflicting default methods from two interfaces?
//Interview Tip: InterfaceName.super ka use interface ke default method ko explicitly call karne ke liye hota hai.

// "A class can resolve conflicting default methods from two interfaces by overriding the conflicting method.
// Inside the overridden method, it can provide its own implementation or explicitly invoke a particular interface's default implementation using InterfaceName.super.methodName().
// It can also invoke default methods from both interfaces if required.
// Additionally, if one interface extends another and overrides its default method, the more specific interface implementation takes precedence.
// This mechanism helps Java avoid ambiguity in multiple interface inheritance."

//Question 6 Can a child class inherit a method from two different interfaces?
//Yes, a child class can inherit methods from two different interfaces in Java.
// "Yes, a child class can inherit methods from two different interfaces because Java supports multiple inheritance through interfaces.
// If both interfaces contain different methods, the implementing class must implement both methods.
// If both interfaces contain the same abstract method signature, a single implementation in the child class is sufficient to satisfy both interfaces.
// However, if both interfaces provide conflicting default methods with the same signature, the child class must override that method to resolve the ambiguity.
// Therefore, Java supports multiple inheritance through interfaces while providing rules to handle method conflicts."

//Question 7 What happens if a parent class and an interface have methods with the same signature?
// Java mein agar ek parent class aur ek interface mein same method signature ka method hai, toh generally Parent Class ka method Interface ke default method se priority leta hai.
// Is rule ko kehte hain:
// Class Wins Over Interface Rule.

// "In Java, if a parent class and an interface provide an instance method with the same signature, the parent class method takes precedence over the interface's default method.
// This rule is known as the Class Wins Over Interface rule.
// The child class can still override the method and provide its own implementation.
// However, if the parent class contains an abstract method and the interface provides a default method with the same signature, the child class must implement the abstract method.
// This mechanism helps Java maintain predictable method resolution in multiple inheritance scenarios."

//Question 8 What happens if a parent class has a static method and a child class declares the same method?
//Jab Parent class mein koi static method hota hai aur Child class bhi same method signature ka static method declare karti hai, toh Java mein ise Method Hiding kehte hain.
//Is situation mein method overriding nahi hoti.
//Important difference:
    // Instance methods → Method Overriding.
    // Static methods → Method Hiding.
// "When a parent class has a static method and a child class declares a static method with the same signature, Java performs method hiding instead of method overriding.
// Static methods belong to classes rather than objects.
// Therefore, the method to be executed is determined by the reference type or class name, not by the actual object type.
// For example, if a parent class reference holds a child class object and we call a hidden static method through that reference, the parent class's static method is executed.
// This is different from method overriding, where the actual object type determines which method implementation is executed at runtime."

//Question 9 Can we reduce the visibility of an overridden method?
// No, Java mein overridden method ki visibility reduce nahi kar sakte.
// Visibility ka matlab hota hai ki kisi method ko kaun access kar sakta hai.
//Java mein mainly 4 access levels hote hain:
    // private
    // Default (no modifier)
    // protected
    // public
// Jab Child class Parent class ke method ko override karti hai, toh Child method ki visibility Parent method ke equal ya usse greater honi chahiye.
// Lekin visibility kam nahi kar sakte.
// Parent Method           Child Method            Result
// Public                  Public                  Valid
// Public                  Protected               Invalid
// Public                  Default                 Invalid
// Protected               Public                  Valid
// Protected               Protected               Valid
// Protected               Default                 Invalid
// Default                 Protected               Valid
// Default                 Public                  Valid
// Private                 Public                  Separate method, not overriding
// "No, we cannot reduce the visibility of an overridden method in Java.
// The overriding method in the child class must have the same or wider access level than the overridden method in the parent class.
// For example, if the parent method is public, the child method cannot be protected or default.
// However, we can increase visibility. For example, we can override a protected method with a public method.
// This restriction ensures that the child class does not reduce the accessibility of inherited functionality."

//Question 10 Can we increase the visibility of an overridden method?
//Yes! Java mein hum overridden method ki visibility increase kar sakte hain.
// Jab Child class Parent class ke method ko override karti hai, toh Child method ka access level Parent method ke equal ya greater hona chahiye.
//Simple words mein:
    // Parent ka method protected hai toh Child usse public bana sakta hai.
    // Parent ka method default hai toh Child usse protected ya public bana sakta hai.
    // Parent ka method public hai toh Child ko public hi rakhna padega.
// "Yes, Java allows us to increase the visibility of an overridden method in a child class.
// The overriding method must have the same or a wider access level than the overridden method in the parent class.
// For example, a protected method in the parent class can be overridden as a public method in the child class.
// Similarly, a default-access method can be overridden as protected or public.
// However, we cannot increase the visibility of a public method because public is the highest access level in Java.
// This rule ensures that the child class maintains or improves the accessibility contract of the parent class."

//Remember these points:
    // Visibility increase is allowed.
    // Visibility decrease is not allowed.
    // Default → Protected → Public is valid.
    // Protected → Public is valid.
    // Public → Public is valid.
    // Private methods cannot be overridden.
    // Static methods are hidden, not overridden.
    // Interface abstract methods must be implemented as public methods.
//Question 11 Why is the return type allowed to be covariant in Method Overriding?
// 1. Concept samjho
// Java mein jab child class parent class ke method ko override karti hai, toh child class method ka return type parent method ke return type ka subclass ho sakta hai.
// Is concept ko Covariant Return Type kehte hain.
//Parent method agar Animal return karta hai, toh child class overridden method Dog return kar sakta hai, kyunki Dog, Animal ka child hai.
class Animal2{
    Animal2 getAnimal(){
        return new Animal2();
    }
}
class Dog2 extends  Animal2{
    @Override
    Dog2 getAnimal(){
        return new Dog2();
    }
}
// "Covariant return type means that while overriding a method, a child class can return a more specific subtype of the return type declared in the parent class.
// For example, if the parent method returns Animal, the overridden method in the child class can return Dog because Dog is a subclass of Animal.
// It provides more flexibility and reduces unnecessary typecasting."

//Question 12 Can a parent class reference access child-specific methods?
//1. Concept samjho
// Haan, parent reference child object ko point kar sakta hai, lekin parent reference directly child-specific methods access nahi kar sakta.
class Vehicle2{
    void start(){
        System.out.println("Vehicle stared");
    }
}
class Bike extends  Vehicle2{
    void kickStart(){
        System.out.println("Bike kick started");
    }
}
// Vehicle2 v = new Bike();
// v.start();
// v.kickStart() //Compilation error

// "Yes, a parent class reference can hold a child class object, but it cannot directly access child-specific methods.
// The reason is that Java checks method accessibility using the reference type at compile time.
// For example, if Vehicle reference holds a Bike object, we can access Vehicle methods, but we cannot directly access Bike-specific methods."

//Question 13: Why can't we access child-specific methods using a parent reference directly?
// 1. Concept samjho
// Iska main reason hai Compile-Time Type Checking.
// Java compiler reference type check karta hai, object type nahi, jab method ki accessibility verify karni hoti hai.
class Employee2{
    void work(){
        System.out.println("Employee is working");
    }
}
class Manager extends Employee2{
    void conductMeeting(){
        System.out.println("Manager conducting meeting");
    }
}
// Employee2 e = new Manager();
// e.work();
// e.conductMeeting();//Error Compiler Employee reference dekhega.
//Employee class mein conductMeeting() available nahi hai, isliye compilation error aayega

//"Java performs compile-time method accessibility checking based on the reference type.
// Even if the actual object belongs to a child class, the compiler only allows methods declared in the reference type or its parent hierarchy.
// That's why child-specific methods cannot be accessed directly through a parent reference."
//Important point Agar child-specific method access karna hai toh downcasting use kar sakte hain:

// if(e instanceof Manager){
//     Manager m = (Manager)e;
//     m.conductMeeting();
// }

//Question 14 : What is the difference between Reference Type and Object Type?
//Reference Type: Variable kis class ke reference se declare hua hai.
//Object Type: Actually memory mein kis class ka object create hua hai.

//"Reference type is the type of reference variable declared in Java, whereas object type is the actual class of the object created at runtime.
// Reference type determines which methods can be accessed at compile time, while object type determines which overridden method will execute at runtime."

//Question 15 : How does Dynamic Method Dispatch work in Inheritance?
// Concept samjho
// Dynamic Method Dispatch Java ka mechanism hai jisme overridden method ka execution runtime par decide hota hai.
//Matlab parent reference child object ko hold kar raha hai, toh overridden method child class ka execute hoga.
class Payment2{
    void pay(){
        System.out.println("Genric payment");
    }
}
class UpiPayment extends Payment2{
    @Override
    void pay(){
        System.out.println("Payment using UPI");
    }
}
class CardPayment extends Payment2{
    @Override
    void pay(){
        System.out.println("Payment using card");
    }
}
// Payemtn2 p;
// p = new UpiPayment();
//         p.pay();
// p = new CardPayment();
//         p.pay();

// "Dynamic Method Dispatch is a mechanism in Java where a call to an overridden method is resolved at runtime rather than compile time.
// The JVM determines which implementation to execute based on the actual object type, not the reference type.
// It is one of the important mechanisms behind runtime polymorphism."

//Question 16: How does JVM decide which overridden method to execute?
//JVM actual object type ko check karta hai aur uske according overridden method execute karta hai.
class Notification{
    void send(){
        System.out.println("Sending Notification");
    }
}
class EmailNotification extends Notification{
    @Override
    void send(){
        System.out.println("Sending Email");
    }
}
class SmsNotification extends Notification{
    @Override
    void send(){
        System.out.println("Sending SMS");
    }
}
// Notification n = new EmailNotification();
// n.send();
// "JVM decides which overridden method to execute based on the actual runtime object type.
// When a method is called using a parent reference, Java performs dynamic method dispatch and selects the most specific applicable overridden implementation in the object's class hierarchy."

//Question 17:  What is the role of Runtime Polymorphism in Inheritance?
//Concept samjho
// Runtime polymorphism ka matlab hai ek parent reference different child objects ko hold kar sakta hai aur har object apna specific behavior perform kar sakta hai.
class Shape{
    void draw(){
        System.out.println("Drawing Shape");
    }
}
class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing Circle");
    }
}
class Rectangle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing Rectangle");
    }
}
// Shape s;
//         s = new Circle();
//         s.draw();
//         s = new Rectangle();
//         s.draw();

// "Runtime polymorphism allows a parent class reference to represent different child class objects.
// The actual object's overridden method is executed at runtime.
// It helps us write flexible and loosely coupled code because we can work with parent types instead of depending on specific child classes."

//Quetino 18: Can Inheritance cause tight coupling?
// Yes, inheritance tight coupling create kar sakti hai.
// Jab child class parent class ke implementation aur behavior par heavily dependent hoti hai, toh parent class mein changes karne se child class ka behavior bhi affect ho sakta hai.

class Account{
    double calculateIntrest(){
        return 5.0;
    }
}
class SavingAccount extends Account{
    void showIntrest(){
        System.out.println(calculateIntrest());
    }
}
// SavingsAccount account = new SavingsAccount();
// account.showInterest();

// "Yes, inheritance can create tight coupling because a child class is strongly dependent on its parent class.
// Changes in the parent class can unexpectedly affect child classes.
// Therefore, inheritance should be used only when there is a genuine IS-A relationship and the child class can properly follow the parent's contract."

//Question 19: Why is Composition sometimes preferred over Inheritance?
// Concept samjho
// Composition ka matlab hai ek class ke andar doosri class ka object use karna.
// Inheritance = IS-A relationship.
// Composition = HAS-A relationship.

// "Composition is sometimes preferred over inheritance because it provides loose coupling and greater flexibility.
// In inheritance, a child class is tightly dependent on the parent class.
// In composition, we achieve code reuse by using objects of other classes.
// It also makes it easier to change or replace dependencies without affecting the entire class hierarchy."

//Question 20: What is the Fragile Base Class Problem?
// Concept samjho
// Fragile Base Class Problem tab hota hai jab parent class mein koi change karne se child class ka behavior unexpectedly break ho jata hai.
// Child class parent ke internal implementation par depend kar rahi hoti hai.

class CustomList extends ArrayList<String>{
    @Override
    public boolean add(String value){
        System.out.println("Adding " + value);
        return super.add(value);
    }
}
// CustomList list = new CustomList();
//         list.add("Java");
//         list.add("Spring");

// "The Fragile Base Class Problem occurs when changes in a parent class unexpectedly break the behavior of its subclasses.
// This happens because subclasses may depend on the internal implementation details of the parent class.
// It is one of the reasons why deep inheritance hierarchies can become difficult to maintain."

//Question 21:  What is the Liskov Substitution Principle in the context of Inheritance?
//Concept samjho
//Liskov Substitution Principle SOLID principles ka ek important principle hai.
// Iska meaning hai:
// Child class ka object parent class ke object ki jagah use karne par program ka expected behavior break nahi hona chahiye.
class Bird{
    void eat(){
        System.out.println("Bird is eating");
    }
}
class Spparow extends Bird{
    void fly(){
        System.out.println("Spparow is flying");
    }
}
// Bird bird = new Sparrow();
// bird.eat();
// "Liskov Substitution Principle states that objects of a child class should be replaceable wherever objects of the parent class are expected without breaking the correctness of the program.
// In simple words, a child class should honor the behavior and contract of its parent class."

//Question 22: What happens when a child class overrides a method but changes its expected behavior?
// Concept samjho
// Agar child class parent method ko override karke uska expected behavior change kar deti hai, toh Liskov Substitution Principle violate ho sakta hai.
class BankAccount{
    void withdraw(double amount){
        System.out.println("Withdrwing " +amount);
    }
}
class ReadOnlyAccount extends BankAccount{
    @Override
    void withdraw(double amount) {
        throw new UnsupportedOperationException(
            "Withdrawal not allowed"
        );
    }
}
// BankAccount account = new ReadOnlyAccount();
// account.withdraw(1000);

// "If a child class overrides a parent method but changes its expected behavior, it can violate the Liskov Substitution Principle.
// This means the child class may not be safely substitutable for its parent class.
// It can introduce unexpected exceptions or incorrect application behavior."

//Question 23: Can we inherit from a class whose constructor is not accessible?
// Concept samjho
// Answer hai: It depends on the constructor's access modifier.
// Java mein constructor inherit nahi hota, lekin child class constructor ko parent constructor call karna hota hai.
//Different access modifiers:
    // public – accessible everywhere.
    // protected – accessible in subclasses.
    // default – same package mein accessible.
    // private – directly accessible nahi hota.

// "Constructor accessibility determines whether a subclass can invoke the parent constructor.
// A private constructor cannot be directly accessed by a child class.
// However, a class can still extend a parent class with a private constructor if an accessible constructor chain is available, such as a protected or public constructor that invokes the private constructor internally."
// Private constructor ka matlab ye nahi ki class ko inherit karna absolutely impossible hai.
// Accessible constructor chain important hai.

//Question 24: Can a nested class extend its outer class?
// Yes, Java mein nested class apni outer class ko extend kar sakti hai.
// Lekin ek important condition hai: non-static inner class ko instantiate karne ke liye outer class ka object required hota hai.
class Computer{
    void showComputer(){
        System.out.println("Computer class");
    }
    class Laptop extends Computer{
        void showLaptop(){
            System.out.println("Laptop class");
        }
    }
}
// Computer computer = new Computer();
// Computer.Laptop laptop = computer.new Laptop();
//         laptop.showComputer();
//         laptop.showLaptop();

//"Yes, a nested class can extend its enclosing class in Java.
// There is no restriction that prevents a nested class from inheriting its outer class.
// However, if it is a non-static inner class, we need an instance of the outer class to create its object."

//Question 25: Can a class extend itself directly or indirectly?
// Concept samjho
// No, Java mein class khud ko directly ya indirectly extend nahi kar sakti.
// "No, a Java class cannot extend itself either directly or indirectly.
// Java does not allow circular inheritance because it creates an invalid class hierarchy and makes the inheritance relationship ambiguous."

//Question 26: Can an Enum class be inherited?
// Concept samjho
// No, Java enum ko kisi doosri class se extend nahi kar sakte.
// Enum internally java.lang.Enum class ko extend karta hai.
// Java mein class multiple classes extend nahi kar sakti, isliye enum ko kisi additional class ko extend karne ki permission nahi hai.

// "No, an enum cannot extend another class because every enum implicitly extends java.lang.Enum.
// However, an enum can implement one or more interfaces.
// This allows enums to provide custom behavior while maintaining type safety."

//Question 27:  Can a Record class extend another class?
// Concept samjho
// No, Java record kisi doosri class ko extend nahi kar sakta.
// Every record implicitly extends java.lang.Record.
// Lekin record interfaces implement kar sakta hai.

//Question 28: Can a sealed class control which classes inherit it?
// Yes! Java 17 se sealed classes officially available hain.
// Sealed class control kar sakti hai ki kaunsi specific classes usko extend kar sakti hain.
// Iske liye sealed aur permits keywords use hote hain.
sealed class Vehicle3 permits Car3,Bike3{

}
final class Car3 extends Vehicle3{

}
final class Bike3 extends  Vehicle3{

}
// Vehicle v = new Car();
//         System.out.println(v.getClass().getSimpleName());
// Yahan sirf Car aur Bike ko Vehicle extend karne ki permission hai.
// Agar koi third class Truck extend karne ki koshish karegi, toh compilation error aayega.

// "Yes, a sealed class restricts which classes are allowed to extend it.
// We use the sealed keyword along with the permits clause to explicitly specify the permitted subclasses.
// It provides better control over inheritance and helps create a well-defined class hierarchy."

//Question 29: What are sealed, non-sealed, and permits in Java Inheritance?
//Java mein sealed class hierarchy ko control karne ke liye three important concepts hain:
    // sealed
    // non-sealed
    // permits
//Saath mein final bhi important hai.
// "In Java, sealed classes provide controlled inheritance.
// The sealed keyword restricts which classes can extend a parent class.
// The permits keyword specifies the allowed subclasses.
// Every permitted subclass must declare one of three options: final, sealed, or non-sealed.
// Final prevents further inheritance, sealed continues restricted inheritance, and non-sealed allows unrestricted inheritance."