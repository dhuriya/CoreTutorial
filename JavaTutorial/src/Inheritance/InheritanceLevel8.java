package Inheritance;

public class InheritanceLevel8 {
    public static void main(String[] args){
        // Son s = new Son();
        // MathTeacher t = new MathTeacher();
        // t.teach();
        // College c = new College();
        // System.out.println(c.fees);
        //System.out.println(((University)c).fees);
        // Printer p = new ColorPrinter();
        // p.print();
        // WebServer server = new CloudServer();
        // server.start();
        // CloudServer.start();
        // WebServer.start();

        // SmartPhone phone = new SmartPhone();
        // phone.test();
        // phone.show();

        BankATM atm = new BankATM();
        atm.withdraw();

    }
}
//Q1. Parent and Child class constructor execution order
// Concept: Jab child class ka object create hota hai, toh sabse pehle parent constructor execute hota hai, uske baad child constructor.
class Father extends GrandFather{
    Father(){
        System.out.println("Father Constructor");
    }
}
class Son extends Father{
    Son(){
        System.out.println("Son Constructor");
    }
}
// Jab new Son() execute hota hai, toh Java automatically child constructor ke andar super() call karta hai.
// Isliye pehle Father ka constructor execute hota hai, phir Son ka.
// "When we create an object of a child class, the parent class constructor executes first, followed by the child class constructor.
// Java automatically inserts a super() call if we don't explicitly provide a constructor invocation."
// Tricky point: Agar parent class mein accessible no-argument constructor nahi hai, toh implicit super() compilation error de sakta hai.

//Q2. Multilevel Inheritance constructor execution order
//Concept: Multilevel inheritance mein constructors top-level parent se start hote hain aur last mein child constructor execute hota hai.
class GrandFather{
    GrandFather(){
        System.out.println("Grandfather Constructor");
    }
}
//"In multilevel inheritance, constructor execution starts from the topmost parent class and proceeds towards the child class.
// For example, if Son extends Father and Father extends Grandfather, the execution order will be Grandfather, Father, and then Son."

//Q3. Parent and Child class methods with the same name
//Concept: Agar parent aur child mein same method signature hai, toh child method parent method ko override karta hai.
class Teacher{
    void teach(){
        System.out.println("Teacher is teaching");
    }
}
class MathTeacher extends Teacher{
    @Override
    void teach(){
        System.out.println("Math Teacher is teaching");
    }
}
// "When a parent and child class have methods with the same signature, the child class method overrides the parent class method.
// At runtime, Java executes the overridden method based on the actual object type."
// Tricky point: Same method name alone overriding ke liye sufficient nahi hai. Method signature aur return-type compatibility bhi important hai.

// Q4. Parent and Child class variables with the same name
// Concept: Variables Java mein override nahi hote. Agar parent aur child mein same variable name hai, toh
class University{
    int fees = 50000;
}
class College extends University{
    int fees = 75000;
}
//"Variables are not overridden in Java. When a child class declares a variable with the same name as the parent class, it is called variable hiding.
// Variable resolution happens at compile time based on the reference type, unlike overridden methods, which are resolved at runtime."

//Q5. Method Overriding with Parent reference and Child object
//Concept: Parent reference child object ko hold kar sakta hai. Overridden method child class ka execute hota hai.
class Printer{
    void print(){
        System.out.println("Black and white Print");
    }
}
class ColorPrinter extends Printer{
    @Override
    void print(){
        System.out.println("Color Print");
    }
}
//"This is an example of runtime polymorphism.
// Although the reference type is Printer, the actual object is ColorPrinter. Therefore, the overridden print method of ColorPrinter executes at runtime."

//Q6. Static method hiding output-based question
//Concept: Static methods override nahi hote. Same signature ke static method ko child class mein declare karne par method hiding hoti hai.
class WebServer{
    static void start(){
        System.out.println("Parent Server");
    }
}
class CloudServer extends WebServer{
    static void start(){
        System.out.println("Child Server");
    }
}

// "Static methods are not overridden in Java. They are hidden when a child class declares a static method with the same signature.
// Static method calls are resolved at compile time based on the reference type or class name, not the actual object type."

//Q7. Private method in Parent and Child classes
//Concept: Private methods inherit nahi hote in the normal overriding sense. Agar child class same name ka private method banati hai, toh woh parent method ko override nahi karta.
class Mobile{
    private void call(){
        System.out.println("Mobile private call");
    }
    void test(){
        call();
    }
}
class SmartPhone extends Mobile{
    private void call(){
        System.out.println("Smartphone private call");
    }
    void show(){
        call();
    }
}
// "Private methods cannot be overridden because they are not inherited by subclasses.

// If a child class declares a private method with the same name and signature, it is treated as a separate method, not as method overriding."

//Q8. Final method overriding compilation error
//Concept: Agar parent class ka method final hai, toh child class usko override nahi kar sakti.
class ATM{
    final void withdraw(){
        System.out.println("ATM Withdraw");
    }
}
class BankATM extends ATM{
    // Compilation Error
    // void withdraw(){
    //     System.out.println("Bank ATM withdraw");
    // }
}

// "A final method cannot be overridden in Java.
// The final keyword prevents subclasses from changing the implementation of that method. However, the child class can still inherit and use that method."
// Tricky point: Final class ko extend nahi kar sakte, aur final method ko override nahi kar sakte.