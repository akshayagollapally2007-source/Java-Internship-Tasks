import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {

        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        // Generate random number between 1 and 100
        int number = rand.nextInt(100) + 1;

        int guess = 0;

        System.out.println("Guess the number between 1 and 100");

        // Repeat until correct guess
        while (guess != number) {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess > number) {
                System.out.println("Too high");
            } 
            else if (guess < number) {
                System.out.println("Too low");
            } 
            else {
                System.out.println("Correct! You guessed the number.");
            }
        }

        sc.close();
    }
}