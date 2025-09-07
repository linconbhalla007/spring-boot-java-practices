package com.example.test_api_project.Hit;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class EYTEst {
    public static void main(String[] args) {
        int [] number = {1,2,3,0,4,-4,5,-5,0,5,0,5,0,4,0,4,-1,-2,0,0,2,0,4};
        int secondLargestNumber = findNumber(number);
        System.out.println(""+secondLargestNumber);
    }

    public static int findNumber(int number[]){
        int n=number.length;
        int j=0;
        for(int i=0;i<n;i++){
            if(number[i]!=0){
                number[j++]=number[i];
            }
        }
        while (j<n){
            number[j++]=0;
        }
        System.out.println(""+Arrays.toString(number));


//        Set<Integer> uniqNumber = new HashSet<>();
//        for(int n:number){
//            uniqNumber.add(n);
//        }
//        Integer[] unArray = uniqNumber.toArray(new Integer[0]);
//        if(unArray.length<2){
//            return 0;
//        }
//
//
//
//
//        Arrays.sort(unArray);
//        return unArray[unArray.length-2];
        return 0;
    }
}
