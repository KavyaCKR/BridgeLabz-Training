package com.capgemini.training.strings.level3;

import java.util.Scanner;

public class FrequencyNestedLoop {
    static String[] findFrequency(String text) {
        char[] chars = text.toCharArray();
        int[] frequency = new int[chars.length];

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0')
                continue;

            frequency[i] = 1;

            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    frequency[i]++;
                    chars[j] = '0';
                }
            }
        }

        String[] result = new String[chars.length];
        int k = 0;

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                result[k++] = chars[i] + " : " + frequency[i];
            }
        }

        String[] finalResult = new String[k];
        for (int i = 0; i < k; i++)
            finalResult[i] = result[i];

        return finalResult;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        for (String s : findFrequency(text))
            System.out.println(s);
    }
}
