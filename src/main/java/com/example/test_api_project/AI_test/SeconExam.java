package com.example.test_api_project.AI_test;

public class SeconExam {
//    int []  number = {12,13,1,9,6,24};
//    // 1 rs -
//    // 12 13 ==1
//    //12 1 =-1

    public static void main(String[] args) {
        int []  number = {12};
        int globalMaxProfit =0;
        if(number==null||number.length<2){
            globalMaxProfit =0;
        }
        int minNumber =number[0];
        int maxProfit =0;

        for(int i=0;i<number.length;i++){
            if(number[i]<minNumber){
                minNumber=number[i];  // 0  --> 12  12-->13
            }else {
                int profit = number[i]-minNumber ;  //12-13 =1
                maxProfit = Math.max(maxProfit,profit);
                globalMaxProfit =maxProfit;
            }
        }


        System.out.println("Maximum Profit:" +globalMaxProfit);

    }
}
