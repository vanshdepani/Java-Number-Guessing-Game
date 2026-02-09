import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int guess;
        int attempts = 0;

        System.out.println("Welcome to Number Guessing Game!");
        System.out.print("Enter the minimum value : ");
        int min = sc.nextInt();
        System.out.print("Enter the maximum value : ");
        int max = sc.nextInt();

        int randomNumber = random.nextInt(min, max + 1);

        System.out.printf("Guess a number between %d-%d\n", min, max);

        do {
            System.out.print("Enter a guess : ");
            guess = sc.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("TOO LOW! Try again");
            } else if (guess > randomNumber) {
                System.out.println("TOO HIGH! Try again");
            } else {
                System.out.println("CORRECT! The number was " + randomNumber);
                System.out.println("Number of attempts : " + attempts);
            }
        } while (guess != randomNumber);

        sc.close();
    }
}