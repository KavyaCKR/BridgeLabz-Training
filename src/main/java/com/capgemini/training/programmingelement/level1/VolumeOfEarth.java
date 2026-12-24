package com.capgemini.training.programmingelement.level1;

// Program to calculate volume of Earth in km3 and miles3

public class VolumeOfEarth {
    public static void main(String[] args) {

        // Declare variables
        double radiusKm = 6378;
        double kmPerMile = 1.6;

        // Convert radius into miles
        double radiusMiles = radiusKm / kmPerMile;

        // Calculate volume in cubic kilometers
        double volumeKm = (4.0 / 3.0) * Math.PI
                * radiusKm * radiusKm * radiusKm;

        // Calculate volume in cubic miles
        double volumeMiles = (4.0 / 3.0) * Math.PI
                * radiusMiles * radiusMiles * radiusMiles;

        // Display result
        System.out.println("The volume of Earth in cubic kilometers is "
                + volumeKm + " and cubic miles is " + volumeMiles);
    }
}
