package com.capgemini.training.methods.level2;

import java.util.Scanner;

class BMITracker {
    public static void calculateBMI(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double height = data[i][1] / 100;
            data[i][2] = data[i][0] / (height * height);
        }
    }

    public static String getStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[][] data = new double[10][3];

        for (int i = 0; i < data.length; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            data[i][0] = input.nextDouble();

            System.out.print("Enter height in cm: ");
            data[i][1] = input.nextDouble();

            if (data[i][0] <= 0 || data[i][1] <= 0) {
                System.out.println("Enter positive values again");
                i--;
            }
        }

        calculateBMI(data);

        for (int i = 0; i < data.length; i++) {
            System.out.println("Person " + (i + 1));
            System.out.println("Weight: " + data[i][0]);
            System.out.println("Height: " + data[i][1]);
            System.out.println("BMI: " + data[i][2]);
            System.out.println("Status: " + getStatus(data[i][2]));
        }

        input.close();
    }
}
