package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class LeapYearLogical {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year input
        System.out.print("Enter year: ");
        int year = input.nextInt();

        // Check leap year using logical operators
        if (year >= 1582 && (year % 400 == 0 ||
            (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        input.close();
    }
}
