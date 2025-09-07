package com.example.test_api_project;

import com.google.common.collect.ImmutableMap;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class TestImmutable {
    public static void main(String[] args) {
//        Map<String, String> map = new HashMap<>();
//        map.put("Key1","Bhalla");
//        map.put("key2","Kumar");
//        System.out.println("befor add"+map);
//        CustomImmutable customImmutable =  new CustomImmutable(1,"test",map);
//        map.put("key3","Value3");
//        System.out.println("after update "+customImmutable.getData());

        //kth larget number from gin=ven int
        int [] data = {5,6,9,10,2,1,100};
        int k = 2;

        Integer kthHighet = Arrays.stream(data)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .distinct()
                .skip(k-1)
                .findFirst()
                .orElseThrow(()->new IllegalArgumentException("Kth not found"));

        System.out.println("Kth---"+kthHighet);
    }
}
