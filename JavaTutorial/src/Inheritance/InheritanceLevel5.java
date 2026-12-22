package Inheritance;
class Parent{
    final double pi = 3.14;
    static  String myName = "Deepu";
    int number = 100;
}
class Child extends  Parent{
    int number = 200;
    Child(){
        super.number = 300;
    }
    void display(){
        System.out.println(number);
        System.out.print(super.number);

    }
}
public class InheritanceLevel5 {
    public static void main(String[] args){
        Child c = new Child();
        c.myName = "Rahul";
        c.display();
        Parent p = new Child();
        //p.myName;
    }
}
//Q1. Are variables inherited in Java?
//Yes, variables declared in a parent class can be inherited by a child class, depending on their access modifiers and the inheritance relationship.
//Variables Java mein inherited ho sakte hain, lekin variables Runtime Polymorphism support nahi karte. Ye methods se different behaviour hai.

//Q2. Can a child class declare a variable with the same name as its parent class?
//Yes, a child class can declare a variable with the same name as a variable declared in its parent class. This concept is known as Variable Hiding.
//Lekin dhyan rakhna, parent class ka variable delete ya replace nahi hota. Dono variables memory mein exist karte hain.

//Q3. What is Variable Hiding?
//Variable Hiding occurs when a child class declares a variable with the same name as a variable declared in its parent class, thereby hiding the parent class variable.

//Q4 What is the difference between Variable Hiding and Method Overriding?
//Variable Hiding occurs when a child class declares a variable with the same name as a variable declared in its parent class.
//Method Overriding occurs when a child class provides its own implementation of an inherited method from the parent class with the same method signature.

 //Q5 Can we access a parent class variable using the super keyword?
 //Yes, we can access a parent class instance variable using the super keyword in a child class, especially when the parent and child classes have variables with the same name.
 //super.variableName parent class ke instance variable ko access karne ke liye use hota hai.

 //Q6. Can we access a parent class static variable using the class name?
 //Yes, a parent class static variable can be accessed using the parent class name because static variables belong to the class rather than individual objects.

 //Q7. Can a child class modify the parent class instance variable?
 //Yes, a child class can modify an inherited parent class instance variable if the variable is accessible to the child class.

 //Q8. Can a final variable be inherited?
 //Yes, a final variable can be inherited by a child class, but its value cannot be reassigned after initialization.

 //Q9. Can a static variable be inherited?
 //Yes, static variables can be inherited by child classes because static variables belong to the class and are associated with the class hierarchy.
 //Static variables inherit hote hain, lekin agar child class same name ka static variable declare karti hai, toh Variable Hiding hoti hai.

 //Q10. What happens when parent and child classes have variables with the same name?
 //When a parent and child class declare variables with the same name, the child class variable hides the parent class variable. This is known as Variable Hiding.

 //Q11. Which variable is accessed when a parent reference holds a child object?
 //When a parent class reference holds a child class object, the parent class variable is accessed if both classes declare variables with the same name.
// Java mein variables Runtime Polymorphism support nahi karte.
// Variable access karte time Java actual object ko nahi, balki reference type ko check karta hai.
// Isliye parent reference se parent class ka variable access hoga, chahe object child class ka ho.

//Q12. Can a child class access a private parent class variable directly?
//No, a child class cannot directly access a private variable declared in its parent class because private members are accessible only within the class in which they are declared.
//Java mein private variable sirf usi class ke andar accessible hota hai jismein declare kiya gaya hai.
// Agar parent class mein private variable hai, toh child class usko directly access nahi kar sakti.
// Lekin parent class ke getter aur setter methods ke through access kar sakti hai.

//Q13. Can a child class access a parent class variable using a getter method?
//Yes, a child class can access a private parent class variable through an accessible getter method provided by the parent class.