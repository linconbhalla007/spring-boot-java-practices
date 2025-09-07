package com.example.test_api_project;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ynTest {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,3,4,1,4,2,3);
        Map<Integer,Long> map = list.stream().collect(Collectors.groupingBy(num->num,Collectors.counting()));
        Map<Integer,Long> map1 =  map.entrySet().stream()
                .filter(entry-> entry.getValue()==1)
                .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue));
        System.out.println(""+map1);



    }
}
