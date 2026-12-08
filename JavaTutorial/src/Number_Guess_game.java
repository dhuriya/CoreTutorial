import java.util.Scanner;
public class Number_Guess_game
{
    public static void guessingNumberGame()
    {
        Scanner sc = new Scanner(System.in);
        //Generate random number between 1 to 100
        int number = 1 + (int)(100 * Math.random());
        // Number of attempts
        int k = 5;
        System.out.println("A number is chosen between 1 to 100.");
        System.out.println("you have " + k + " attempts to guess the correct number.");

        for(int i = 0; i < k; i++){
            System.out.println("Enter your number.");
            int guess = sc.nextInt();
            if(guess == number){
                 System.out.println(" Congratulations! You guessed the correct number.");
                sc.close();
                return;
            }else if(guess < number){
                System.out.println(" The number is greater than " + guess);
            }else{
                System.out.println(" The number is less than " + guess);
            }
        }
        System.out.println("You've exhausted all attempts. The correct number was : " + number);
        sc.close();
    }
    public static void main(String[] args)
    {
        guessingNumberGame();
    }
}