package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class SplitString {
    static String[] splitText(String text) {
        int count = 1;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ')
                count++;
        }

        String[] words = new String[count];
        int start = 0, k = 0;

        for (int i = 0; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) == ' ') {
                words[k++] = text.substring(start, i);
                start = i + 1;
            }
        }
        return words;
    }

    static boolean compare(String[] a, String[] b) {
        if (a.length != b.length)
            return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i]))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] a = splitText(text);
        String[] b = text.split(" ");

        for (String word : a)
            System.out.println(word);

        System.out.println("Arrays equal: " + compare(a, b));
    }
}
