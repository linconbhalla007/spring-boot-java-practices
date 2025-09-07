package com.example.test_api_project.controller.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AnagramSearch {

    public static List<List<String>> getSearchResult(List<String> words, List<String> queries) {
        List<List<String>> result = new ArrayList<>();

        for (String query : queries) {
            List<String> anagrams = new ArrayList<>();
            for (String word : words) {
                if (areAnagrams(word, query)) {
                    anagrams.add(word);
                }
            }
            anagrams.sort(String::compareTo); // Sort anagrams alphabetically
            result.add(anagrams);
        }

        return result;
    }

    private static boolean areAnagrams(String word1, String word2) {
        // Convert strings to character arrays, sort, and compare
        char[] chars1 = word1.toLowerCase().toCharArray();
        char[] chars2 = word2.toLowerCase().toCharArray();
        Arrays.sort(chars1);
        Arrays.sort(chars2);
        return Arrays.equals(chars1, chars2);
    }

    public static void main(String[] args) {
        List<String> words = Arrays.asList("allot", "cat", "peach", "dusty","act","cheap");
        List<String> queries = Arrays.asList("tac", "study","peahc");

        List<List<String>> anagramsResult = getSearchResult(words, queries);
        System.out.println(anagramsResult); // Output the array of anagrams for each query
    }
}
