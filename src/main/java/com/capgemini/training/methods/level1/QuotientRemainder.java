package com.capgemini.training.methods.level1;


import java.util.Scanner;

class QuotientRemainder {
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;

        return new int[]{quotient, remainder};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = input.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = input.nextInt();

        if (divisor == 0) {
            System.out.println("Division by zero is not allowed");
        } else {
            int[] result = findRemainderAndQuotient(number, divisor);

            System.out.println("Quotient = " + result[0]);
            System.out.println("Remainder = " + result[1]);
        }

        input.close();
    }
}
