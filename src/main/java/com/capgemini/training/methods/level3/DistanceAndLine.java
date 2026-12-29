package com.capgemini.training.methods.level3;

import java.util.Scanner;

class DistanceAndLine {
    public static double findDistance(double x1, double y1,
                                      double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2)
                + Math.pow(y2 - y1, 2));
    }

    public static double[] findEquation(double x1, double y1,
                                        double x2, double y2) {
        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter x1 and y1: ");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();

        System.out.print("Enter x2 and y2: ");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();

        double distance = findDistance(x1, y1, x2, y2);

        System.out.println("Distance = " + distance);

        if (x1 == x2) {
            System.out.println("Vertical line: x = " + x1);
        } else {
            double[] equation = findEquation(x1, y1, x2, y2);

            System.out.println("Slope = " + equation[0]);
            System.out.println("Y-intercept = " + equation[1]);
            System.out.println("Equation: y = " + equation[0]
                    + "x + " + equation[1]);
        }

        input.close();
    }
}
