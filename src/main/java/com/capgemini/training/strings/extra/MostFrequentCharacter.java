package com.capgemini.training.strings.extra;
import java.util.Scanner;

public class MostFrequentCharacter {

    static char mostFrequent(String str) {
        int max = 0;
        char result = str.charAt(0);

        for (int i = 0; i < str.length(); i++) {
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count > max) {
                max = count;
                result = str.charAt(i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        if (str.length() == 0) {
            System.out.println("String cannot be empty");
        } else {
            System.out.println("Most Frequent Character: " + mostFrequent(str));
        }
    }
}