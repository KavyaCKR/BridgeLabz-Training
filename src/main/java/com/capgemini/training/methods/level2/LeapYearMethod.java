package com.capgemini.training.methods.level2;

import java.util.Scanner;

class LeapYearMethod {
    public static boolean isLeapYear(int year) {
        if (year < 1582) {
            return false;
        }

        return (year % 4 == 0 && year % 100 != 0)
                || year % 400 == 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = input.nextInt();

        if (year < 1582) {
            System.out.println("Enter a year from 1582 onwards");
        } else if (isLeapYear(year)) {
            System.out.println("Leap year");
        } else {
            System.out.println("Not a leap year");
        }

        input.close();
    }
}
