package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class CharacterFrequencyASCII {
    static int[][] findFrequency(String text) {
        int[] frequency = new int[256];

        for (int i = 0; i < text.length(); i++)
            frequency[text.charAt(i)]++;

        int count = 0;
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0)
                count++;
        }

        int[][] result = new int[count][2];
        int k = 0;

        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                result[k][0] = i;
                result[k][1] = frequency[i];
                k++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        int[][] result = findFrequency(text);

        System.out.println("Character\tFrequency");
        for (int[] row : result)
            System.out.println((char)row[0] + "\t\t" + row[1]);
    }
}
