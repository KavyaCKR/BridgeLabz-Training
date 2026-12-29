package com.capgemini.training.strings.extra;
import java.util.Scanner;

public class RemoveSpecificCharacter {

    static String removeChar(String str, char remove) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != remove) {
                result = result + str.charAt(i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("Enter character to remove:");
        char ch = sc.nextLine().charAt(0);

        System.out.println("Modified String: " + removeChar(str, ch));
    }
}