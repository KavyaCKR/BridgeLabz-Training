package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class ShortestLongest {
    static String[] findWords(String text) {
        return text.split(" ");
    }

    static int[] findShortestLongest(String[] words) {
        int shortest = 0, longest = 0;

        for (int i = 1; i < words.length; i++) {
            if (words[i].length() < words[shortest].length())
                shortest = i;

            if (words[i].length() > words[longest].length())
                longest = i;
        }
        return new int[]{shortest, longest};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String text = sc.nextLine();

        String[] words = findWords(text);
        int[] result = findShortestLongest(words);

        System.out.println("Shortest: " + words[result[0]]);
        System.out.println("Longest: " + words[result[1]]);
    }
}
