package com.example.test_api_project.RekhaTution.samples.days;

import java.util.*;
import java.util.stream.Collectors;

public class At {

    // Function to find Kth permutation
    public static String findKthPermutation(int[] nums, int k) {
        ArrayList<String> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        StringBuilder current = new StringBuilder();

        calculatePermutations(nums, k, used, current, result);

        return result.get(k - 1);
    }

    // Helper function to calculate permutations
    private static void calculatePermutations(int[] nums, int k, boolean[] used, StringBuilder current,
                                              ArrayList<String> result) {
        if (current.length() == nums.length) {
            result.add(current.toString());
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (!used[i]) {
                used[i] = true;
                current.append(nums[i]);
                calculatePermutations(nums, k, used, current, result);
                current.deleteCharAt(current.length() - 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        int[] elements = {1, 2, 3};
        int k = 3;

        String kthPermutation = findKthPermutation(elements, k);

        System.out.println("The " + k + "th permutation is: " + kthPermutation);
    }
}
