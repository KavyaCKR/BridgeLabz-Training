package com.capgemini.training.strings.extra;
import java.util.Scanner;

public class ReplaceWord {

    static String replace(String str, String oldWord, String newWord) {
        String result = "";
        int i = 0;

        while (i < str.length()) {
            if (i + oldWord.length() <= str.length() &&
                    str.substring(i, i + oldWord.length()).equals(oldWord) &&
                    (i == 0 || !Character.isLetterOrDigit(str.charAt(i - 1))) &&
                    (i + oldWord.length() == str.length() ||
                            !Character.isLetterOrDigit(str.charAt(i + oldWord.length())))) {

                result = result + newWord;
                i = i + oldWord.length();
            } else {
                result = result + str.charAt(i);
                i++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String str = sc.nextLine();

        System.out.println("Enter word to replace:");
        String oldWord = sc.nextLine();

        System.out.println("Enter new word:");
        String newWord = sc.nextLine();

        if (oldWord.length() == 0) {
            System.out.println("Old word cannot be empty");
        } else {
            System.out.println("Modified Sentence: " +
                    replace(str, oldWord, newWord));
        }
    }
}