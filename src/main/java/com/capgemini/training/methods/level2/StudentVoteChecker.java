package com.capgemini.training.methods.level2;

import java.util.Scanner;

class StudentVoteChecker {
    public boolean canStudentVote(int age) {
        if (age < 0) {
            return false;
        }

        return age >= 18;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        StudentVoteChecker checker = new StudentVoteChecker();
        int[] ages = new int[10];

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();

            if (ages[i] < 0) {
                System.out.println("Invalid age");
                i--;
                continue;
            }

            if (checker.canStudentVote(ages[i])) {
                System.out.println("Can vote");
            } else {
                System.out.println("Cannot vote");
            }
        }

        input.close();
    }
}
