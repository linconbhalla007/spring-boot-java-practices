package com.example.test_api_project.interfaces;

import java.util.HashMap;

public class EmacTest {


    public static String longestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }

        int maxLength = 0;
        int start = 0;
        int longestStart = 0;
        HashMap<Character, Integer> charIndexMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (charIndexMap.containsKey(c) && charIndexMap.get(c) >= start) {
                start = charIndexMap.get(c) + 1;
            }

            charIndexMap.put(c, i);

            if (i - start + 1 > maxLength) {
                maxLength = i - start + 1;
                longestStart = start;
            }
        }

        return s.substring(longestStart, longestStart + maxLength);
    }
    public static void main(String[] args) {
        String input = "KYCKYCKK";
        String result = longestSubstring(input);
        System.out.println("Longest substring without repeating characters: " + result);

    }
}
