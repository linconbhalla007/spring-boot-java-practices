package com.example.test_api_project.AI_test;

public class Zensar {
    public static void main(String[] args) {
        String str  ="abcabcbb";
        String maxSubstring = "";

        for(int i=0;i<str.length();i++){
            for(int j =i+1;j<str.length();j++){
                String subString =  str.substring(i,j);
                if(subString.compareTo(maxSubstring)>0){
                    maxSubstring =subString;
                }
            }
        }
        System.out.println(maxSubstring);
    }
}
