package com.example.test_api_project.RekhaTution.p_2025;

public class Calculator {


    public int addition(int a, int b){
        int sum=a+b;
        return sum;
    }

    public int subtraction(int a, int b){
        int difference = a-b;
        return difference;
    }

    public int multiplication(int a, int b){
        int multiple = a*b;
        return multiple;
    }

    public int division(int a, int b){
       int divide = a%b;
       return divide;

    }

    public String sentence (String s1, String s2, String s3 ){
        String result = s1.concat(s2).concat(s3);
        return result;


    }

}
