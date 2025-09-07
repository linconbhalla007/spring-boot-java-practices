package com.example.test_api_project;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class CogBeeTest {

//    Given a list of words, group them into lists of anagrams with java 8
//    Input: ["bat", "tab", "eat", "tea", "tan", "nat"]
//    Output: [[bat, tab], [eat, tea], [tan, nat]]


    public static void main(String[] args) {
        List<String> words = Arrays.asList("bat", "tab", "eat", "tea", "tan", "nat");

        Collection<List<String>> groupedList =  words.stream()
                .collect(Collectors.groupingBy(
                        word-> {
                            char [] chars =word.toCharArray();
                            Arrays.sort(chars);
                            return new String(chars);
                        }
                )).values();

        System.out.println(groupedList);
    }
}
