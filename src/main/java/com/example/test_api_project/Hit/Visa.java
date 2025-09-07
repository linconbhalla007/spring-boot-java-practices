package com.example.test_api_project.Hit;

import java.util.*;
import java.util.stream.Collectors;

public class Visa {

//    [14:46] Jain, Jitesh (Unverified)
//    example:
//
//            [Bangalore, Goa, Delhi, Mumbai, Goa, Bangalore Goa]
//            [14:47] Jain, Jitesh (Unverified)
//[Goa, Bangalore Delhi, Mumbai]
public static List<String> sortStringsByCount(List<String> input){

    Map<String,Integer> countMap= new HashMap<>();
    for (String s:input){
        countMap.put(s,countMap.getOrDefault(s,0)+1);
    }

//    List<Map.Entry<String,Integer>> list = new ArrayList<>(countMap.entrySet());
//
//    list.sort((entry1,entry2) -> {
//        int countComp = entry2.getValue().compareTo(entry1.getValue());
//        if (countComp == 0 ){
//            return entry1.getKey().compareTo(entry2.getKey());
//        }else {
//            return countComp;
//        }
//    });
//
//    List<String> sortedStrings = new ArrayList<>();
//    for (Map.Entry<String,Integer> en:list){
//        sortedStrings.add(en.getKey());
//    }
//    return sortedStrings;

//    return countMap.entrySet().stream().
//            sorted(Comparator.comparingInt(e->e.getValue()).thenComparing(Map.Entry::getKey))
//            .map(Map.Entry::getKey).collect(Collectors.toList());

    return  input.stream()
            .distinct()
            .collect(Collectors.toList());

}

    public static void main(String[] args) {
        List<String> input = Arrays.asList("Bangalore","Goa","Delhi","Goa","Bangalore","Goa","Mumbai");
        sortStringsByCount(input).forEach(e->System.out.println(""+e));

    }
}
