package com.example.test_api_project.Hit;

import java.util.ArrayList;
import java.util.List;

public class PracCheckTest {
    //abc
    //abc,acb,bac,bca,cab,cba
    public static void main(String[] args) {
        String str ="abc";
        List<String> perm =getPermutation(str);

        for(String str1: perm){
            System.out.println(""+str1);
        }
    }

    private static void generatePermutation(String str, String result, List<String> permutation){
        if(str.length()==0){
            permutation.add(result);
            return;
        }
        for(int i=0;i<str.length();i++){
            char ch =str.charAt(i);
            String finalRem = str.substring(0,i)+str.substring(i+1);
            generatePermutation(finalRem,result+ch, permutation);
        }

    }
    private static List<String> getPermutation(String str){
        List<String> permutation = new ArrayList<>();
        generatePermutation(str,"",permutation);
        return permutation;
    }
}
