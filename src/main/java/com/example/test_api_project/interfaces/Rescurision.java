package com.example.test_api_project.interfaces;

public class Rescurision {
   /*
   *create two method
   * 1st method loop for 10 times and print loop value
   * 2 method innerloop 1loop 10
   * times ineer loop 20 times print inner loom value
    */
    public static void printLoopValue(){
        for(int i=1; i<=10; i++){
            System.out.println(i);
        }
    }

    public static void printInnerLoopValue(){
        for (int i=1; i<=10; i++){
            for (int j=1; j<=20; j++){
                System.out.println(j);
            }
        }
    }

    public static void main(String[] args) {
        printLoopValue();
        printInnerLoopValue();

    }
}
