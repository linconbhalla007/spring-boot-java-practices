package com.example.test_api_project.RekhaTution.samples.days;

import com.example.test_api_project.RekhaTution.samples.CommonThings;

public class DayOne {


    public static void main(String[] args) {

        CommonThings commonThings=new CommonThings();
        String result = commonThings.doYoga();
        System.out.println("this is for yoga:......"+result);
        System.out.println(commonThings.meditation());
        commonThings.driving();
        System.out.println(commonThings.removeOcd());
        System.out.println(commonThings.doStudy("react"));
        System.out.println(commonThings.doStudy("lincon", 2));
        System.out.println("sum of:..."+commonThings.sum(3,6,9));
        System.out.println("cube of :...."+commonThings.cube(5));
        System.out.println(commonThings.doPractice("java"));
        System.out.println(commonThings.isValidAmount(11000));


    }


}
