package com.capgemini.training.strings.level2;

public class StudentScorecard {
    static int[][] generateMarks(int n) {
        int[][] marks = new int[n][3];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 3; j++)
                marks[i][j] = 10 + (int)(Math.random() * 90);
        }
        return marks;
    }

    static String findGrade(double percentage) {
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "R";
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] marks = generateMarks(n);

        System.out.println("ID\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage\tGrade");

        for (int i = 0; i < n; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double average = Math.round(total / 3.0 * 100.0) / 100.0;
            double percentage = Math.round(total / 3.0 * 100.0) / 100.0;

            System.out.println((i + 1) + "\t" +
                    marks[i][0] + "\t" + marks[i][1] + "\t\t" +
                    marks[i][2] + "\t" + total + "\t" +
                    average + "\t" + percentage + "%\t\t" +
                    findGrade(percentage));
        }
    }
}
