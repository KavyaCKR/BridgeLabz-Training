package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class RockPaperScissors {
    static String computerChoice() {
        String[] choices = {"Rock", "Paper", "Scissors"};
        return choices[(int)(Math.random() * 3)];
    }

    static String findWinner(String user, String computer) {
        if (user.equals(computer))
            return "Draw";

        if ((user.equals("Rock") && computer.equals("Scissors")) ||
                (user.equals("Paper") && computer.equals("Rock")) ||
                (user.equals("Scissors") && computer.equals("Paper")))
            return "User";

        return "Computer";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int n = sc.nextInt();

        int userWins = 0, computerWins = 0, draws = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter Rock, Paper or Scissors: ");
            String user = sc.next();

            if (!user.equalsIgnoreCase("Rock") &&
                    !user.equalsIgnoreCase("Paper") &&
                    !user.equalsIgnoreCase("Scissors")) {
                System.out.println("Invalid choice");
                i--;
                continue;
            }

            user = user.substring(0, 1).toUpperCase() +
                    user.substring(1).toLowerCase();

            String computer = computerChoice();
            String winner = findWinner(user, computer);

            System.out.println("Computer: " + computer);
            System.out.println("Winner: " + winner);

            if (winner.equals("User"))
                userWins++;
            else if (winner.equals("Computer"))
                computerWins++;
            else
                draws++;
        }

        System.out.println("\nPlayer Wins: " + userWins);
        System.out.println("Computer Wins: " + computerWins);
        System.out.println("Draws: " + draws);
        System.out.println("Player Win Percentage: " +
                (userWins * 100.0 / n) + "%");
        System.out.println("Computer Win Percentage: " +
                (computerWins * 100.0 / n) + "%");
    }
}

