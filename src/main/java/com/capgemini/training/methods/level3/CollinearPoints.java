package com.capgemini.training.methods.level3;

import java.util.Scanner;

class CollinearPoints {
    public static boolean usingSlope(double x1, double y1,
                                     double x2, double y2,
                                     double x3, double y3) {
        double slopeAB = (y2 - y1) * (x3 - x2);
        double slopeBC = (y3 - y2) * (x2 - x1);

        return Math.abs(slopeAB - slopeBC) < 0.000001;
    }

    public static boolean usingArea(double x1, double y1,
                                    double x2, double y2,
                                    double x3, double y3) {
        double area = 0.5 * Math.abs(
                x1 * (y2 - y3)
                        + x2 * (y3 - y1)
                        + x3 * (y1 - y2)
        );

        return area < 0.000001;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter point A:");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();

        System.out.println("Enter point B:");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();

        System.out.println("Enter point C:");
        double x3 = input.nextDouble();
        double y3 = input.nextDouble();

        System.out.println("Using slope: " +
                usingSlope(x1, y1, x2, y2, x3, y3));

        System.out.println("Using area: " +
                usingArea(x1, y1, x2, y2, x3, y3));

        input.close();
    }
}
