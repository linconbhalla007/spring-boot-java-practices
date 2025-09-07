package com.example.test_api_project.AI_test;

import java.util.HashSet;

public class SampleTest {

    //string need to find logest sub string whoes String that not contatin duplicate cghar .
//    String str = "abcbc";
//    String strop = "abcd"

    public static void main(String[] args) {
        String str = "abbc";
        HashSet<Character> set =  new HashSet<>();
        int left = 0;
        int length = 0;
        String longestSubstring = "";

       // System.out.println(str);

        for(int i=0 ; i<str.length();i++){
            while(set.contains(str.charAt(i))){
                set.remove(str.charAt(left));
                left++;
            }
            set.add(str.charAt(i));
            int currentLength = i-left+1;  //10-9+1
            if(currentLength>length){
                length=currentLength;
                longestSubstring =str.substring(left,i+1);
            }
        }
     System.out.println(longestSubstring);

    }

}
