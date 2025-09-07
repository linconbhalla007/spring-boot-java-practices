package com.example.test_api_project.Hit;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.LinkedHashSet;
import java.util.Set;

public class VWTest {

    //[4,0,1,4,0,2,6,8,3,0,6] => [4,1,2,6,8,3,0,0,0]

    public static int[] moveZero(int[] num){
        Set<Integer> set = new LinkedHashSet<>();
        int zero =0;

        for(int n: num){
            if(n!=0){
                set.add(n);
            }else {
                zero++;
            }
        }
        int [] result =new int[set.size()+zero];
        int index = 0;
        for(int n: set){
            result[index++] =n;
        }
        for(int i=0 ;i<zero;i++){
            result[index++] =0;
        }
        return result;
    }

    public static void main(String[] args) {
        int num[] = {4,0,1,4,0,2,6,8,3,0,6};
        for(int n:moveZero(num) ){
            System.out.println(""+n);
        }
    }
}
