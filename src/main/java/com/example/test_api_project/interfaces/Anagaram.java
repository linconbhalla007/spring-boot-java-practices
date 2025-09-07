package com.example.test_api_project.interfaces;

import java.util.*;

public class Anagaram {

    public static List<List<String>> find(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        if (strs == null || strs.length == 0) {
            return result;
        }

        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String str : strs) {
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String sortedStr = new String(charArray);

            if (!anagramMap.containsKey(sortedStr)) {
                anagramMap.put(sortedStr, new ArrayList<>());
            }
            anagramMap.get(sortedStr).add(str);
        }

        for (List<String> list : anagramMap.values()) {
            result.add(list);
        }

        return result;
    }

    public static void main(String[] args) {
        String[] input = {"eat", "tea", "elbow", "below", "ate"};
        List<List<String>> output = find(input);

        System.out.println("Output:");
        for (List<String> group : output) {
            System.out.println(group);
        }
    }
}
