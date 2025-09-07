package com.example.test_api_project;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class LTeat {

    public static void main(String[] args) {
//        Input: nums = [100,4,200,1,3,2]
//        Output: 4
        int [] num= {0,3,7,2,5,8,4,6,0,1};

        Set<Integer> numset = Arrays.stream(num).boxed()
                .collect(Collectors.toSet());

        int result = numset.stream().filter(n-> !numset.contains(n-1))
                .mapToInt(start->{
                    int length =1;
                    while (numset.contains(start+length)){
                        length++;
                    }
                    return length;
                }).max().orElse(0);

        System.out.println("---"+result);
    }
}
