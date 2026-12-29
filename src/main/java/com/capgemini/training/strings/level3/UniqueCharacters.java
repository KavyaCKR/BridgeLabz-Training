package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class UniqueCharacters {
    static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count++);
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    static char[] findUnique(String text) {
        int n = findLength(text);
        char[] temp = new char[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < count; j++) {
                if (temp[j] == text.charAt(i)) {
                    found = true;
                    break;
                }
            }

            if (!found)
                temp[count++] = text.charAt(i);
        }

        char[] result = new char[count];

        for (int i = 0; i < count; i++)
            result[i] = temp[i];

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        char[] result = findUnique(text);

        System.out.print("Unique characters: ");
        for (char ch : result)
            System.out.print(ch + " ");
    }
}
