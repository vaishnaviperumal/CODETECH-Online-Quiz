 package quiz;
import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {
        String[] questions = {
            "1. Which keyword creates a class in Java?\nA. object  B. class  C. struct  D. new",
            "2. Which data type stores true or false?\nA. int  B. String  C. boolean  D. char",
            "3. Which method starts a Java program?\nA. start()  B. run()  C. main()  D. init()"
        };

        char[] answers = {'B', 'C', 'C'};
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);
            System.out.print("Enter A, B, C, or D: ");
            char guess = scanner.nextLine().trim().toUpperCase().charAt(0);

            if (guess == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Answer is " + answers[i]);
            }
        }

        System.out.println("\nFinal Score: " + score + "/" + questions.length);
        scanner.close();
    }
}
