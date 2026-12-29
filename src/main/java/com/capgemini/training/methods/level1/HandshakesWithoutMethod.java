package com.capgemini.training.methods.level1;

import java.util.Scanner;

class HandshakesWithoutMethod {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents < 0) {
            System.out.println("Invalid number");
        } else {
            int handshakes = (numberOfStudents *
                    (numberOfStudents - 1)) / 2;

            System.out.println("Maximum handshakes: " + handshakes);
        }

        input.close();
    }
}
