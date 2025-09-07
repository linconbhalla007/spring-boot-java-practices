package com.example.test_api_project.AI_test;

public class ReverseString {

    public static void main(String[] args) {
        String str = "I am Lincon Bhalla";
       // String reverse = reverseString(str);
        char[] characters = str.toCharArray();
        String reversed = "";
        for (int i = characters.length - 1; i >= 0; i--) {
            reversed += characters[i];
        }
        System.out.println("Reversed string: " + reversed);
    }

    public static String reverseString(String str){
        char[] charArray =  str.toCharArray();
        int left =0 ;
        int right = charArray.length -1;
        while (left<right){
            char temp = charArray[right];
            charArray[right] = temp;
            left++;
            right--;
        }
        return new String(charArray);
    }
}
