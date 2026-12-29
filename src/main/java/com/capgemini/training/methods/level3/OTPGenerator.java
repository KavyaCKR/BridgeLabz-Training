package com.capgemini.training.methods.level3;

class OTPGenerator {
    public static int generateOTP() {
        return (int) (Math.random() * 900000) + 100000;
    }

    public static boolean isUnique(int[] otp, int index, int number) {
        for (int i = 0; i < index; i++) {
            if (otp[i] == number) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] otp = new int[10];

        for (int i = 0; i < otp.length; i++) {
            int number;

            do {
                number = generateOTP();
            } while (!isUnique(otp, i, number));

            otp[i] = number;
        }

        System.out.println("Unique OTP numbers:");

        for (int i = 0; i < otp.length; i++) {
            System.out.println(otp[i]);
        }
    }
}
