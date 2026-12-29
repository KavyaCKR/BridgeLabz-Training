package com.capgemini.training.methods.level2;


import java.util.Scanner;

class UnitConverterOne {
    public static double convertKmToMiles(double km) {
        return km * 0.621371;
    }

    public static double convertMilesToKm(double miles) {
        return miles * 1.60934;
    }

    public static double convertMetersToFeet(double meters) {
        return meters * 3.28084;
    }

    public static double convertFeetToMeters(double feet) {
        return feet * 0.3048;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter kilometres: ");
        double km = input.nextDouble();

        System.out.print("Enter miles: ");
        double miles = input.nextDouble();

        System.out.print("Enter metres: ");
        double meters = input.nextDouble();

        System.out.print("Enter feet: ");
        double feet = input.nextDouble();

        System.out.println("Miles = " + convertKmToMiles(km));
        System.out.println("Kilometres = " + convertMilesToKm(miles));
        System.out.println("Feet = " + convertMetersToFeet(meters));
        System.out.println("Metres = " + convertFeetToMeters(feet));

        input.close();
    }
}
