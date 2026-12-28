package com.capgemini.training.controlflow.level2;


import java.util.Scanner;

class Friends {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amar's age and height: ");
        int amarAge = sc.nextInt();
        double amarHeight = sc.nextDouble();

        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = sc.nextInt();
        double akbarHeight = sc.nextDouble();

        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = sc.nextInt();
        double anthonyHeight = sc.nextDouble();

        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Youngest: Amar");
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Youngest: Akbar");
        } else {
            System.out.println("Youngest: Anthony");
        }

        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Tallest: Amar");
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Tallest: Akbar");
        } else {
            System.out.println("Tallest: Anthony");
        }
    }
}
