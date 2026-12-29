package com.capgemini.training.methods.level2;


import java.util.Scanner;

class UnitConverterTwo {
    public static double convertYardsToFeet(double yards) {
        return yards * 3;
    }

    public static double convertFeetToYards(double feet) {
        return feet * 0.333333;
    }

    public static double convertMetersToInches(double meters) {
        return meters * 39.3701;
    }

    public static double convertInchesToMeters(double inches) {
        return inches * 0.0254;
    }

    public static double convertInchesToCm(double inches) {
        return inches * 2.54;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter yards: ");
        double yards = input.nextDouble();

        System.out.print("Enter feet: ");
        double feet = input.nextDouble();

        System.out.print("Enter metres: ");
        double meters = input.nextDouble();

        System.out.print("Enter inches: ");
        double inches = input.nextDouble();

        System.out.println("Feet = " + convertYardsToFeet(yards));
        System.out.println("Yards = " + convertFeetToYards(feet));
        System.out.println("Inches = " + convertMetersToInches(meters));
        System.out.println("Metres = " + convertInchesToMeters(inches));
        System.out.println("Centimetres = " + convertInchesToCm(inches));

        input.close();
    }
}
