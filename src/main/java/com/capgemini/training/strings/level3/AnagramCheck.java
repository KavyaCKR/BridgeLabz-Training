package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class AnagramCheck {
    static boolean isAnagram(String a, String b) {
        if (a.length() != b.length())
            return false;

        int[] frequency = new int[256];

        for (int i = 0; i < a.length(); i++) {
            frequency[a.charAt(i)]++;
            frequency[b.charAt(i)]--;
        }

        for (int i = 0; i < 256; i++) {
            if (frequency[i] != 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first text: ");
        String a = sc.nextLine();

        System.out.print("Enter second text: ");
        String b = sc.nextLine();

        System.out.println(isAnagram(a, b) ? "Anagrams" : "Not Anagrams");
    }
}
