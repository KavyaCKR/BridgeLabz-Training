package com.capgemini.training.methods.level2;

import java.util.Scanner;

public class FactorsOperations {
    public static int[] factors(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++)
            if (n % i == 0) count++;

        int[] arr = new int[count];
        int j = 0;

        for (int i = 1; i <= n; i++)
            if (n % i == 0) arr[j++] = i;

        return arr;
    }

    public static int sum(int[] a) {
        int s = 0;
        for (int x : a) s += x;
        return s;
    }

    public static long product(int[] a) {
        long p = 1;
        for (int x : a) p *= x;
        return p;
    }

    public static int squareSum(int[] a) {
        int s = 0;
        for (int x : a) s += (int) Math.pow(x, 2);
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] a = factors(n);

        for (int x : a) System.out.print(x + " ");

        System.out.println("\nSum: " + sum(a));
        System.out.println("Product: " + product(a));
        System.out.println("Sum of squares: " + squareSum(a));
    }
}