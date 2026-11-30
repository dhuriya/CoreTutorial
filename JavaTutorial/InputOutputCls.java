import java.util.Scanner;

public class InputOutputCls {
    public static  void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter your age : ");
        // int age = sc.nextInt();

        // System.out.println("Your Age is : " + age);

        //----------------------------------
        // Taking Diferent Tyes of Input"
        //---------------------------------
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter you age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        System.out.println("\nStudent Details");
        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Marks: "+ marks);
        sc.close();
    }
}
