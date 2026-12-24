package com.capgemini.training.controlflow.level3;


class DayOfWeek {
    public static void main(String[] args) {
        // Get month, day and year from command line
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Calculate adjusted year
        int y0 = y - (14 - m) / 12;

        // Calculate year value
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate adjusted month
        int m0 = m + 12 * ((14 - m) / 12) - 2;

        // Calculate day of week
        int d0 = (d + x + 31 * m0 / 12) % 7;

        // Display result
        System.out.println("Day of the week = " + d0);
    }
}
