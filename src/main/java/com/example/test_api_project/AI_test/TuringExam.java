package com.example.test_api_project.AI_test;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.ArrayList;
import java.util.List;

public class TuringExam {

//    find top kth frequent element in an array
//    input arr[]=[1,1,1,2,2,3]
//    output:[1,2]

    public static void main(String[] args) {
        int [] nums ={1,1,1,2,2,3};
        int k = 2;
        List<Integer> result =   topFreq(nums,k);
        System.out.println(""+result);

    }
    public static List<Integer> topFreq(int [] nums, int k){
        int [][] freqArray =new int[nums.length][2];
        int uniqueCount=0;
        for(int num: nums){
            boolean found = false;
            for(int i=0;i<uniqueCount;i++) {
                if (freqArray[1][0] == num) {
                    freqArray[i][1]++;
                    found = true;
                    break;
                }
            }
                if(!found){
                    freqArray[uniqueCount][0]=num;
                    freqArray[uniqueCount][1]=1;
                    uniqueCount++;
                }
            }

        for(int i=0;i<uniqueCount-1;i++){
            for(int j=0; j<uniqueCount-i-1;j++){
                if(freqArray[j][1]<freqArray[j+1][1]){
                    int [] temp =freqArray[j];
                    freqArray[j] =freqArray[j+1];
                    freqArray[j+1]=temp;
                }
            }
        }
        List<Integer> result =  new ArrayList<>();
        for(int i=0;i<k;i++){
            result.add(freqArray[i][0]);
        }

        return result;

    }
}
