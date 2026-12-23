package Inheritance;
class Vehicle{
    String brand = "Toyota";
    void start(){
        System.out.println("Vechicle is starting");
    }
}
class Car extends  Vehicle{
    String brand = "BMW";
    void display(){
        System.out.println(super.brand);
        super.start();
    }
}
class Employee{
    String name = "Rahul";
    void work(){
        System.out.println("Employe is working");
    }
}
class Developer extends  Employee{
    String name = "Sumit";
    void display(){
        System.out.println(this.name);
        System.out.println(super.name);
    }
    void writeCode(){
        System.out.println("Developer is wrting code");
    }
}
class WebDeveloper extends  Developer{
    String name ="WebDeveloper";
    WebDeveloper(){
        super.name = "WebDevelper";
    }
    void display(){
        System.out.println(this.name);
        System.out.println(super.name);
        //super.super.display();
    }
    static void displaystatic(){
        //System.out.println(super.name); //no error
    }
}
abstract class Payment {
    abstract void pay();
}
class UpiPayment extends Payment {
    @Override
    void pay(){
        System.out.println("Payment through UPI");
    }
}
//IS-A
class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    void brak(){
        System.out.println("Dog is barking");
    }
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends  Animal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
//Has-A
class Engine{
    void strat(){
        System.out.println("Engine stared");
    }
}
class Car2{
    Engine engine = new Engine();
    void startCar(){
        engine.strat();
        System.out.println("Car Sarted");
    }
}
class Calculator{
    void add(int a , int b){
        System.out.println(a+b);
    }
    void add(int a, int b, int c){
        System.out.println(a+b+c);
    }
}
public class InheritanceLevel6 {
    public static  void main(String[] args){
        //Car c = new Car();
        //c.display();
        //Developer d = new Developer();
        //d.display();
        //UpiPayment p = new UpiPayment();
        //p.pay();
        // Dog d = new Dog(); // Is-A Relation
        // d.eat();
        // d.brak();
        // Car2 c = new Car2();
        // c.startCar();
        // Animal a = new Dog(); //Upcasting
        // a.eat();

        // Dog d = (Dog) a; // Downcasting
        // d.eat();
        // d.brak();

        // Employee e = new Employee();
        // e.work();
        // //e.writeCode()// Compile-time error
        // Developer d = (Developer) e;
        // d.writeCode();//Downcasting

        // Animal a = new Dog();
        // if(a instanceof Dog){
        //     Dog d = (Dog) a;
        //     d.brak();
        // }
        // Animal a = new Animal(); 
        // Dog d = (Dog) a; // error ClassCastException 
        // d.brak();

        //Compile-Time Binding(Method overloading)
        Calculator c = new Calculator();
        c.add(10, 20);
        c.add(10, 20, 30);
        //Runtime Binding(overriding)
        Animal a;
        a = new Dog();
        a.sound();
        a= new Cat();
        a.sound();
    }
}

//Q1. What is the super keyword in Java?
//The super keyword in Java is a reference variable used to refer to the immediate parent class object and access its members from the child class.
//Access Parent Class Variable: Agar parent aur child class mein same variable name hai, toh super se parent variable access kar sakte hain.
// Call Parent Class Method: Parent class ke overridden method ko call kar sakte hain.
// Call Parent Class Constructor: super() se parent class ka constructor call kar sakte hain.
//super always refers to the immediate parent class context. It is commonly used for accessing parent class variables, methods and constructors.

//Q2. What is the difference between super and this?
// this: The this keyword is a reference variable that refers to the current class object.
// super: The super keyword is used to refer to the immediate parent class context.

//Q3. Can we use super.super in Java?
//No, Java does not support super.super syntax to directly access members of a grandparent class.

//Q4. Can we use the super keyword inside a static method?
//No, we cannot use the super keyword inside a static method because super is associated with an object, whereas static methods belong to the class.
// super ka use parent class ke instance members ko access karne ke liye hota hai.
// Lekin static method kisi object se belong nahi karta, balki class se belong karta hai.
// Isliye static context mein super use nahi kar sakte.
//this aur super dono ko static methods ke andar directly use nahi kar sakte.

//Q5. Can we use the super keyword inside a constructor?
//Yes, we can use the super keyword inside a child class constructor to access parent class members or invoke the parent class constructor using super().
//super() – Parent class ka constructor call karne ke liye.
//super.variableName – Parent class ka variable access karne ke liye.

//Q6. What is the final keyword's role in Inheritance?
//The final keyword in Java is used to restrict inheritance and method overriding. It can be applied to classes, methods, and variables.
//1. Final Variable
//Agar variable ko final declare karte hain, toh uski value reassign nahi kar sakte.
//2. Final Method
//Agar parent class ka method final hai, toh child class usko override nahi kar sakti.
//3. Final Class
//Agar class ko final declare kar diya, toh koi doosri class usko extend nahi kar sakti.
//"Final variable cannot be reassigned, final method cannot be overridden, and final class cannot be inherited."

//Q7. Can a final class be inherited?
//No, a final class cannot be inherited by another class because the final keyword prevents a class from being extended.
//Java mein final class ka use inheritance ko restrict karne ke liye hota hai.
//Java ki String class ek famous example hai jo final declare ki gayi hai.

