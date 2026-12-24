package com.capgemini.training.programmingelement.level1;

// Program to distribute pens equally among students

public class PenDistribution {
    public static void main(String[] args) {

        // Declare variables
        int totalPens = 14;
        int numberOfStudents = 3;

        // Calculate pens per student
        int pensPerStudent = totalPens / numberOfStudents;

        // Calculate remaining pens
        int remainingPens = totalPens % numberOfStudents;

        // Display result
        System.out.println("The Pen Per Student is "
                + pensPerStudent
                + " and the remaining pen not distributed is "
                + remainingPens);
    }
}
