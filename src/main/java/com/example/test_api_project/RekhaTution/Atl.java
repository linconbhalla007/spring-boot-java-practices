package com.example.test_api_project.RekhaTution;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Atl {

    public static List<String> wrapLines(List<String> words, int maxLength) {
        List<String> result = new ArrayList<>();
        StringBuilder currentLine = new StringBuilder();



        for (String word : words) {
            if (currentLine.length() + word.length() <= maxLength) {
                if (currentLine.length() > 0) {
                    currentLine.append(" "); // Add space between words
                }
                currentLine.append(word);
            } else {
                result.add(currentLine.toString());
                currentLine = new StringBuilder(word);
            }
        }

        if (currentLine.length() > 0) {
            result.add(currentLine.toString());
        }

        return result;
    }

    public static void main(String[] args) {
        List<String> words = List.of(
                "The", "day", "began", "a", "still", "as", "the", "night", "abruptly", "lighted", "with", "brilliant", "flame"
        );

        int maxLength1 = 13;
        int maxLength2 = 12;

        List<String> wrappedLines1 = wrapLines(words, maxLength1);
        List<String> wrappedLines2 = wrapLines(words, maxLength2);

        System.out.println("Wrap words to line length 13:");
        for (String line : wrappedLines1) {
            System.out.println(line);
        }

        System.out.println("\nWrap words to line length 12:");
        for (String line : wrappedLines2) {
            System.out.println(line);
        }
    }
}
