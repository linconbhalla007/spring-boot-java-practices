package com.example.test_api_project.RekhaTution;

import java.util.HashMap;
import java.util.Map;

public class AgodaQuestion2 {
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (map.containsKey(c)) {
                left = Math.max(left, map.get(c) + 1); // Move left pointer to the right of the last occurrence of the character
            }
            map.put(c, right); // Update the index of the character
            maxLength = Math.max(maxLength, right - left + 1); // Update the maximum length
        }

        return maxLength;
    }

    public static void main(String[] args) {
        //LongestSubstringWithoutRepeatingCharacters solution = new LongestSubstringWithoutRepeatingCharacters();

        String s = "agodabngko";
        System.out.println("Input: " + s);
        System.out.println("Output: " + lengthOfLongestSubstring(s)); // Output: 6
    }
}
