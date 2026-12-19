public class CommandLineArgument {
    public static void main(String[] args) {
        System.out.println("Command line arguments:");
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + (i + 1) + ": " + args[i]);
        }
        System.out.println("Number of command line arguments: " + args.length);
    }
}

// Command line arguments in Java provide a flexible and efficient means of passing input to a programme at runtime. By supplying arguments through the main(String[] args) method, developers can customise programme behaviour without altering the source code. It makes Java applications more dynamic, testable, and suitable for automation.

// Important Points to Remember
//1 While running a Java program in the command prompt, arguments are provided in the console.
//2 Arguments are added to the String[] args array used by the main() method.
//3 The first argument is in args[0], the second in args[1] and, so on.
//4 Trying to use a non-existent index will cause an ArrayIndexOutOfBoundsException to be thrown.
//5 The number of arguments sent can be checked with args.length.
//6 We can take advantage of loops (for example, a for loop) to loop through and print out all the arguments.
//7 Every command-line argument, regardless of being a number, is still regarded as a string.