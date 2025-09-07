package com.example.test_api_project.controller.model;

import java.util.List;

public class SubArray {
    public static int countSubarrays(List<Integer> numbers, int k) {
        int count = 0;
        int product = 1;
        int left = 0;

        for (int right = 0; right < numbers.size(); right++) {
            product *= numbers.get(right);

            // Shrink the window from the left until the product becomes greater than k
            while (product > k && left <= right) {
                product /= numbers.get(left);
                left++;
            }

            // Add the count of subarrays ending at the current right index
            count += (right - left + 1);
        }

        return count;
    }


    public static void main(String[] args) {
        // Example usage
        List<Integer> numbers = List.of(2, 3, 4);
        int k = 6;
        int result = countSubarrays(numbers, k);
        System.out.println("Result: " + result); // Output: 4
    }
}
