package com.capgemini.training.methods.level2;


import java.util.Scanner;

class RecursiveSum {
    public static int recursiveSum(int n) {
        if (n == 1) {
            return 1;
        }

        return n + recursiveSum(n - 1);
    }

    public static int formulaSum(int n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Enter a natural number");
        } else {
            int result1 = recursiveSum(n);
            int result2 = formulaSum(n);

            System.out.println("Recursive sum = " + result1);
            System.out.println("Formula sum = " + result2);

            if (result1 == result2) {
                System.out.println("Both results are equal");
            } else {
                System.out.println("Results are different");
            }
        }

        input.close();
    }
}
