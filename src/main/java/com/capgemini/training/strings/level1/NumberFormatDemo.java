package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class NumberFormatDemo {
    static void generateException(String text) {
        int n = Integer.parseInt(text);
        System.out.println(n);
    }

    static void handleException(String text) {
        try {
            int n = Integer.parseInt(text);
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException handled");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        // generateException(text);
        handleException(text);
    }
}
