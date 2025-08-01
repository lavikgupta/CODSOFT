import java.util.*;
import java.util.Random;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int numberToguess = random.nextInt(100) + 1;

        System.out.println("Welcome to the number guessing game :");
        System.out.println("Guess a number between 1 and 100");

        int guess;
        int attempts = 0;

        while (true) {
            System.out.print("enter your guess:");
            guess = sc.nextInt();
            attempts++;
            if (guess == numberToguess) {
                System.out.println("congrats:Your guessed number in" + " " + attempts + " " + "attempts");
                break;
            } else if (guess < numberToguess) {
                System.out.println("Too low!try a higher number");
            } else {
                System.out.println("Too high!try a lower number");
            }

        }
        sc.close();
    }

}
