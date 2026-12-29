package com.capgemini.training.methods.level1;


import java.util.Scanner;

class ChocolateDistribution {
    public static int[] findRemainderAndQuotient(int chocolates, int children) {
        int eachChild = chocolates / children;
        int remaining = chocolates % children;

        return new int[]{eachChild, remaining};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int chocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        int children = input.nextInt();

        if (chocolates < 0 || children <= 0) {
            System.out.println("Invalid input");
        } else {
            int[] result = findRemainderAndQuotient(chocolates, children);

            System.out.println("Each child gets: " + result[0]);
            System.out.println("Remaining chocolates: " + result[1]);
        }

        input.close();
    }
}
