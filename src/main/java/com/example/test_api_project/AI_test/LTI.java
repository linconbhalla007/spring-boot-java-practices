package com.example.test_api_project.AI_test;

public class LTI {

    //{1,0,2,3,0,4,5,0}
    // {1,0,0,2,3,0,0,4}
    public static void main(String[] args) {
        int [] arry = {1,0,2,3,0,4,5,0};
        int length  =  arry.length;
        int countZero = 0;

        for(int i=0; i<length;i++){
            if(arry[i]==0){
                countZero++;
            }
        }

        for(int i=length-1; i>=0;i--){
            if(i+countZero<length){
                arry[i+countZero] =arry[i];
            }
            if(arry[i]==0){
                countZero--;
                if(i+countZero<length){
                    arry[i+countZero] =0;
                }
            }
        }

        for (int i=0;i<length;i++){
            System.out.println("--"+arry[i]);
        }

    }

}
