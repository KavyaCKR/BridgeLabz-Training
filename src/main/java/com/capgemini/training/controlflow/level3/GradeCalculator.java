package com.capgemini.training.controlflow.level3;


import java.util.Scanner;

class GradeCalculator {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get marks for three subjects
        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = input.nextDouble();

        // Calculate average marks
        double totalMarks = physics + chemistry + maths;
        double average = totalMarks / 3;

        // Initialize grade and remarks
        String grade;
        String remarks;

        // Calculate grade
        if (average >= 80) {
            grade = "A";
            remarks = "Above agency-normalized standards";
        } else if (average >= 70) {
            grade = "B";
            remarks = "At agency-normalized standards";
        } else if (average >= 60) {
            grade = "C";
            remarks = "Approaching agency-normalized standards";
        } else if (average >= 50) {
            grade = "D";
            remarks = "Well below agency-normalized standards";
        } else if (average >= 40) {
            grade = "E";
            remarks = "Too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        // Display results
        System.out.println("Average Marks = " + average);
        System.out.println("Grade = " + grade);
        System.out.println("Remarks = " + remarks);

        input.close();
    }
}
