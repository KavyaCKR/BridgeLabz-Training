package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class CompareStrings {
    static boolean compare(String a, String b) {
        if (a.length() != b.length())
            return false;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String a = sc.next();

        System.out.print("Enter second string: ");
        String b = sc.next();

        System.out.println("User-defined: " + compare(a, b));
        System.out.println("Built-in: " + a.equals(b));
    }
}
