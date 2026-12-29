package com.capgemini.training.methods.level2;

import java.util.Scanner;

class UnitConverterThree {
    public static double convertFahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static double convertCelsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double convertPoundsToKg(double pounds) {
        return pounds * 0.453592;
    }

    public static double convertKgToPounds(double kg) {
        return kg * 2.20462;
    }

    public static double convertGallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }

    public static double convertLitersToGallons(double liters) {
        return liters * 0.264172;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double f = input.nextDouble();

        System.out.print("Enter Celsius: ");
        double c = input.nextDouble();

        System.out.print("Enter pounds: ");
        double pounds = input.nextDouble();

        System.out.print("Enter kilograms: ");
        double kg = input.nextDouble();

        System.out.print("Enter gallons: ");
        double gallons = input.nextDouble();

        System.out.print("Enter litres: ");
        double liters = input.nextDouble();

        System.out.println("Celsius = " + convertFahrenheitToCelsius(f));
        System.out.println("Fahrenheit = " + convertCelsiusToFahrenheit(c));
        System.out.println("Kilograms = " + convertPoundsToKg(pounds));
        System.out.println("Pounds = " + convertKgToPounds(kg));
        System.out.println("Litres = " + convertGallonsToLiters(gallons));
        System.out.println("Gallons = " + convertLitersToGallons(liters));

        input.close();
    }
}
