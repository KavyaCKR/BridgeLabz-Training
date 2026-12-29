package com.capgemini.training.builtinfunctions.problemstatements;
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    static int generateGuess(int min, int max) {
        Random r = new Random();
        return r.nextInt(max - min + 1) + min;
    }

    static String getFeedback(Scanner sc) {
        System.out.println("Enter H (high), L (low), C (correct):");
        return sc.nextLine().toUpperCase();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int min = 1, max = 100;

        while (min <= max) {
            int guess = generateGuess(min, max);

            System.out.println("Computer Guess: " + guess);

            String feedback = getFeedback(sc);

            if (feedback.equals("C")) {
                System.out.println("Computer guessed correctly!");
                break;
            } else if (feedback.equals("H")) {
                max = guess - 1;
            } else if (feedback.equals("L")) {
                min = guess + 1;
            } else {
                System.out.println("Invalid feedback!");
            }

            if (min > max) {
                System.out.println("Feedback is inconsistent!");
            }
        }
    }
}