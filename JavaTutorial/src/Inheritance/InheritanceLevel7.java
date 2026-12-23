package Inheritance;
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