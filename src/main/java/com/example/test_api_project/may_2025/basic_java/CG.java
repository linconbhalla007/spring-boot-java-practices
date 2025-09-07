package com.example.test_api_project.may_2025.basic_java;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CG {

    public static void main(String[] args) {



    }

    public static void groupByName(){
        //    String[] strArray = {"raj", "rahul", "ankita", "arpita", "priya"};
        //    output : {p=[priya], a=[ankita, arpita], r=[raj, rahul]}
        String[] strArray = {"raj", "rahul", "ankita", "arpita", "priya"};
        Map<Character, List<String>> nameList = Arrays.stream(strArray)
                .collect(Collectors.groupingBy(s->s.charAt(0)));

        System.out.println(nameList);
    }
}
