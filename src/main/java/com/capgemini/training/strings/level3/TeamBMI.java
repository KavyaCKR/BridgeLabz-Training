package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class TeamBMI {
    static String getStatus(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25) return "Normal";
        if (bmi < 30) return "Overweight";
        return "Obese";
    }

    static String[][] calculateBMI(double[][] people) {
        String[][] result = new String[people.length][4];

        for (int i = 0; i < people.length; i++) {
            double weight = people[i][0];
            double height = people[i][1] / 100.0;
            double bmi = weight / (height * height);

            result[i][0] = String.valueOf(people[i][1]);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.format("%.2f", bmi);
            result[i][3] = getStatus(bmi);
        }
        return result;
    }

    static void display(String[][] result) {
        System.out.println("Height\tWeight\tBMI\tStatus");

        for (String[] row : result)
            System.out.println(row[0] + "\t" + row[1] +
                    "\t" + row[2] + "\t" + row[3]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] people = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight (kg) and height (cm) for person " + (i + 1) + ": ");
            people[i][0] = sc.nextDouble();
            people[i][1] = sc.nextDouble();
        }

        display(calculateBMI(people));
    }
}

