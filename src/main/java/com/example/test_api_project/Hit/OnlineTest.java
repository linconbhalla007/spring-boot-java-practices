package com.example.test_api_project.Hit;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OnlineTest {

    public static void main(String[] args) {
        List<Integer> intList = Arrays.asList(5,10,12,13,9,6);
        Optional<Integer> max = intList.stream().max(Integer::compare);
        System.out.println("Max number is :  "+ max.get());
    }
}
