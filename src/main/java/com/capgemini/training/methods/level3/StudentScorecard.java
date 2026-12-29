package com.capgemini.training.methods.level3;

import java.util.Scanner;

class StudentScorecard {
    public static double[][] generateMarks(int students) {
        double[][] marks = new double[students][3];

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                marks[i][j] = (int) (Math.random() * 90) + 10;
            }
        }

        return marks;
    }

    public static double[][] calculateResults(double[][] marks) {
        double[][] results = new double[marks.length][3];

        for (int i = 0; i < marks.length; i++) {
            double total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = total / 3;
            double percentage = (total / 300) * 100;

            results[i][0] = Math.round(total * 100.0) / 100.0;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    public static void displayScorecard(double[][] marks,
                                        double[][] results) {
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");

        for (int i = 0; i < marks.length; i++) {
            System.out.println((i + 1) + "\t"
                    + marks[i][0] + "\t"
                    + marks[i][1] + "\t\t"
                    + marks[i][2] + "\t"
                    + results[i][0] + "\t"
                    + results[i][1] + "\t"
                    + results[i][2]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = input.nextInt();

        if (students <= 0) {
            System.out.println("Invalid number");
            input.close();
            return;
        }

        double[][] marks = generateMarks(students);
        double[][] results = calculateResults(marks);

        displayScorecard(marks, results);

        input.close();
    }
}
