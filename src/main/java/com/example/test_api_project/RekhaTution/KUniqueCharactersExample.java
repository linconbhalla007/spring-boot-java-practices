package com.example.test_api_project.RekhaTution;

import java.util.HashMap;

public class KUniqueCharactersExample {
    public static String KUniqueCharacters(String str) {
        int k = Character.getNumericValue(str.charAt(0));
        HashMap<Character, Integer> map = new HashMap<>();
        int start = 1;
        int maxLen = 0;
        int maxStart = 0;

        for (int end = 1; end < str.length(); end++) {
            char ch = str.charAt(end);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() > k) {
                char startChar = str.charAt(start);
                map.put(startChar, map.get(startChar) - 1);
                if (map.get(startChar) == 0) {
                    map.remove(startChar);
                }
                start++;
            }

            int windowLen = end - start + 1;
            if (windowLen > maxLen) {
                maxLen = windowLen;
                maxStart = start;
            }
        }

        return str.substring(maxStart, maxStart + maxLen);
    }

    public static void main(String[] args) {
        System.out.println(KUniqueCharacters("3aabacbebebe")); // Output: cbebebe
        System.out.println(KUniqueCharacters("2aabbcbbbadef")); // Output: bbcbbb
    }
}
