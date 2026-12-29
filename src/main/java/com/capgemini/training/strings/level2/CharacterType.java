package com.capgemini.training.strings.level2;

import java.util.Scanner;

public class CharacterType {
    static String checkCharacter(char ch) {
        if (ch >= 'A' && ch <= 'Z')
            ch = (char)(ch + 32);

        if (ch < 'a' || ch > 'z')
            return "Not a Letter";

        if ("aeiou".indexOf(ch) != -1)
            return "Vowel";

        return "Consonant";
    }

    static String[][] getTypes(String text) {
        String[][] result = new String[text.length()][2];

        for (int i = 0; i < text.length(); i++) {
            result[i][0] = String.valueOf(text.charAt(i));
            result[i][1] = checkCharacter(text.charAt(i));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[][] result = getTypes(text);

        System.out.println("Character\tType");
        for (String[] row : result)
            System.out.println(row[0] + "\t\t" + row[1]);
    }
}