//Q8. Can an abstract class be inherited?
//Yes, an abstract class can be inherited by another class using the extends keyword. A child class must implement all inherited abstract methods unless the child class is also declared abstract.
//Abstract class inherit ho sakti hai, lekin agar child class abstract methods implement nahi karti, toh child class ko bhi abstract declare karna padega.

//Q9. What happens if a parent class is declared final?
//If a parent class is declared final, it cannot be extended by any other class because the final keyword prevents inheritance.
//final class ka purpose inheritance ko restrict karna hai.

//Q10. What is the difference between IS-A and HAS-A relationships?
//1. IS-A Relationship : Jab ek class doosri class ko extends karti hai, toh IS-A relationship banti hai.
// (Example: Dog is an Animal.)
//2 HAS-A Relationship : HAS-A ka matlab hota hai ek class ke andar doosri class ka object hona.
// (Example: Car HAS-A Engine.)

// IS-A represents inheritance, where one class inherits another class using the extends keyword. For example, Dog IS-A Animal.HAS-A represents a relationship where one class contains an object of another class. For example, Car HAS-A Engine.
//IS-A is achieved through inheritance, whereas HAS-A is achieved through object references or composition."

//@11. What is Upcasting in Java?
//Upcasting ka matlab hota hai Child class ke object ko Parent class ke reference variable mein store karna.
//Child object → Parent reference.
//(Example: Dog is an Animal.)
// Important point:
// Upcasting mein child object create hota hai, lekin reference parent class ka hota hai.
// Isliye parent class ke through sirf parent ke accessible methods call kar sakte hain.

//"Upcasting in Java is the process of converting a child class reference into a parent class reference.
//It is done implicitly, so explicit casting is not required."

//Q12. What is Downcasting in Java?
//Downcasting ka matlab hota hai Parent class ke reference ko Child class ke reference mein convert karna.
//(Parent reference → Child reference.)
//"Downcasting in Java is the process of converting a parent class reference into a child class reference.
//It requires explicit casting.

//Q13. Why is Downcasting required?
//Downcasting ki requirement tab hoti hai jab parent reference ke through child object ko hold kiya gaya ho aur hume child class ke specific methods access karne hon.
//"Downcasting is required when we want to access child-specific methods or properties using a parent class reference.
// For example, if a parent reference holds a child object, we can downcast it to the child class to access its specific functionality.
// It is commonly useful when working with runtime polymorphism."

//Q14. What is the role of instanceof in Inheritance?
//instanceof Java ka operator hai jo check karta hai ki koi object kisi particular class ya interface ka instance hai ya nahi.
//Ye mostly downcasting se pehle use kiya jata hai.
//Iska result true ya false hota hai.
//Important: instanceof invalid downcasting se bachne mein help karta hai, lekin null reference par iska result false hota hai.
// "The instanceof operator in Java is used to check whether an object belongs to a particular class or implements a particular interface.
// It returns true or false.
// It is commonly used before downcasting to verify whether the object can be safely cast to a particular child class.
// This helps prevent ClassCastException."

//Q15. What is ClassCastException?
//ClassCastException ek runtime exception hai jo tab aata hai jab hum kisi object ko incompatible class mein cast karne ki koshish karte hain.
//Remember: Compiler casting syntax accept kar sakta hai, lekin runtime par actual object compatibility check hoti hai.
// "ClassCastException is a runtime exception in Java that occurs when an object is explicitly cast to an incompatible class type.
// For example, if a Dog object is downcast to Cat, Java throws ClassCastException because the actual object is not an instance of Cat.
// We can prevent this exception by using the instanceof operator before downcasting."

//Q16 Can we downcast a parent object into a child object?
// No, we cannot directly downcast a genuine parent object into a child object

// "No, we cannot successfully downcast a genuine parent class object into a child class object.
// Downcasting is only possible when the parent reference actually refers to an object of the child class.
// For example, Animal a = new Animal(); cannot be successfully cast to Dog because the actual object is of type Animal.
// It will throw ClassCastException at runtime."

//Q17. What happens if we perform invalid Downcasting?
//Agar hum invalid downcasting perform karte hain, toh program compile ho sakta hai, lekin runtime par ClassCastException throw hota hai.

//"If we perform invalid downcasting in Java, the compiler may allow the casting operation, but at runtime Java throws ClassCastException.
// This happens when the actual object is not compatible with the target child class.
// We can avoid this problem by checking the object type using the instanceof operator before performing downcasting."

//Q18. What is the difference between Compile-Time Binding and Runtime Binding in Inheritance?
//Binding ka matlab hota hai method call ko actual method implementation ke saath connect karna.
//Java mein mainly do types ki binding hoti hain.
//1. Compile-Time Binding (Static Binding)
//Isme compiler compile time par decide karta hai ki kaunsa method execute hoga.
//Method overloading iska common example hai.
//2. Runtime Binding (Dynamic Binding)
//Isme JVM runtime par decide karta hai ki actual object ke basis par kaunsa overridden method execute hoga.
//Method overriding iska example hai.

// "Compile-Time Binding and Runtime Binding are two types of method binding in Java.
// Compile-Time Binding means the method call is resolved by the compiler during compilation. Method overloading is a common example.
// Runtime Binding means the method call is resolved at runtime based on the actual object type. Method overriding is a common example.
// Runtime Binding is also known as Dynamic Method Dispatch and helps achieve runtime polymorphism."