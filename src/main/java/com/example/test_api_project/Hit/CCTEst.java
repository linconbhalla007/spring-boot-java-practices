package com.example.test_api_project.Hit;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CCTEst {

    public static void main(String[] args) {
        String str = "string data to count each character";
//        Map<Character,Long> chatCount = str.chars().mapToObj(c->(char)c)
//                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        Map<Character,Long> chatCount = str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Map<Character,Long> sortedCount = chatCount.entrySet().stream()
                .sorted(Map.Entry.<Character,Long>comparingByValue().reversed())
                        .collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,
                                (o,n)->o, LinkedHashMap::new));

        sortedCount.forEach((k,v)->System.out.println(""+k+"--"+v));
    }

    //Select Distinct salary
    // As secondSalary from emplyee
    // order by salary des limit 1 offset 1;
    

}
