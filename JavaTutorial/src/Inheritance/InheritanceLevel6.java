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
}
class Developer extends  Employee{
    String name = "Sumit";
    void display(){
        System.out.println(this.name);
        System.out.println(super.name);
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
public class InheritanceLevel6 {
    public static  void main(String[] args){
        //Car c = new Car();
        //c.display();
        //Developer d = new Developer();
        //d.display();
        UpiPayment p = new UpiPayment();
        p.pay();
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