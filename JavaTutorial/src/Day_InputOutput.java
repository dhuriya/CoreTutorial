import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
public class Day_InputOutput {
    public static void main(String[] args) throws IOException {
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter first number: ");
        // int num1 = sc.nextInt();
        // System.out.print("Enter second number: ");
        // int num2 = sc.nextInt();
        // int sum = num1 + num2;
        // System.out.println("Sum: " + sum);
        //sc.close();

        //-------------------------------------
        // Taking Different types of input from Scanner class
        //------------------------------------

        // System.out.print("Enter your name: ");
        // String name = sc.next();
        // System.out.print("Enter your age: ");
        // int age = sc.nextInt();
        // System.out.print("Enter marks: ");
        // double marks = sc.nextDouble();
        // System.out.println("Name: " + name + ", Age: " + age + ", Marks: " + marks);
        // sc.close();

        //-------------------------------------
        // Taking Different types of input from BufferedReader class
        //------------------------------------
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        System.out.println("Enter your name:");
        String name = br.readLine();

        System.out.println("Enter your age:");
        int age = Integer.parseInt(br.readLine());

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
