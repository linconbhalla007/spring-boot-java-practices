package com.example.test_api_project.RekhaTution;

public class Solution {
    static int countPieces(int length, int stick1, int stick2) {
        return (stick1 / length) + (stick2 / length);

    }

    static boolean canFormSquare(int length, int stick1, int stick2) {
        return countPieces(length, stick1, stick2) >= 4;
    }

    public static int solution(int A, int B) {

        for (int length = Math.min(A, B); length > 0; length--) {

            if (canFormSquare(length, A, B)) {
                return length;

            }

        }
        return A;
    }

    public static void main(String[] args) {
        // Test cases
        System.out.println(solution(10, 21));  // Output: 7
        System.out.println(solution(13, 11));  // Output: 5
    }
}
