package com.example.test_api_project.AI_test;

public class TCTExam {


    public static void bubbleSort(int [] array){
        int n= array.length;
        boolean swap;

        for(int i=0;i<n-1;i++){  //i=0 ;j=0 to n-1
            swap =false;
            for(int j=0 ; j<n-1-i;j++){
                if(array[i]>array[j+1]){
                    int temp = array[j];
                    array[j] =array[j+1];
                    array[j+1]=temp;
                    swap=true;
                }
            }
            if(!swap){
                break;
            }
        }
    }


    public static void main(String[] args) {
        int [] array = {2,4,1,6,9};
        bubbleSort(array);

        for(int num: array){
            System.out.println("---"+num);
        }

    }

}
