package com.capgemini.training.methods.level1;


import java.util.Scanner;

class WindChill {
    public static double calculateWindChill(double temperature,
                                            double windSpeed) {
        return 35.74 + 0.6215 * temperature
                + (0.4275 * temperature - 35.75)
                * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double temperature = input.nextDouble();

        System.out.print("Enter wind speed in mph: ");
        double windSpeed = input.nextDouble();

        if (temperature > 50 || windSpeed <= 3) {
            System.out.println("Input outside wind chill formula range");
        } else {
            double result = calculateWindChill(temperature, windSpeed);
            System.out.println("Wind chill temperature = " + result);
        }

        input.close();
    }
}
