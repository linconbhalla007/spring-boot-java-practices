package com.example.test_api_project.AI_test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Wipro {

    public static void main(String[] args) {
        int []  number ={10,10,20};
        List<Integer> removeDuplicateList = Arrays.stream(number).boxed().distinct().collect(Collectors.toList());

        System.out.println("Remove Duplicate List" +removeDuplicateList);
    }
}
