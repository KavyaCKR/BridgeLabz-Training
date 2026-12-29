package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class IllegalArgumentDemo {
    static void generateException(String text) {
        System.out.println(text.substring(4, 2));
    }

    static void handleException(String text) {
        try {
            System.out.println(text.substring(4, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text (minimum 5 characters): ");
        String text = sc.nextLine();

        // generateException(text);
        handleException(text);
    }
}
