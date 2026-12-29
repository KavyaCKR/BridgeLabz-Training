package com.capgemini.training.strings.extra;
import java.util.Scanner;

public class ToggleCase {

    static String toggle(String str) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                result = result + (char)(ch + 32);
            } else if (ch >= 'a' && ch <= 'z') {
                result = result + (char)(ch - 32);
            } else {
                result = result + ch;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("Toggled String: " + toggle(str));
    }
}