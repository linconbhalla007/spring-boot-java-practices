package com.example.test_api_project.may_2025;

import com.sun.jdi.PathSearchingVirtualMachine;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CTS {
    public static void main(String[] args) {
        String s1 ="Lincon Bhalla";
        //Using stream API Each chracterepeted ;

        Map<Character,Long> countString = s1.chars()
                .mapToObj(c->(char) c)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        //System.out.println("--"+countString);

        String reverseStreing  = IntStream.range(0,s1.length())
                .mapToObj(i->s1.charAt(s1.length()-1-i))
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println("Reverse String:-"+reverseStreing);
    }
}
