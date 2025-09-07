package com.example.test_api_project.RekhaTution.p_2025;

public class RekhaMail {
    public static void main(String[] args) {
        Calculator cal = new Calculator();
        int sum = cal.addition(21, 45);
        System.out.println ("sum="+ sum);
        int diff = cal.subtraction(67, 34);
        System.out.println("difference="+diff);
        int multiple = cal.multiplication(21, 14);
        System.out.println("mul="+multiple);
        int division = cal.division(20, 5);
        System.out.println("div="+ division);


        String str = cal.sentence("i am","good","in java");
        System.out.println(str);


    }
}
