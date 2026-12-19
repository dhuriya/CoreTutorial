
class Student{
    int id;
    String name;
    // Parameterized Constructor
    Student(int i, String n){
        id = i;
        name = n;
    }

    void display(){
        System.out.println(id+" "+name);
    }
}
public class Constructor {
    // Default Constructor
    // public Constructor() {
    //     System.out.println("Constructor is called");
    // }

    public static void main(String[] args) {
        //Constructor obj = new Constructor();
        Student S1 = new Student(111, "Deepu");
        Student S2 = new Student(222, "John");
        S1.display();
        S2.display();
    }
}
// What is a Constructor in Java?
// A Constructor in Java is a block of codes like the method. It is called when an instance of the class is created. At the time of calling constructor, memory for the object is allocated in the memory. It is a special type of method which is used to initialize the object.

// Note: It is called constructor because it constructs the values at the time of object creation. It is not necessary to write a constructor for a class. Because Java compiler creates a default constructor if your class does not have any.

//Rules for Creating Java Constructor
//1. Constructor name must be the same as its class name
//2. A constructor must have no explicit return type
//3. A Java constructor cannot be abstract, static, final, or synchronized

// Note: We can use access modifiers while declaring a constructor. It controls the object creation. A constructor may be private, protected, public or default.

//Types of Java Constructors
// 1. Default Constructor
// A constructor that has no parameter is known as a default constructor. It is used to provide default values to the object attributes. It is called default constructor because it is called by default if no constructor is defined in the class.
// 2. Parameterized Constructor
// A constructor that has parameters is known as a parameterized constructor. It is used to provide different values to the object attributes. It is called parameterized constructor because we can pass parameters to it while creating an object.
// 3. Copy Constructor
// A constructor that copies the values of one object to another object is known as a copy constructor

//Purpose of a default constructor
//1. It is used to initialize the instance variables of the class.
//2. It is used to allocate memory for the object of the class.
//The default constructor is used to provide the default values to the object like 0, null, etc., depending on the type.

//Constructor Overloading in Java
// Constructor overloading is a technique in Java where a class can have more than one constructor with different parameter lists. It allows the creation of objects in different ways, providing flexibility in object initialization. The constructors must have different signatures (i.e., different number or types of parameters) to be considered overloaded.

// Important Points about Constructors
// There are several important points about constructors in Java. Some of them are as follows:

// A constructor is automatically called when an object is created using the new keyword.
// If no constructor is defined, Java provides a default constructor that initializes instance variables to default values (0, null, etc.).
// Constructors do not have a return type, not even void.
// A constructor's name must match the class name exactly.
// Constructor overloading is allowed, meaning multiple constructors can be defined with different parameters.
// A constructor can call another constructor within the same class using this(), which is known as constructor chaining.
// A constructor can call a superclass constructor using super(), which must be the first statement in the constructor.
// Constructors cannot be static, final, abstract, or synchronized in Java.
// Constructors can have access modifiers (public, private, protected, or default). A private constructor is used in singleton patterns.
// Constructors can perform other tasks beyond initialization, such as opening database connections, starting threads, or calling methods.