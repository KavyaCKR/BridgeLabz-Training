package com.capgemini.training.builtinfunctions.practice;
import java.time.*;
import java.util.Scanner;

public class DateArithmetic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter date (yyyy-MM-dd):");
        LocalDate date = LocalDate.parse(sc.nextLine());

        date = date.plusDays(7);
        date = date.plusMonths(1);
        date = date.plusYears(2);
        date = date.minusWeeks(3);

        System.out.println("Final Date: " + date);
    }
}