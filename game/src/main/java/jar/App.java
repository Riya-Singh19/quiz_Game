package jar;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println(" Welcome to Quiz Game");
        System.out.println("------------------------");

        // Question 1
        System.out.println("1. Which keyword is used to inherit a class in Java?");
        System.out.println("a) implement");
        System.out.println("b) extends");
        System.out.println("c) inherits");
        System.out.print("Your answer: ");
        char ans1 = sc.next().charAt(0);

        if (ans1 == 'b') {
            score++;
        }

        // Question 2
        System.out.println("\n2. Which company developed Java?");
        System.out.println("a) Microsoft");
        System.out.println("b) Sun Microsystems");
        System.out.println("c) Google");
        System.out.print("Your answer: ");
        char ans2 = sc.next().charAt(0);

        if (ans2 == 'b') {
            score++;
        }

        // Question 3
        System.out.println("\n3. Which method is the entry point of Java program?");
        System.out.println("a) start()");
        System.out.println("b) run()");
        System.out.println("c) main()");
        System.out.print("Your answer: ");
        char ans3 = sc.next().charAt(0);

        if (ans3 == 'c') {
            score++;
        }

        System.out.println("\n Quiz Finished!");
        System.out.println("Your Score: " + score + " / 3");

        sc.close();
    }
}
