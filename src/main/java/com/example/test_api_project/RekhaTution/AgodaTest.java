package com.example.test_api_project.RekhaTution;

import java.util.Arrays;

public class AgodaTest {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int boats = 0;
        int left = 0, right = people.length - 1;

        while (left <= right) {
            if (left == right) { // If there's only one person remaining
                boats++;
                break;
            }

            if (people[left] + people[right] <= limit) {
                left++;
            }
            right--;
            boats++;
        }

        return boats;
    }

    public static void main(String[] args) {
        AgodaTest solution = new AgodaTest();

        int[] people1 = {1,1,1,1};
        int limit1 = 5;
        System.out.println("Example 1: " + solution.numRescueBoats(people1, limit1)); // Output: 1

        int[] people2 = {3, 2, 2, 1};
        int limit2 = 3;
        System.out.println("Example 2: " + solution.numRescueBoats(people2, limit2)); // Output: 3
    }
}
