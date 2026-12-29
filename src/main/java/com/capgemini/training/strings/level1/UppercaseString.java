package com.capgemini.training.strings.level1;

import java.util.Scanner;

public class UppercaseString {
    static String convertToUpper(String text) {
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z')
                ch = (char)(ch - 32);

            result += ch;
        }
        return result;
    }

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

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String result = convertToUpper(text);
        String builtIn = text.toUpperCase();

        System.out.println("User-defined: " + result);
        System.out.println("Built-in: " + builtIn);
        System.out.println("Comparison: " + compare(result, builtIn));
    }
}
