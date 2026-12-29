package com.capgemini.training.strings.extra;
import java.util.Scanner;

public class LongestWord {

    static String findLongest(String str) {
        String[] words = str.split("\\s+");
        String longest = "";

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        System.out.println("Longest Word: " + findLongest(str));
    }
}