package Inheritance;

public class InheritanceLevel9 {
    public static void main(String[] args){
        // Manager m = new Manager();
        // m.id = 101;
        // m.name ="Deepu";
        // m.salary = 60000;
        // m.department = "IT";

        // m.showEmployeeDetails();;
        // m.manageTeam();

        // Dog d = new Dog();
        // d.eat();
        // d.sleep();
        // d.bark();

        // Car c = new Car();

        // c.brand = "Toyota";
        // c.speed = 120;
        // c.numOfDoors = 4;

        // c.start();
        // c.openTrunk();
        // c.stop();

        // SavingAccount sa = new SavingAccount();
        // sa.deposit(10000);
        // sa.addInterest();
        // sa.checkBalance();

        // CurrentAccount ca = new CurrentAccount();
        // ca.deposit(20000);
        // ca.businessTransaction();
        // ca.checkBalance();

        Admin admin = new Admin();
        admin.login();
        admin.managerUsers();

        Customer customer = new Customer();
        customer.login();
        customer.placeOrder();
        customer.logout();
    }
}
//How would you implement Employee and Manager Inheritance?
class Employee{
    int id;
    String name;
    double salary;
    void showEmployeeDetails(){
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary " + salary);
    }
}
class Manager extends Employee{
    String department;
    void manageTeam(){
        System.out.println("Managing Department: " + department);
    }
}

//2. How would you implement Animal and Dog Inheritance?

class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
    void sleep(){
        System.out.println("Animal is sleeping");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}

//3. How would you design a Vehicle and Car Inheritance hierarchy?
class Vehicle{
    String brand;
    int speed;
    void start(){
        System.out.println(brand + " vehicle started");
    }
    void stop(){
        System.out.println("Vehicle stoped");
    }
}
class Car extends Vehicle {
    int numOfDoors;
    void openTrunk(){
        System.out.println("Car trunk opened");
    }
}

//4. How would you implement a Banking System using Inheritance?
class BankAccount{
    double balance;
    void deposit(double amount){
        balance += amount;
        System.out.println("Deposited : "+ amount);
    }
    void checkBalance(){
        System.out.println(balance);
    }
}
class SavingAccount extends BankAccount{
    void addInterest(){
        balance += balance * 0.04;
        System.out.println("Interest added");
    }
}
class CurrentAccount extends  BankAccount{
    void businessTransaction(){
        System.out.println("Business transaction completed");
    }
}
//5. How would you reuse common functionality using Inheritance?
class User{
    void login(){
        System.out.println("User logged in");
    }
    void logout(){
        System.out.println("User logged out");
    }
}
class Admin extends User{
    void managerUsers(){
        System.out.println("Managing users");
    }
}
class Customer extends User{
    void placeOrder(){
        System.out.println("Order placed");
    }
}

//9. How would you prevent a class from being inherited?
//Java mein agar kisi class ko inherit hone se prevent karna hai toh final keyword use karte hain.
final class Payment{
    void makePayment(){
        System.out.println("Payment completed");
    }
}
// This is not allowed
// class UPIPayment extends Payment{

// }
// Remember:
    // final class → Inheritance prevent karta hai.
    // final method → Method overriding prevent karta hai.
    // final variable → Reassignment prevent karta hai.
//10. How would you allow only selected classes to inherit a parent class?
//Suppose hum chahte hain ki Shape class ko sirf Circle aur Rectangle inherit kar sakein.

// "In Java 17, I can use sealed classes to restrict inheritance to specific permitted subclasses.
// Using the permits keyword, I can explicitly define which classes are allowed to extend the parent class."
// Important: Permitted subclasses ko final, sealed ya non-sealed declare karna hota hai.

//15. How would you decide between Inheritance and Composition in a real project?

// Inheritance                                                 Composition
// IS-A relationship                                           HAS-A relationship
// extends use hota hai                                        Object reference use hota hai
// Parent functionality inherit hoti hai                       Another class ka object use hota hai
// Tighter coupling ho sakti hai                               Generally more flexible
// Compile-time hierarchy                                      Runtime par dependency change kar sakte hain

// Real-world example:
    // Dog IS-A Animal → Inheritance
    // Car HAS-A Engine → Composition

// "I choose inheritance when there is a genuine IS-A relationship and the child class is a specialized form of the parent class.
// I choose composition when one class needs to use the functionality of another class, representing a HAS-A relationship.
// For example, Dog extends Animal, but Car has an Engine.
// In real-world applications, I generally prefer composition when I need more flexibility and loose coupling."