package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class SubstringDemo {
    static String createSubstring(String s, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++)
            result += s.charAt(i);

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String s = sc.next();

        System.out.print("Enter start and end index: ");
        int start = sc.nextInt();
        int end = sc.nextInt();

        if (start < 0 || end > s.length() || start > end) {
            System.out.println("Invalid indexes");
            return;
        }

        String result = createSubstring(s, start, end);

        System.out.println("User-defined: " + result);
        System.out.println("Built-in: " + s.substring(start, end));
    }
}
