package com.example.test_api_project;

public class Pattern {
    public static void main(String[] args) {
//        Write Program to print the below mentioned Pattern: -
//                *
//                * *
//                * * *
//                * * * *
//                * * * * *
//                * * * *
//                * * *
//                * *
//                *


        int n=5;
        for(int i=1; i<=n;i++){
            for(int j=i;j<n;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--){
            for(int k=n;k>i;k--){
                System.out.print(" ");
            }
            for(int j =1; j<=i ;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
