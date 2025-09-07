package com.example.test_api_project.RekhaTution;

public class MiSoft {
    public static int solution(int A, int B) {
        int totalSticks = A + B;
        int maxLenghthTogether = totalSticks / 4;
        while(maxLenghthTogether > 0) {
            int maxLenghthA = A / maxLenghthTogether;
            int maxLenghthB = B / maxLenghthTogether;
            if(maxLenghthA + maxLenghthB >= 4) {
                return maxLenghthTogether;
            }
            maxLenghthTogether--;
        }
        return 0;
    }

    public static void main(String[] args) {

        // Test cases
        System.out.println(solution(10, 21));  // Output: 7
        System.out.println(solution(13, 11));  // Output: 5
    }
}
