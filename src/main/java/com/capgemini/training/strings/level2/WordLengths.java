package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class WordLengths {
    static String[] splitText(String text) {
        return text.split(" ");
    }

    static int findLength(String word) {
        int count = 0;
        try {
            while (true) {
                word.charAt(count++);
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    static String[][] getWordLengths(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String text = sc.nextLine();

        String[][] result = getWordLengths(splitText(text));

        System.out.println("Word\tLength");
        for (String[] row : result)
            System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
    }
}

