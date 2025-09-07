package com.example.test_api_project.may_2025.streamAPI;


import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StreamExamples {

    public static void normalGroupAnagram(String [] input){
        Map<String, List<String>> groupMap = new HashMap<>();
        for(String str:input){
            char [] c = str.toCharArray();
            Arrays.sort(c);
            String sorted = new String(c);
            groupMap.computeIfAbsent(sorted,s->new ArrayList<>()).add(str);
        }
        System.out.println("Anagram:::"+groupMap);
    }

    public static void groupAnagram(String [] innput){
        List<List<String>> annagramList = Arrays.stream(innput)
                .collect(Collectors.groupingBy(
                        word->sortChar(word),
                        Collectors.toList()
                ))
                .values()
                .stream()
                .collect(Collectors.toList());

       Map<String,List<String>> annagramMap = Arrays.stream(innput)
                .collect(Collectors.groupingBy(
                        word->sortChar(word),
                        Collectors.toList()
                ));

        System.out.println(annagramMap);
    }
    public static String sortChar(String word){
        char[] chars = word.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

    public static void main(String[] args) {

//        List<Integer> intData = Arrays.asList(2,4,5,12,3,18,76,55,456,23,10);
//        Predicate<Integer> data = (number) -> number%2==0;
//        List<Integer> getEvenNumber = intData.stream().filter(data).collect(Collectors.toList());
//        getEvenNumber.forEach(System.out::println);

        String str[] = {"eat", "tea", "tan", "ate", "nat", "bat"};
       // groupAnagram(str);
        normalGroupAnagram(str);

    }
}
