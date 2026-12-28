package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class LeapYear {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year input
        System.out.print("Enter year: ");
        int year = input.nextInt();

        // Check Gregorian calendar year
        if (year >= 1582) {

            // Check leap year conditions
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year");
            } else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year");
            } else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }

        } else {
            System.out.println("Enter a year greater than or equal to 1582");
        }

        input.close();
    }
}
