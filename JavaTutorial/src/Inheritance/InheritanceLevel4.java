package Inheritance;
class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends  Animal{
    void sound(){
        System.out.println("Dog Braks");
    }
}
class Payment{
    void pay(){
        System.out.println("Processing payment");
    }
}
class CreditCard extends  Payment{
    void pay(){
        System.out.println("Payment through Credit Card");
    }
}
class UPI extends Payment{
    void pay(){
        System.out.println("Payment through UPI");
    }
}
class Bank{
    static  void interest(){
        System.out.println("General bank interest");
    }
}
class SBI extends  Bank{
    static  void interest(){
        System.out.println("SBI bank interest");
    }
}
public class InheritanceLevel4 {
    public static void main(String[] args){
        Dog d = new Dog();
        d.sound();
        //UPI upi = new  UPI();
        //upi.pay();
        //Bank.interest();
    }
}
//1. What is Method Overriding?
//Method Overriding is a feature in Java where a child class provides its own implementation of a method that is already defined in its parent class with the same method signature.

//2. Why do we need Method Overriding?
//Method Overriding is used to achieve Runtime Polymorphism and provide specific implementations of parent class methods in child classes.

//3. What is the difference between Method Overloading and Method Overriding?
//Method Overloading: Defining multiple methods with the same name but different parameter lists in the same class.
//Method Overriding: Redefining a parent class method in its child class with the same method signature.

//4 Can we override a static method?
//No, static methods cannot be overridden in Java because they belong to the class rather than an object.
//Interview Tip: Static method compile-time par reference type ke according resolve hota hai.

//5 What is Method Hiding in Java?
//Method Hiding occurs when a child class defines a static method with the same signature as a static method in its parent class.
//Interview Tip: Method Hiding sirf static methods ke context mein use hota hai.

//6 What is the difference between Method Hiding and Method Overriding?
//Method Hiding occurs with static methods, whereas Method Overriding occurs with instance methods.

//7 Can we override a private method?
//No, private methods cannot be overridden because they are not accessible to child classes.

//8 Can we override a final method?
//No, a final method cannot be overridden by a child class because the final keyword prevents method overriding.
//Interview Tip: final method ko override nahi kar sakte, lekin inherit karke use call kar sakte hain.

//9 Can we override a public method with a protected method?
//No, a public method cannot be overridden with a protected method because it reduces the visibility of the inherited method.
//10 Can we override a protected method with a public method?
//Yes, a protected method can be overridden with a public method because Java allows increasing the visibility of an overridden method.
//Interview Tip: Visibility increase kar sakte hain, decrease nahi.

//11 Can we override a method with a different return type?
//A method can be overridden with a different return type only if the new return type is covariant, meaning it is a subtype of the original return type.
//Interview Tip: Animal se Dog allowed hai, lekin Dog se Animal nahi.

//12 What is Covariant Return Type?
//Covariant Return Type allows an overridden method in a child class to return a subtype of the return type declared in the parent class.
//Interview Tip: Covariant return type Java 5 se supported hai.

//13. Can an overridden method throw a checked exception?
//Yes, an overridden method can throw the same checked exception, a subclass of that exception, or no checked exception. It cannot throw a broader checked exception.

//14  Can an overridden method throw an unchecked exception?
//Yes, an overridden method can throw any unchecked exception, regardless of the exceptions declared by the parent method.

//15 Can an abstract method be overridden?
//Yes, an abstract method can be overridden by a concrete child class by providing its implementation.
//Interview Tip: Agar child class abstract method implement nahi karti, toh child class ko bhi abstract declare karna padega.

//16 Can a child class override a concrete parent class method?
//Yes, a child class can override a concrete method of its parent class by providing its own implementation.
//Concrete method ka matlab hota hai method ke paas already implementation available hai.

//17  What happens if a child class does not override a parent class method?
//If a child class does not override an inherited parent class method, the child class uses the implementation provided by the parent class.

//18 Can we call the parent class overridden method from the child class?
//Yes, we can call the parent class overridden method from the child class using the super keyword.
//Interview Tip: super parent class ke immediate implementation ko call karta hai.

//19 What is the use of super.methodName()?
//The super.methodName() syntax is used to call the immediate parent class version of an overridden instance method from a child class.
//Interview Tip: super.methodName() static methods ko call karne ke liye overriding mechanism provide nahi karta.

//20 Can a child class override a method multiple times in its inheritance hierarchy?
//Yes, a method can be overridden multiple times at different levels of an inheritance hierarchy.
//Interview Tip: Runtime par actual object ki most specific overridden implementation execute hoti hai.

//21 Which method gets executed when a parent reference holds a child object?
//When a parent class reference holds a child class object, the overridden method of the actual child object is executed at runtime.
//Interview Tip:
//Reference type decides which methods can be accessed at compile time.
//Actual object type decides which overridden instance method executes at runtime.