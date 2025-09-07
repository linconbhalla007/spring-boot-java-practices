package com.example.test_api_project.may_2025.p_thread;

public class FirstThread extends Thread{
    @Override
    public void run() {
        System.out.println("This is my First Thread");
    }
}

class EvenOddLambd{

    public static void main(String[] args) {
        Runnable evenNumber = ()->{
            for(int i=0;i<100; i++){
                if(i%2==0){
                    System.out.println(Thread.currentThread().getName()+"Even Number"+i);
                }
            }
        };

        Runnable oddNumber = ()->{
            for(int i=0;i<100; i++){
                if(i%2!=0){
                    System.out.println(Thread.currentThread().getName()+"Odd Number"+i);
                }
            }
        };

        Thread evenThred = new Thread(evenNumber);
        Thread oddThred =  new Thread(oddNumber);
        evenThred.start();
        oddThred.start();
    }

}
