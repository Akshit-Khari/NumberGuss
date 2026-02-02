import java.util.Random;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("🎮 Welcome to Number Guessing Game!");

        while (guess != secretNumber) {
            System.out.print("Enter your guess (1-100): ");
            guess = sc.nextInt();
            attempts++;

            if (guess > secretNumber)
                System.out.println("Too High!");
            else if (guess < secretNumber)
                System.out.println("Too Low!");
            else
                System.out.println("🎉 Correct! Attempts: " + attempts);
        }

        sc.close();
    }
}
