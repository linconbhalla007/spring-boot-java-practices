package com.example.test_api_project.XBIA;

import java.util.HashSet;
import java.util.Optional;

public class XebiaAnother {
    //String myString = "thisisjavaprogramming";

    public static void main(String[] args) {
        String myString = "thisisjavaprogramming";
        HashSet<Character> check =  new HashSet<>();

        for(char c :  myString.toCharArray()){
            if(!check.add(c)){
                System.out.println("First Repeat Char is:" +c);
                return;
            }
        }

//        Optional<Character> firstRepetChar = myString.chars()
//                .mapToObj(c-> (char)c)
//                .filter(c-> !check.add(c)).findFirst();
    }

}
