package com.example.test_api_project.Hit;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class EYYY {

    //Find the max. consecutive zeros. here
    // the answer should be 4 using streams 1,0,0,1,0,0,0,1,0,0,0,0

    public static void main(String[] args) {
        int [] data ={1,0,0,1,0,0,0,1,0,0,0,0};
        List<Integer> intData =Arrays.stream(data).boxed().collect(Collectors.toList());
        int countZeroCon = intData.stream()
                .collect(Collectors.groupingBy(num -> num ==0?0:1))
                .getOrDefault(0,List.of())
                .stream()
                .collect(Collectors.groupingBy(num -> num ==0?1:0,Collectors.counting()))
                .values().stream().mapToInt(Long::intValue).max()
                .orElse(0);
        System.out.println(""+countZeroCon);
    }
}
//