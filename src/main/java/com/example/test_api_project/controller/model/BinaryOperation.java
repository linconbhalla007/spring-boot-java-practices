package com.example.test_api_project.controller.model;

public class BinaryOperation {
    public static void main(String[] args) {
        // Example usage
        int n = 4;
        int result = minimumOneBitOperations(n);
        System.out.println("Minimum operations: " + result); // Output: 7
    }


    public static int minimumOneBitOperations(int n) {
        int multiplier = 1;
        int res = 0;
        while (n > 0) {
            res += n ^ (n - 1) * multiplier;
            multiplier = -1 * multiplier;
            n &= n - 1;
        }
        return Math.abs(res);
    }

    public static int minOperations(long n) {
        // Convert the decimal number to its binary representation as a string
        String binaryString = Long.toBinaryString(n);

        // Convert the binary string to an array of integers
        int[] bin = new int[binaryString.length()];
        for (int i = 0; i < binaryString.length(); i++) {
            bin[i] = Character.getNumericValue(binaryString.charAt(i));
        }

        int operations = 0;
        int lastIndex = bin.length - 1;

        // Perform operations until the binary representation becomes all zeros
        while (lastIndex > 0) {
            int i = lastIndex;

            // Case 1: Change the rightmost digit
            if (bin[i] == 0) {
                lastIndex--;
            } else {
                // Case 2: Change the ith digit
                while (i >= 0 && bin[i] == 1) {
                    bin[i] = 0;
                    i--;
                }
                operations++;
            }
        }

        return operations;
    }

}
