package com.capgemini.training.methods.level1;


import java.util.Scanner;

class SimpleInterest {
    public static double calculateSI(double principal, double rate, double time) {
        return (principal * rate * time) / 100;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter rate: ");
        double rate = input.nextDouble();

        System.out.print("Enter time: ");
        double time = input.nextDouble();

        double si = calculateSI(principal, rate, time);

        System.out.println("Simple Interest = " + si);

        input.close();
    }
}
