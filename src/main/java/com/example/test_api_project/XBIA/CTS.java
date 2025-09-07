package com.example.test_api_project.XBIA;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class CTS {
    public static void main(String[] args) {
        String str  = "This is my my first first first java java java prog prog prog";

        Map<String, Long> countWord = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(word -> word,Collectors.counting()));

                countWord.forEach((word,count) -> System.out.println(word +"" +count));
    }
}
